package mir.app.headless

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import mir.app.headless.t3.T3Defaults
import mir.app.headless.t3.navigation.T3Navigator
import mir.app.headless.t3.ui.T3NavigationScaffold
import mir.app.headless.t3.viewmodel.T3ViewModel

@Composable
@Preview
fun App() {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                add(KtorNetworkFetcherFactory())
            }
            .build()
    }

    T3Defaults.register()

    val navigator = remember { T3Navigator() }
    val viewModel: T3ViewModel = viewModel {
        T3ViewModel(navigator = navigator)
    }

    MaterialTheme {
        T3NavigationScaffold(viewModel = viewModel)
    }
}
