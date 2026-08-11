package mobile.eltd.android.movied.data.mapper

import mobile.eltd.android.movied.data.remote.dto.MovieDto
import mobile.eltd.android.movied.domain.model.Movie

private const val TMDB_IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"

fun MovieDto.toDomain(): Movie {
    return Movie(
        id = id,
        title = title,
        overview =  overview,
        posterUrl = posterPath?.let { "$TMDB_IMAGE_BASE_URL$it" },
        rating = voteAverage
    )
}