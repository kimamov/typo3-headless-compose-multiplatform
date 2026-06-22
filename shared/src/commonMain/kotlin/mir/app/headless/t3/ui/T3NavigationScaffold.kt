package mir.app.headless.t3.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import mir.app.headless.t3.model.T3InitialData
import mir.app.headless.t3.model.T3Navigation
import mir.app.headless.t3.viewmodel.T3UiState
import mir.app.headless.t3.viewmodel.T3ViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun T3NavigationScaffold(
    viewModel: T3ViewModel,
    modifier: Modifier = Modifier,
) {
    val initialDataState by viewModel.initialDataState.collectAsState()
    val currentRoute by viewModel.currentRoute.collectAsState()
    val pageState by viewModel.pageState.collectAsState()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val pageTitle = when (val state = pageState) {
        is T3UiState.Success -> state.data.meta.title
        else -> "TYPO3 Headless"
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    text = "Navigation",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp),
                )
                when (val state = initialDataState) {
                    is T3UiState.Success -> {
                        val data = state.data
                        data.navigation.forEach { root ->
                            T3DrawerNavigationTree(
                                item = root,
                                currentPath = currentRoute.path,
                                onItemClick = { item ->
                                    viewModel.onNavigationItemClick(item)
                                    scope.launch { drawerState.close() }
                                },
                            )
                        }
                        data.externalLinks?.let { links ->
                            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                            Text(
                                text = "External",
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                            )
                            links.forEach { link ->
                                NavigationDrawerItem(
                                    label = { Text(link.title) },
                                    selected = false,
                                    onClick = {
                                        viewModel.onNavigationItemClick(link)
                                        scope.launch { drawerState.close() }
                                    },
                                )
                            }
                        }
                    }

                    T3UiState.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    is T3UiState.Error -> {
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(16.dp),
                        )
                    }
                }
            }
        },
        modifier = modifier,
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        AnimatedContent(
                            targetState = pageTitle,
                            transitionSpec = {
                                fadeIn(tween(200)) togetherWith fadeOut(tween(200))
                            },
                            label = "t3PageTitle",
                        ) { title ->
                            Text(title)
                        }
                    },
                    navigationIcon = {
                        TextButton(onClick = { scope.launch { drawerState.open() } }) {
                            Text("Menu")
                        }
                    },
                    actions = {
                        TextButton(onClick = { viewModel.onBack() }) {
                            Text("Back")
                        }
                    },
                )
            },
            bottomBar = {
                when (val state = initialDataState) {
                    is T3UiState.Success -> {
                        T3BottomNavigationBar(
                            initialData = state.data,
                            currentPath = currentRoute.path,
                            onItemClick = viewModel::onNavigationItemClick,
                        )
                    }

                    else -> Unit
                }
            },
        ) { padding ->
            T3PageContent(
                viewModel = viewModel,
                modifier = Modifier
                    .padding(padding),
            )
        }
    }
}

@Composable
private fun T3BottomNavigationBar(
    initialData: T3InitialData,
    currentPath: String,
    onItemClick: (T3Navigation) -> Unit,
) {
    val topLevelItems = initialData.navigation.firstOrNull()?.children.orEmpty()
    if (topLevelItems.isEmpty()) return

    Surface(tonalElevation = 3.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 4.dp, vertical = 8.dp),
        ) {
            topLevelItems.forEach { item ->
                val selected = currentPath == item.link ||
                    (item.link != "/" && currentPath.startsWith(item.link))
                TextButton(
                    onClick = { onItemClick(item) },
                    enabled = !selected,
                ) {
                    Text(
                        text = item.title,
                        maxLines = 1,
                        color = if (selected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun T3DrawerNavigationTree(
    item: T3Navigation,
    currentPath: String,
    onItemClick: (T3Navigation) -> Unit,
    depth: Int = 0,
) {
    NavigationDrawerItem(
        label = { Text(item.title) },
        selected = currentPath == item.link,
        onClick = { onItemClick(item) },
        modifier = Modifier.padding(start = (depth * 16).dp),
    )
    item.children?.forEach { child ->
        T3DrawerNavigationTree(
            item = child,
            currentPath = currentPath,
            onItemClick = onItemClick,
            depth = depth + 1,
        )
    }
}
