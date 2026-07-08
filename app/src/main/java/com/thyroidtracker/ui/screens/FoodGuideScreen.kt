package com.thyroidtracker.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.thyroidtracker.data.models.FoodCategory
import com.thyroidtracker.ui.components.FoodCategoryCard
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thyroidtracker.viewmodel.MainViewModel
@Composable
fun FoodGuideScreen(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Food & Drink Guide",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Know what's safe to eat and when",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Category: Avoid First Hour (🔴)
        item {
            val avoidItems = uiState.foods
                .filter { it.category == FoodCategory.AVOID_FIRST_HOUR }
                .map { "${it.name} (${it.waitTime} min wait)" }

            if (avoidItems.isNotEmpty()) {
                FoodCategoryCard(
                    title = "🔴 Avoid During First 60 Minutes",
                    color = MaterialTheme.colorScheme.error,
                    items = avoidItems
                )
            }
        }

        // Category: Wait 4 Hours (🟡)
        item {
            val cautionItems = uiState.foods
                .filter { it.category == FoodCategory.WAIT_FOUR_HOURS }
                .map { "${it.name} (${it.waitTime/60} hour wait)" }

            if (cautionItems.isNotEmpty()) {
                FoodCategoryCard(
                    title = "🟡 Consume with Caution - Wait 4 Hours",
                    color = MaterialTheme.colorScheme.error,
                    items = cautionItems
                )
            }
        }

        // Category: Safe After Hour (🟢)
        item {
            val safeItems = uiState.foods
                .filter { it.category == FoodCategory.SAFE_AFTER_HOUR }
                .map { it.name }

            if (safeItems.isNotEmpty()) {
                FoodCategoryCard(
                    title = "🟢 Safe to Eat (After 60 minutes)",
                    color = MaterialTheme.colorScheme.primary,
                    items = safeItems
                )
            }
        }

        // General Tips
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "📋 General Tips",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("• Take thyroid medication on an empty stomach")
                    Text("• Wait at least 30-60 minutes before eating")
                    Text("• Some foods can reduce absorption")
                    Text("• Consistency is key for best results")
                }
            }
        }
    }
}