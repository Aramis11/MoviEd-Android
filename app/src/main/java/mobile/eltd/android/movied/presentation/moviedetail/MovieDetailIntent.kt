package mobile.eltd.android.movied.presentation.moviedetail

sealed interface MovieDetailIntent {
    data class LoadDetail(val movieId: Int): MovieDetailIntent
    data object Retry : MovieDetailIntent
}