package mir.app.headless.t3.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import mir.app.headless.t3.model.T3Page
import mir.app.headless.t3.navigation.T3NavigationDirection
import mir.app.headless.t3.navigation.T3Route
import mir.app.headless.t3.viewmodel.T3UiState
import mir.app.headless.t3.viewmodel.T3ViewModel

private const val PAGE_TRANSITION_DURATION_MS = 300

@Composable
fun T3PageContent(
    viewModel: T3ViewModel,
    modifier: Modifier = Modifier,
) {
    val currentRoute by viewModel.currentRoute.collectAsState()
    val navigationDirection by viewModel.navigationDirection.collectAsState()
    val pageState by viewModel.pageState.collectAsState()

    LaunchedEffect(currentRoute) {
        viewModel.loadPage(currentRoute)
    }

    AnimatedContent(
        targetState = currentRoute,
        modifier = modifier.fillMaxSize(),
        transitionSpec = { pageTransition(navigationDirection) },
        contentKey = { it.apiPath },
        label = "t3PageContent",
    ) { route ->
        T3PageContentBody(
            route = route,
            pageState = pageState,
            onNavigate = viewModel::onNavigate,
        )
    }
}

private fun AnimatedContentTransitionScope<T3Route>.pageTransition(
    direction: T3NavigationDirection,
): ContentTransform {
    val slideSpec: TweenSpec<IntOffset> = tween(durationMillis = PAGE_TRANSITION_DURATION_MS)
    val fadeSpec: TweenSpec<Float> = tween(durationMillis = PAGE_TRANSITION_DURATION_MS)

    return when (direction) {
        T3NavigationDirection.Forward -> {
            slideInHorizontally(animationSpec = slideSpec) { fullWidth -> fullWidth } + fadeIn(
                animationSpec = fadeSpec,
            ) togetherWith slideOutHorizontally(animationSpec = slideSpec) { fullWidth -> -fullWidth / 3 } + fadeOut(
                animationSpec = fadeSpec,
            )
        }

        T3NavigationDirection.Back -> {
            slideInHorizontally(animationSpec = slideSpec) { fullWidth -> -fullWidth / 3 } + fadeIn(
                animationSpec = fadeSpec,
            ) togetherWith slideOutHorizontally(animationSpec = slideSpec) { fullWidth -> fullWidth } + fadeOut(
                animationSpec = fadeSpec,
            )
        }

        T3NavigationDirection.Replace -> {
            fadeIn(animationSpec = fadeSpec) togetherWith fadeOut(animationSpec = fadeSpec)
        }
    }
}

@Composable
private fun T3PageContentBody(
    route: T3Route,
    pageState: T3UiState<T3Page>,
    onNavigate: (String) -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        when (val state = pageState) {
            T3UiState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                )
            }

            is T3UiState.Error -> {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(16.dp),
                )
            }

            is T3UiState.Success -> {
                if (!state.data.slug.matchesRoute(route)) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 16.dp),
                    ) {
                        state.data.content.entries
                            .sortedBy { (key, _) -> key }
                            .forEach { (_, elements) ->
                                T3ComponentRenderer(
                                    elements = elements,
                                    onNavigate = onNavigate,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                    }
                }
            }
        }
    }
}

private fun String.matchesRoute(route: T3Route): Boolean {
    val normalizedSlug = if (isBlank()) "/" else this
    return normalizedSlug == route.path
}
