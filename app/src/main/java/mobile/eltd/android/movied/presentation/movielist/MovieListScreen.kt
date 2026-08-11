package mobile.eltd.android.movied.presentation.movielist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.presentation.components.MovieCard
import org.koin.androidx.compose.koinViewModel

//MVI-> View: es la screen, la unica función es leer el state actual y dibujarlo
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieListScreen(
    onMovieClick: (Int) -> Unit,
    viewModel: MovieListViewModel = koinViewModel()
) {
    // 3. La View solo LEE el State, nunca lo toca
    val movies: LazyPagingItems<Movie> = viewModel.movies.collectAsLazyPagingItems()
    //

    //movies.loadState.refresh   // cargando desde CERO (primera vez, o un refresh completo)
    //movies.loadState.append    // cargando MÁS datos hacia el FINAL de la lista
    //movies.loadState.prepend   // cargando MÁS datos hacia el PRINCIPIO de la lista

    //refresh.Loading → spinner de pantalla completa (no hay nada más que mostrar todavía, es la primera carga)
    //append.Loading → spinner chiquito, al final de la grilla (ya hay contenido visible, solo se está agregando más)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Populares")}
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 12.dp,
                start = 12.dp,
                end = 12.dp,
                bottom = 12.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                count = movies.itemCount,
                key = movies.itemKey { it.id }
            ) { index ->
                val movie = movies[index]
                if (movie != null) {
                    MovieCard(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )
                }
            }

            when (movies.loadState.append) {
                is LoadState.Error -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Error cargando las peliculas")
                            Button(onClick = {
                                movies.retry()
                            }) {
                                Text("Reintentar")
                            }
                        }
                    }
                }

                is LoadState.Loading -> {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                else -> Unit
            }
        }

        //Primera carga
        when (val refreshState = movies.loadState.refresh) {
            is LoadState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is LoadState.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("Error: ${refreshState.error.message}")
                    Button(onClick = { movies.retry() }) {
                        Text("Reintentar")
                    }
                }
            }

            else -> Unit
        }
    }
}

//collectAsStateWithLifecycle = convierte el StateFlow en un State de compose.
//La parte "with lifecycle" esta función además vincula la suscripción al ciclo de vida de la pantalla (Activity/Fragment).
// Si la app pasa a segundo plano, deja de escuchar el StateFlow automáticamente (para no gastar batería/CPU actualizando una UI que nadie ve),
// y se vuelve a suscribir solo cuando la pantalla vuelve a estar visible
//Compose (y StateFlow) detectan cambios comparando referencias/igualdad de objetos por eso usamos el copy