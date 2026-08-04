package mobile.eltd.android.movied.presentation.movielist

import mobile.eltd.android.movied.domain.model.Movie


//Este es el estado de la UI (model) -> es lo que la UI tiene que mostrar ahora mismo
data class MovieListState(
    val isLoading: Boolean = false,
    val movies: List<Movie> = emptyList(),
    val error: String? = null
)

//este es el UIState -> cada vez que se cambia el estado se crea una copia. nunca se muta un estado existente.
// CLAVE: el estado siepre es inmutable, se reemplaza entero.