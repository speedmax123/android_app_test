package com.sellerxai.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sellerxai.app.ui.theme.Purple40

// Updated data class to support different message types
sealed class ChatMessage {
    data class Text(val text: String, val isUser: Boolean) : ChatMessage()
    data class TransactionList(
        val transactions: List<TransactionItem>,
        val isUser: Boolean = false
    ) : ChatMessage()

    data class TransactionDetailCard(val detail: TransactionDetail, val isUser: Boolean = false) :
        ChatMessage()

    data class Chart(val type: String, val isUser: Boolean = false) :
        ChatMessage()  // e.g., "bar" or "pie"

    data class HelpContent(val isUser: Boolean = false) : ChatMessage()  // New type for help card
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIChatScreen(navController: NavController) {
    // State for messages and input
    var inputText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf<ChatMessage>() }
    val listState = rememberLazyListState()

    // Sample initial messages to match screenshot
    LaunchedEffect(Unit) {
        // Simulated conversation
        messages.add(
            ChatMessage.Text(
                "Hi, how can I assist you with your selling account today?",
                false
            )
        )  // AI greeting

        messages.add(
            ChatMessage.Text(
                "Can you show me my recent transactions?",
                true
            )
        )  // User query
        messages.add(
            ChatMessage.Text(
                "Sure! Here are your recent transactions:",
                false
            )
        )  // AI response
        messages.add(
            ChatMessage.TransactionList(
                sampleTransactions,
                false
            )
        )  // Embedded transaction list

        messages.add(
            ChatMessage.Text(
                "Great, now show me details for order ORDER12345",
                true
            )
        )  // User follow-up
        messages.add(
            ChatMessage.Text(
                "Here's the detailed breakdown for that order, like an invoice:",
                false
            )
        )  // AI response
        messages.add(
            ChatMessage.TransactionDetailCard(
                sampleDetail,
                false
            )
        )  // Embedded transaction detail

        messages.add(
            ChatMessage.Text(
                "Thanks! Now, can you show me my sales charts?",
                true
            )
        )  // User query
        messages.add(
            ChatMessage.Text(
                "Absolutely, here's a bar chart of your recent sales data:",
                false
            )
        )  // AI response
        messages.add(ChatMessage.Chart("bar", false))  // Embedded bar chart

        messages.add(
            ChatMessage.Text(
                "And a pie chart for category breakdown?",
                true
            )
        )  // User follow-up
        messages.add(
            ChatMessage.Text(
                "Here you go - a pie chart showing sales by category:",
                false
            )
        )  // AI response
        messages.add(ChatMessage.Chart("pie", false))  // Embedded pie chart

        messages.add(
            ChatMessage.Text(
                "If you have more questions, like about fees or listings, just ask!",
                false
            )
        )  // AI closing
        messages.add(
            ChatMessage.Text(
                "Here's some information on selling fees:",
                false
            )
        )  // Relevant message before card
        messages.add(ChatMessage.HelpContent())  // Embedded help card
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "AI Chat - Selling Fees",
                        fontWeight = FontWeight.Bold
                    )
                },  // Matches screenshot header
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            // Bottom input field
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(24.dp)),  // Rounded like screenshot
                    placeholder = { Text("Ask me anything...") },  // Matches screenshot placeholder
                    colors = TextFieldDefaults.textFieldColors(
                        containerColor = Color.White,  // White background
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                IconButton(onClick = {
                    if (inputText.isNotBlank()) {
                        messages.add(ChatMessage.Text(inputText, true))
                        inputText = ""
                        // TODO: Add logic to send to AI and add response
                    }
                }) {
                    Icon(
                        Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Purple40
                    )  // Blue send icon
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            state = listState,
            reverseLayout = true,  // Messages grow from bottom
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            itemsIndexed(messages.reversed()) { index, message ->  // Reverse to display newest at bottom
                if (message is ChatMessage.Text) {
                    ChatBubble(message)  // Existing text bubble
                } else {
                    // Wrap non-text components in a bubble-like card for natural integration
                    val alignment =
                        if (message is ChatMessage.Text && message.isUser) Alignment.End else Alignment.Start
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        horizontalAlignment = alignment
                    ) {
                        Card(
                            modifier = Modifier
                                .widthIn(max = 300.dp)  // Limit width for chat-like feel
                                .padding(40.dp, 4.dp, 4.dp, 4.dp),
                            elevation = CardDefaults.cardElevation(4.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
//                                contentColor = Color.White,
                                containerColor = Color.White
                            )
                        ) {
                            // ... existing code ...
                            when (message) {
                                is ChatMessage.TransactionList -> {
                                    // Render transaction list inside the card with height constraint to fix scroll nesting
                                    Column(
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .heightIn(max = 800.dp)
                                            .verticalScroll(rememberScrollState())  // Enable scrolling for long lists
                                    ) {
                                        message.transactions.forEachIndexed { index, transaction ->
                                            TransactionListItem(transaction)
                                            if (index < message.transactions.size - 1) {
                                                Divider()
                                            }
                                        }
                                        Button(
                                            onClick = { /* Load more */ },
                                            modifier = Modifier.fillMaxWidth(),
                                            border = BorderStroke(width = 0.5.dp, color = Color.Black),
                                            colors = ButtonDefaults.buttonColors(contentColor = Color.White, containerColor = Color.White)
                                        ) {
                                            Text(text = "Learn more", color = Color.Black)
                                        }
                                    }
                                }

                                is ChatMessage.TransactionDetailCard -> {
                                    // Render transaction detail inside the card (no scroll issue here)
                                    TransactionDetailItem(message.detail)  // Reuse from TransactionScreen.kt
                                }

                                is ChatMessage.Chart -> {
                                    // Render chart inside the card (assuming no inner scroll; add height constraint if needed)
                                    if (message.type == "bar") {
                                        BarChartView()  // Reuse from ChartScreen.kt
                                    } else {
                                        PieChartView()  // Reuse from ChartScreen.kt
                                    }
                                }

                                is ChatMessage.HelpContent -> {
                                    HelpContentCard()  // Render the new help card
                                }

                                else -> {}  // Fallback
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: ChatMessage.Text) {
    val alignment = if (message.isUser) Alignment.End else Alignment.Start
    val backgroundColor =
        if (message.isUser) Color(0xFF3665F3) else Color(0xFFF7F7F7)  // Blue for user (Android primary blue), gray for AI
    val textColor = if (message.isUser) Color.White else Color.Black

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        if (!message.isUser) {
            // Circular avatar icon for AI messages
            Icon(
                imageVector = Icons.Default.Android,  // Placeholder robot icon; replace with your drawable if needed
                contentDescription = "AI Avatar",
                tint = Purple40,  // Tint to match theme
                modifier = Modifier
                    .size(40.dp)  // Adjust size to roughly match bubble height
                    .clip(CircleShape)  // Circular shape
                    .background(Color(0xFFF7F7F7))  // White background for the circle (adjust as needed)
                    .padding(4.dp)  // Padding inside the circle
            )
            Spacer(modifier = Modifier.width(8.dp))  // Space between icon and bubble
        }

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))  // Rounded corners like screenshot
                .background(backgroundColor)
                .padding(12.dp)
                .weight(0.8f, fill = false)  // Limit width to avoid full-width bubbles
        ) {
            Text(
                text = message.text,
                color = textColor,
                fontSize = 14.sp
            )
        }

        if (message.isUser) {
            // Optional: Add a user avatar here if desired, but per request, only for AI
        }
    }
}