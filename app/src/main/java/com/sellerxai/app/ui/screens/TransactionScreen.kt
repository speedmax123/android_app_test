package com.sellerxai.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Link
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sellerxai.app.R

// Sample data for the transaction list (replace with your actual data source)
data class TransactionItem(
    val orderId: String,
    val itemImageRes: Int, // Resource ID for the image
    val amount: String,
    val date: String,
    val description: String,
    val status: String
)

data class TransactionDetail(
    val orderId: String,
    val itemImageRes: Int,
    val amount: String,
    val date: String,
    val description: String,
    val status: String,
    val paymentInfo: String,
    val buyerInfo: String,
    val feeBreakdown: String
)

val sampleTransactions = listOf(
    TransactionItem(
        "ORDER12345",
        R.drawable.sample_image1,
        "$100",
        "2023-10-01",
        "Item A description",
        "Completed"
    ),
    TransactionItem(
        "ORDER12345",
        R.drawable.sample_image1,
        "$200",
        "2023-09-15",
        "Item B description",
        "Pending"
    ),
    TransactionItem(
        "ORDER12345",
        R.drawable.sample_image1,
        "$100",
        "2023-10-01",
        "Item A description",
        "Completed"
    ),
    TransactionItem(
        "ORDER12345",
        R.drawable.sample_image1,
        "$200",
        "2023-09-15",
        "Item B description",
        "Pending"
    ),
    TransactionItem(
        "ORDER12345",
        R.drawable.sample_image1,
        "$100",
        "2023-10-01",
        "Item A description",
        "Completed"
    ),
    TransactionItem(
        "ORDER12345",
        R.drawable.sample_image1,
        "$200",
        "2023-09-15",
        "Item B description",
        "Pending"
    )
    // Add more items as needed
)

val sampleDetail = TransactionDetail(
    orderId = "ORDER12345",
    itemImageRes = R.drawable.sample_image1,
    amount = "$100",
    date = "2023-10-01",
    description = "Item A description",
    status = "Completed",
    paymentInfo = "Paid via Credit Card",
    buyerInfo = "John Doe, john@example.com",
    feeBreakdown = "Subtotal: $90, Fee: $10, Total: $100"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Transaction Screen") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Card 1: Transaction List Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Transaction List", style = MaterialTheme.typography.titleLarge)
                    LazyColumn {
                        items(sampleTransactions) { transaction ->
                            TransactionListItem(transaction)
                        }
                        item {
                            Button(
                                onClick = { /* Handle load more logic */ },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Load More")
                            }
                        }
                    }
                }
            }

            // Card 2: Transaction Detail Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White, contentColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Transaction Details", style = MaterialTheme.typography.titleLarge)
                    TransactionDetailItem(sampleDetail)
                }
            }
        }
    }
}

// Composable for Transaction List Item
@Composable
fun TransactionListItem(transaction: TransactionItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Item image
        Image(
            painter = painterResource(id = transaction.itemImageRes),  // Use your drawable resource ID
            contentDescription = "Item image",
            modifier = Modifier
                .size(64.dp)  // Adjust size to match screenshot
                .padding(end = 16.dp)
        )

        // Details column
        Column {
            // Date
            Text(
                text = transaction.date,
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )

            // Order number
            Text(
                text = "Order ${transaction.orderId}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )

            // Description (multi-line if needed)
            Text(
                text = transaction.description,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,  // Limit to 2 lines like in screenshot
                overflow = TextOverflow.Ellipsis
            )

            // Status with green dot
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color.Green, shape = CircleShape)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = transaction.status,
                    style = MaterialTheme.typography.bodySmall,
                )
            }

            // Amount
            Text(
                text = transaction.amount,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// Composable for Transaction Detail Item
@Composable
fun TransactionDetailItem(detail: TransactionDetail) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Section 1: Order Information
        Text(
            text = "Order Information",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Divider()
        Text("Order ID: ${detail.orderId}")
        Text("Date: ${detail.date}")
        Text("Status: ${detail.status}")
        Text("Buyer Information: ${detail.buyerInfo}")

        // Section 2: Item Information
        Text(
            text = "Item Information",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Divider()
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = detail.itemImageRes),
                contentDescription = "Item Image",
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("Description: ${detail.description}")
                // Add more item details here if needed (e.g., quantity, price per item)
            }
        }

        // Section 3: Payment Information (Invoice-like breakdown)
        Text(
            text = "Payment Information",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Divider()
        Text("Payment Method: ${detail.paymentInfo}")
        Column {
            // Breakdown rows
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Gross Amount:")
                Text("$100.00")  // Replace with actual gross value (e.g., detail.gross)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Expenses/Fees:")
                Text("$10.00")  // Replace with actual expenses (e.g., detail.expenses)
            }
            Divider(modifier = Modifier.padding(vertical = 4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Net Amount:", fontWeight = FontWeight.Bold)
                Text("$90.00")  // Replace with computed net (e.g., gross - expenses)
            }
        }
        // Add total or other invoice notes if needed
    }

}

// ... existing code ...
@Composable
fun HelpContentCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,  // Light gray background to match screenshot
        shape = RoundedCornerShape(16.dp)  // Rounded corners
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Selling fees",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    imageVector = Icons.Default.Link,  // Link icon to match screenshot
                    contentDescription = "Link",
                    tint = Color.Gray
                )
            }
            Text(
                text = "We charge two main types of selling fees: an insertion fee when you create a listing, and a final value fee when yo...",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black,
                maxLines = 3,  // Truncate to match screenshot
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}