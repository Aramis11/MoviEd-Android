package mobile.eltd.android.movied.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import mobile.eltd.android.movied.data.mapper.toDomain
import mobile.eltd.android.movied.data.remote.TmdbApi
import mobile.eltd.android.movied.domain.model.Movie

class MoviePagingSource(
    private val api: TmdbApi,
    private val apiKey: String
) : PagingSource<Int, Movie>() {


    //getRefreshKey: esta función responde a si el usuario hace pull to refresh o en caso de que
    // se necesite reconstruir la lista desde 0.  desde que pagina deberiamos arranchar ?

    //anchorPosition nos dice la posición del item que el usuario tiene visible en pantalla en ese momento.
    //basicamente es un patron de google, siempre se escribe igual.

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return  state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1

        return try {
            val response = api.getPopularMovies(page, apiKey)
            val movies = response.results.map { it.toDomain() }

            LoadResult.Page(
                data = movies,
                prevKey = if(page == 1) null else page -1,
                nextKey = if(page >= response.totalPages) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}

//PagingSource: es una clase abrstracta, se le define como buscar las peliculas y nada más.
// int, es la key que identica cada pagina. se pone int porque así es la api, pero en caso tal puede ser un string


// func load: params es la key, número de pagina que la liberpia quiere cargar.