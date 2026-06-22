package mir.app.headless.t3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import mir.app.headless.platform.openUrl
import mir.app.headless.t3.api.T3ApiClient
import mir.app.headless.t3.api.T3Config
import mir.app.headless.t3.model.T3InitialData
import mir.app.headless.t3.model.T3Navigation
import mir.app.headless.t3.model.T3Page
import mir.app.headless.t3.navigation.T3Navigator
import mir.app.headless.t3.navigation.T3Route
import mir.app.headless.t3.util.T3LinkUtils

class T3ViewModel(
    private val apiClient: T3ApiClient = T3ApiClient(),
    private val navigator: T3Navigator,
    private val config: T3Config = T3Config(),
) : ViewModel() {

    private val _initialDataState = MutableStateFlow<T3UiState<T3InitialData>>(T3UiState.Loading)
    val initialDataState: StateFlow<T3UiState<T3InitialData>> = _initialDataState.asStateFlow()

    private val _pageState = MutableStateFlow<T3UiState<T3Page>>(T3UiState.Loading)
    val pageState: StateFlow<T3UiState<T3Page>> = _pageState.asStateFlow()

    val currentRoute: StateFlow<T3Route> = navigator.currentRoute
    val navigationDirection = navigator.navigationDirection

    private var pageLoadJob: Job? = null

    init {
        loadInitialData()
    }

    fun loadInitialData() {
        viewModelScope.launch {
            _initialDataState.value = T3UiState.Loading
            try {
                val data = apiClient.getInitialData()
                _initialDataState.value = T3UiState.Success(data)
            } catch (e: Exception) {
                _initialDataState.value = T3UiState.Error(e.message ?: "Failed to load navigation")
            }
        }
    }

    fun loadPage(route: T3Route) {
        pageLoadJob?.cancel()
        _pageState.value = T3UiState.Loading
        pageLoadJob = viewModelScope.launch {
            try {
                fetchPageWithRedirects(route)
            } catch (e: Exception) {
                _pageState.value = T3UiState.Error(e.message ?: "Failed to load page")
            }
        }
    }

    fun onNavigate(href: String) {
        if (T3LinkUtils.isInternalCmsLink(href, config.baseUrl)) {
            navigator.navigate(href, config.baseUrl)
        } else {
            openUrl(href)
        }
    }

    fun onNavigationItemClick(item: T3Navigation) {
        if (item.link.isBlank()) return
        if (T3LinkUtils.isInternalCmsLink(item.link, config.baseUrl)) {
            navigator.navigate(item.link, config.baseUrl)
        } else {
            openUrl(item.link)
        }
    }

    fun onBack(): Boolean = navigator.navigateBack()

    private suspend fun fetchPageWithRedirects(route: T3Route, depth: Int = 0) {
        if (depth > 5) {
            _pageState.value = T3UiState.Error("Too many redirects")
            return
        }

        val page = apiClient.getPage(route.apiPath)
        val redirectUrl = page.redirectUrl
        if (!redirectUrl.isNullOrBlank()) {
            if (T3LinkUtils.isInternalCmsLink(redirectUrl, config.baseUrl)) {
                val newRoute = T3LinkUtils.normalizeInternalPath(redirectUrl, config.baseUrl)
                navigator.replace(newRoute)
                fetchPageWithRedirects(newRoute, depth + 1)
            } else {
                openUrl(redirectUrl)
                _pageState.value = T3UiState.Success(page)
            }
            return
        }

        _pageState.value = T3UiState.Success(page)
    }
}
