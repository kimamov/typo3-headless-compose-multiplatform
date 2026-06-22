package mir.app.headless.t3.viewmodel

sealed interface T3UiState<out T> {
    data object Loading : T3UiState<Nothing>
    data class Success<T>(val data: T) : T3UiState<T>
    data class Error(val message: String) : T3UiState<Nothing>
}
