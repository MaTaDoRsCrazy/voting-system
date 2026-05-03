package com.example.votingmobile.presentation.polls

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PollDetailsScreen(
    viewModel: PollDetailsViewModel,
    pollId: Long,
    onBackClick: () -> Unit,
    onVoteClick: () -> Unit,
    onResultsClick: () -> Unit
) {
    LaunchedEffect(pollId) {
        viewModel.load(pollId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Poll details") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        when {
            viewModel.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(modifier = Modifier.padding(24.dp))
                }
            }

            viewModel.error != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = viewModel.error ?: "Error", color = MaterialTheme.colorScheme.error)
                }
            }

            viewModel.poll != null -> {
                val poll = requireNotNull(viewModel.poll)
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Text(
                                    text = poll.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = poll.description ?: "No description")
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(text = "Status: ${poll.status.name}")
                                Text(text = "Type: ${poll.type.name}")
                                Text(text = "Starts: ${poll.startsAt.replace("T", " ").replace("Z", "")}")
                                Text(text = "Ends: ${poll.endsAt.replace("T", " ").replace("Z", "")}")
                                Spacer(modifier = Modifier.height(12.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Button(
                                        onClick = onVoteClick,
                                        enabled = poll.status == com.example.votingmobile.domain.model.PollStatus.ACTIVE &&
                                            poll.alreadyVoted != true
                                    ) {
                                        Text(if (poll.alreadyVoted == true) "Already voted" else "Vote")
                                    }
                                    Button(onClick = onResultsClick) {
                                        Text("Results")
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = "Options",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    items(poll.options) { option ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = option.text,
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }
        }
    }
}
