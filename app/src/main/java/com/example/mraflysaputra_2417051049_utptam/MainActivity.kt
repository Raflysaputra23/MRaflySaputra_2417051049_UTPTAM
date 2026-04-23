package com.example.mraflysaputra_2417051049_utptam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mraflysaputra_2417051049_utptam.ui.theme.MRaflySaputra_2417051049_UTPTAMTheme
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import model.Data
import ui.HalamanDetailTugas
import ui.HalamanTugas
import ui.LoadingScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MRaflySaputra_2417051049_UTPTAMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    StudiKasus(
                        name = "Rafly Saputra",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun StudiKasus(name: String, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "LoadingScreen") {
        composable(route = "HalamanTugas") {
            HalamanTugas(modifier = modifier, navController = navController)
        }
        composable(route = "HalamanDetailTugas") {
            HalamanDetailTugas(modifier = modifier, navController = navController)
        }
        composable(route = "LoadingScreen") {
            LoadingScreen(navController = navController)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable

fun GreetingPreview() {
    MRaflySaputra_2417051049_UTPTAMTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            StudiKasus(
                name = "Android",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}