package mobile.eltd.android.movied.presentation.moviedetail

import android.adservices.adid.AdId
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mobile.eltd.android.movied.core.common.Result
import mobile.eltd.android.movied.domain.usecase.GetMovieDetailUseCase

class MovieDetailViewModel(
    private val getMovieDetailUseCase: GetMovieDetailUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MovieDetailState())
    val state: StateFlow<MovieDetailState> = _state.asStateFlow()

    private var currentMovieId: Int? = null

    fun onIntent(intent: MovieDetailIntent) {
        when (intent) {
            is MovieDetailIntent.LoadDetail -> {
                currentMovieId = intent.movieId
                loadDetail(intent.movieId)
            }

            is MovieDetailIntent.Retry -> {
                currentMovieId?.let { loadDetail(it) }
            }
        }
    }

    private fun loadDetail(movieId: Int) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            when (val result = getMovieDetailUseCase(movieId)) {
                is Result.Success -> {
                    _state.value = _state.value.copy(isLoading = false, movieDetail = result.data)
                }

                is Result.Error -> {
                    _state.value = _state.value.copy(isLoading = false, error = result.message)
                }

                is Result.Loading -> Unit

            }
        }
    }
}


