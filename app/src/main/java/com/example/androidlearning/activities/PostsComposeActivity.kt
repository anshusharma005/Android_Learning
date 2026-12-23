package com.example.androidlearning.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.androidlearning.application.AndroidLearningApp
import com.example.androidlearning.network.PostDto
import com.example.androidlearning.repository.PostRepository
import com.example.androidlearning.sealed_classes.UiState
import com.example.androidlearning.view_models.PostsViewModel
import com.example.androidlearning.view_models.ViewModelFactory
import javax.inject.Inject

class PostsComposeActivity : ComponentActivity() {

    @Inject
    lateinit var repository: PostRepository

    private val viewModel: PostsViewModel by viewModels {
        ViewModelFactory { PostsViewModel(repository) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as AndroidLearningApp).appComponent.inject(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val context = LocalContext.current
            LaunchedEffect(Unit) {
                viewModel.events.collect { msg ->
                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                }
            }
            MaterialTheme {
                val state by viewModel.postsState.collectAsStateWithLifecycle()
                PostsScreen(
                    state = state,
                    onRetry = { viewModel.fetchPosts() },
                    onPostClick = { post -> viewModel.fetchPostById(post.id) },
                    onCreatePost = { viewModel.createSamplePost() }
                )
            }
        }
    }
}

@Composable
fun PostsScreen(
    state: UiState<List<PostDto>>,
    onRetry: () -> Unit,
    onPostClick: (PostDto) -> Unit,
    onCreatePost: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Posts (Compose + Retrofit)") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onCreatePost) {
                Text("+")
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Error -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = state.message, color = MaterialTheme.colorScheme.error)
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = onRetry) { Text("Retry") }
                }

                is UiState.Success -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items = state.data, key = { it.id }) { post ->
                        PostCard(post = post, onClick = { onPostClick(post) })
                    }
                }
            }
        }
    }
}

@Composable
private fun PostCard(post: PostDto, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "#${post.id} ${post.title}",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PostsScreenPreview() {
    MaterialTheme {
        PostsScreen(
            state = UiState.Success(
                listOf(PostDto(1, 1, "Sample Title", "Sample post body in Compose!"))
            ),
            onRetry = {},
            onPostClick = {},
            onCreatePost = {}
        )
    }
}