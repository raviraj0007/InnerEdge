package com.inneredge.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.inneredge.domain.model.Trade
import com.inneredge.presentation.viewmodel.DisciplineViewModel
import com.inneredge.ui.components.UiConstants
import com.inneredge.ui.components.formatCurrency
import com.inneredge.ui.components.pnlColor

private enum class DisciplineCategory { Disciplined, Neutral, Risky }

@Composable
fun DisciplineScreen(viewModel: DisciplineViewModel, contentPadding: PaddingValues = PaddingValues()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val categorized = state.trades.groupBy(::toCategory)

    LazyColumn(modifier = Modifier.padding(contentPadding), contentPadding = PaddingValues(UiConstants.MediumSpacing), verticalArrangement = Arrangement.spacedBy(UiConstants.SmallSpacing)) {
        item { Text("Discipline", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold) }
        items(DisciplineCategory.entries) { category ->
            val trades = categorized[category].orEmpty()
            val totalPnl = trades.sumOf { it.pnl }
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(UiConstants.CardCornerRadius), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
                Column(modifier = Modifier.padding(UiConstants.MediumSpacing)) {
                    Text(category.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Trades: ${trades.size}", style = MaterialTheme.typography.bodyMedium)
                        Text(formatCurrency(totalPnl), style = MaterialTheme.typography.bodyLarge, color = pnlColor(totalPnl), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

private fun toCategory(trade: Trade): DisciplineCategory {
    return when {
        trade.pnl > 0 -> DisciplineCategory.Disciplined
        trade.pnl <= -500 -> DisciplineCategory.Risky
        else -> DisciplineCategory.Neutral
    }
}
