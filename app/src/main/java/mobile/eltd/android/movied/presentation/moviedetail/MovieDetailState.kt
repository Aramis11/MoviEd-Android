package mobile.eltd.android.movied.presentation.moviedetail

import mobile.eltd.android.movied.domain.model.MovieDetail

data class MovieDetailState(
    val movieDetail: MovieDetail? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)