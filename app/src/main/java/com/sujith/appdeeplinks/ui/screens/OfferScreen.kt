package com.sujith.appdeeplinks.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OfferScreen() {
    val offers = listOf(
        Offer("Summer Sale", "Get 50% off on all electronics", "Valid until July 31, 2024"),
        Offer("New User Bonus", "Welcome gift: $20 off your first purchase", "One-time use"),
        Offer("Flash Deal", "Limited time: 30% off on smartphones", "Next 24 hours only"),
        Offer("Bundle Offer", "Buy 2 get 1 free on selected items", "Terms and conditions apply"),
        Offer("Loyalty Reward", "Exclusive discount for premium members", "Member exclusive")
    )
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Special Offers",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(offers) { offer ->
                OfferCard(offer = offer)
            }
        }
    }
}

@Composable
fun OfferCard(offer: Offer) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = offer.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            
            Text(
                text = offer.description,
                fontSize = 14.sp
            )
            
            Text(
                text = offer.validity,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.primary
            )
            
            Button(
                onClick = { /* Handle offer click */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Claim Offer")
            }
        }
    }
}

data class Offer(
    val title: String,
    val description: String,
    val validity: String
)
