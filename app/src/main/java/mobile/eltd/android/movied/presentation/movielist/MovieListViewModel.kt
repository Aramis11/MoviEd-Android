package mobile.eltd.android.movied.presentation.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.domain.usecase.GetPopularMoviesUseCase

class MovieListViewModel(
    getPopularMoviesUseCase: GetPopularMoviesUseCase
) : ViewModel() {

    val movies: Flow<PagingData<Movie>> = getPopularMoviesUseCase()
        .cachedIn(viewModelScope)
}

//cachedIn: le dice a paoing 3 que gurde en memoria el pagindata atado al ciclo de vida del viewmodel, no de la pantalla.


//_state es MutableStateFlow porque queremos modificarlo desde aqui
//state es StateFlow porque de esa forma asegurtamos que solo se puede leer y no modificar desde la UI

//MVI: el estado tiene un solo dueño, se cmabia de una sola manera.

//Model: Este es el estado de la UI (model) -> es lo que la UI tiene que mostrar ahora mismo
//View: es la screen, la unica función es leer el state actual y dibujarlo
//Intent: es una intención, no el gesto fisico. botón reintentar o un swipe pull to refresh, puede ser el mismo intent de reintentar (Retry)
//la view no dice, "me tocaron aca", dice, el usuario quiere reintentar.