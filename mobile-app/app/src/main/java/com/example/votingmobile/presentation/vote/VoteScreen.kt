package com.example.votingmobile.presentation.vote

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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.votingmobile.domain.model.PollType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoteScreen(
    viewModel: VoteViewModel,
    pollId: Long,
    onBackClick: () -> Unit,
    onVoteSubmitted: () -> Unit
) {
    LaunchedEffect(pollId) {
        viewModel.load(pollId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Vote") },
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
                        Text(
                            text = poll.title,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (poll.type == PollType.SINGLE_CHOICE) {
                                "Choose one answer"
                            } else {
                                "Choose one or more answers"
                            }
                        )
                    }

                    items(poll.options) { option ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                if (poll.type == PollType.SINGLE_CHOICE) {
                                    RadioButton(
                                        selected = viewModel.selectedOptionIds.contains(option.id),
                                        onClick = { viewModel.toggleOption(option.id) }
                                    )
                                } else {
                                    Checkbox(
                                        checked = viewModel.selectedOptionIds.contains(option.id),
                                        onCheckedChange = { viewModel.toggleOption(option.id) }
                                    )
                                }
                                Text(text = option.text)
                            }
                        }
                    }

                    item {
                        viewModel.error?.let { error ->
                            Text(text = error, color = MaterialTheme.colorScheme.error)
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        Button(
                            onClick = { viewModel.submit(onVoteSubmitted) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = viewModel.selectedOptionIds.isNotEmpty() && !viewModel.isSubmitting
                        ) {
                            Text(if (viewModel.isSubmitting) "Submitting..." else "Submit vote")
                        }
                    }
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = viewModel.error ?: "Poll not found", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
