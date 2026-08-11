package mobile.eltd.android.movied.data.remote

import mobile.eltd.android.movied.data.remote.dto.MovieDetailDto
import mobile.eltd.android.movied.data.remote.dto.MoviesResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApi {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("page") page: Int,
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ): MoviesResponseDto

    @GET("movie/{movie_id}")
    suspend fun getMovieDetail(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String,
        @Query("language") language: String = "es-ES"
    ) : MovieDetailDto
}

//@query arma parametros después de un ?, ?page=2?&api_key
//@path: reemplaza una parete del propio path antes del ? -> /movie/550

