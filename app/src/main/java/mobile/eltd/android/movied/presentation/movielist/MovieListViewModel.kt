package mobile.eltd.android.movied.presentation.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mobile.eltd.android.movied.core.common.Result
import mobile.eltd.android.movied.domain.usecase.GetPopularMoviesUseCase

class MovieListViewModel(
    private val getPopularMoviesUseCase: GetPopularMoviesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MovieListState())
    val state: StateFlow<MovieListState> = _state.asStateFlow()
    //StateFlow -> el observable de solo lectura
    //MutableStateFlow -> la versión que se puede escribir


    fun onIntent(intent: MovieListIntent) {
        when(intent){
            MovieListIntent.LoadMovies -> loadMovies()
            MovieListIntent.Retry -> loadMovies()
        }
    }

    // 2. El ViewModel es el ÚNICO que puede modificar el State
    private fun loadMovies() {
        viewModelScope.launch {
            getPopularMoviesUseCase(page = 1).collect { result ->
                _state.value = when (result) {
                    is Result.Loading -> _state.value.copy(isLoading = true, error = null)
                    is Result.Success -> _state.value.copy(isLoading = false, movies = result.data)
                    is Result.Error -> _state.value.copy(isLoading = false, error = result.message)
                    //Compose (y StateFlow) detectan cambios comparando referencias/igualdad de objetos por eso usamos el copy.
                    //así que necesitan un objeto nuevo para disparar la recomposición
                }
            }
        }
    }
}

//_state es MutableStateFlow porque queremos modificarlo desde aqui
//state es StateFlow porque de esa forma asegurtamos que solo se puede leer y no modificar desde la UI

//MVI: el estado tiene un solo dueño, se cmabia de una sola manera.

//Model: Este es el estado de la UI (model) -> es lo que la UI tiene que mostrar ahora mismo
//View: es la screen, la unica función es leer el state actual y dibujarlo
//Intent: es una intención, no el gesto fisico. botón reintentar o un swipe pull to refresh, puede ser el mismo intent de reintentar (Retry)
//la view no dice, "me tocaron aca", dice, el usuario quiere reintentar.