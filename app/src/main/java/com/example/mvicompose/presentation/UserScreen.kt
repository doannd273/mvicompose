package com.example.mvicompose.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mvicompose.BuildConfig
import com.example.mvicompose.domain.model.User
import com.example.mvicompose.ui.theme.MVIComposeTheme

@Composable
fun UserScreen(
    modifier: Modifier = Modifier,
    viewModel: UserViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    // Bắn Intent LoadUsers khi màn hình vừa mở lên
    LaunchedEffect(Unit) {
        viewModel.processIntent(UserIntent.LoadUsers)
    }

    UserScreenContent(
        state = state,
        onRetry = { viewModel.processIntent(UserIntent.LoadUsers) },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun UserScreenContent(
    state: UserState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    val buildVariant = listOf(BuildConfig.FLAVOR, BuildConfig.BUILD_TYPE)
        .filter { it.isNotBlank() }
        .joinToString(separator = " ") { it.uppercase() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MVI Users App ($buildVariant)") }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> CircularProgressIndicator()
                state.error != null -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "Lỗi: ${state.error}", color = MaterialTheme.colorScheme.error)
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(onClick = onRetry) {
                            Text("Thử lại")
                        }
                    }
                }

                state.users.isNotEmpty() -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(state.users, key = { it.id }) { user ->
                            UserItem(user)
                        }
                    }
                }
            }
        }
    }
}

@Preview(name = "UserScreen - Users", showBackground = true)
@Composable
private fun UserScreenUsersPreview() {
    MVIComposeTheme(dynamicColor = false) {
        UserScreenContent(
            state = UserState(users = previewUsers),
            onRetry = {}
        )
    }
}

@Preview(name = "UserScreen - Loading", showBackground = true)
@Composable
private fun UserScreenLoadingPreview() {
    MVIComposeTheme(dynamicColor = false) {
        UserScreenContent(
            state = UserState(isLoading = true),
            onRetry = {}
        )
    }
}

@Preview(name = "UserScreen - Error", showBackground = true)
@Composable
private fun UserScreenErrorPreview() {
    MVIComposeTheme(dynamicColor = false) {
        UserScreenContent(
            state = UserState(error = "Network timeout"),
            onRetry = {}
        )
    }
}

private val previewUsers = listOf(
    User(id = 1, name = "Leanne Graham", email = "leanne@example.com"),
    User(id = 2, name = "Ervin Howell", email = "ervin@example.com"),
    User(id = 3, name = "Clementine Bauch", email = "clementine@example.com")
)

@Composable
fun UserItem(
    user: User
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.name, style = MaterialTheme.typography.titleMedium)
            Text(text = user.email, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
