package mobile.eltd.android.movied.data.mapper

import mobile.eltd.android.movied.data.remote.dto.MovieDetailDto
import mobile.eltd.android.movied.domain.model.MovieDetail

private const val TMDB_POSTER_URL = "https://image.tmdb.org/t/p/w342"
private const val TMDB_BACKDROP_URL = "https://image.tmdb.org/t/p/w780"

fun MovieDetailDto.toDomain(): MovieDetail {
    return MovieDetail(
        id = id,
        title = title,
        overview = overview,
        posterUrl = posterPath?.let { "$TMDB_POSTER_URL$it" },
        backdropUrl = backdropPath?.let { "$TMDB_BACKDROP_URL$it" },
        rating = voteAverage,
        releaseDate = releaseDate,
        runtimeMinutes = runtime,
        genres = genres.map { it.name }
    )
}