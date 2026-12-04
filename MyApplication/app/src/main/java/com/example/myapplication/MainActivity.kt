package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.myapplication.data.local.AppDatabase
import com.example.myapplication.data.repository.ProdutoRepository
import com.example.myapplication.ui.produtos.ProdutoListScreen
import com.example.myapplication.ui.produtos.ProdutoViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Banco local (Room) + Repository + ViewModel da listagem de produtos.
        // O banco é criado na primeira abertura; o seed dos exemplos acontece
        // no ProdutoViewModel, só quando a tabela está vazia.
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "agnello.db"
        ).build()
        val repository = ProdutoRepository(database.produtoDao())
        setContent {
            MyApplicationTheme {
                val produtoViewModel: ProdutoViewModel =
                    viewModel(factory = ProdutoViewModel.Factory(repository))
                MyApplicationApp(produtoViewModel)
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun MyApplicationApp(produtoViewModel: ProdutoViewModel? = null) {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            if (currentDestination == AppDestinations.HOME && produtoViewModel != null) {
                ProdutoListScreen(
                    viewModel = produtoViewModel,
                    modifier = Modifier.padding(innerPadding)
                )
            } else {
                Greeting(
                    name = "Android",
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Home", R.drawable.ic_home),
    FAVORITES("Favorites", R.drawable.ic_favorite),
    PROFILE("Profile", R.drawable.ic_account_box),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}
