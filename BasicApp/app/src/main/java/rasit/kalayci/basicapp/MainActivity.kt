package rasit.kalayci.basicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider

import rasit.kalayci.basicapp.ui.theme.BasicAppTheme
import rasit.kalayci.basicapp.view.HomePage
import rasit.kalayci.basicapp.viewmodel.HomeViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = ViewModelProvider(this).get(HomeViewModel::class.java)
        setContent {
            BasicAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        HomePage(modifier = Modifier.fillMaxSize(), viewModel = viewModel)



                }
            }
        }
    }
}

