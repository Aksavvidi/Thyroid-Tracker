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
import com.thyroidtracker.ui.components.TimerCard
import com.thyroidtracker.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val timerState by viewModel.timerState.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        item {
            Text(
                text = "Today's Pill Status",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            if (uiState.isPillTakenToday) {
                Text(
                    text = "✅ Pill taken today!",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp
                )
            } else {
                Text(
                    text = "⚠️ Remember to take your pill",
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 16.sp
                )
            }
        }

        // Timer Card
        item {
            TimerCard(
                timerState = timerState,
                onTakePill = { viewModel.logPillTaken() }
            )
        }

        // Quick Tips
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "💡 Quick Tips",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("• Take pill at the same time daily")
                    Text("• Wait 30-60 minutes before eating")
                    Text("• Avoid calcium/iron supplements for 4 hours")
                    Text("• Check Food Guide for what's safe to eat")
                }
            }
        }

        // Today's Food Recommendations
        item {
            Text(
                text = "🍽️ Recommended Foods Today",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("✅ Safe to eat now:")
                    Text("• Eggs, chicken, fish")
                    Text("• Fruits (except grapefruit)")
                    Text("• Gluten-free grains")

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("⏳ Wait 4 hours:")
                    Text("• Iron supplements")
                    Text("• Calcium supplements")
                    Text("• Antacids")
                }
            }
        }
    }
}