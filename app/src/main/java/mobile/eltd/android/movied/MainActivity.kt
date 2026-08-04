package mobile.eltd.android.movied

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import mobile.eltd.android.movied.presentation.movielist.MovieListScreen

class MainActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
            setContent {
                MaterialTheme {
                    MovieListScreen()
            }
        }
    }
}