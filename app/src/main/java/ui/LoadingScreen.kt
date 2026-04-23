package ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoadingScreen(navController: NavController) {
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(2000)
        navController.navigate("HalamanTugas") {
            popUpTo("LoadingScreen") { inclusive = true }
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFf7ebf0)), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator(
            modifier = Modifier.size(30.dp),
            trackColor = Color(0xFFFC0362),
            color = Color(0xFFf7ebf0),
            strokeWidth = 2.dp
        )
        Spacer(modifier = Modifier.size(4.dp))
        Text(text = "Memuat Data Tugas...", color = Color(0xFF000000))
    }
}