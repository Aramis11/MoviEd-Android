package mobile.eltd.android.movied.presentation.movielist

sealed interface MovieListIntent {
    data object LoadMovies: MovieListIntent
    data object Retry : MovieListIntent
}