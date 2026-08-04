package mobile.eltd.android.movied.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import mobile.eltd.android.movied.BuildConfig
import mobile.eltd.android.movied.data.remote.TmdbApi
import mobile.eltd.android.movied.data.repository.MovieRepositoryImpl
import mobile.eltd.android.movied.domain.repository.MovieRepository
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit


val dataModule = module {
    single<TmdbApi> {
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .client(
                OkHttpClient.Builder()
                    .addInterceptor(HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    })
                    .build()
            )
            .addConverterFactory(
                Json { ignoreUnknownKeys = true }
                    .asConverterFactory("application/json".toMediaType())
            )
            .build()
            .create(TmdbApi::class.java)
    }

    single<MovieRepository> {
        MovieRepositoryImpl(api = get(), apiKey = BuildConfig.TMDB_API_KEY)
    }

}