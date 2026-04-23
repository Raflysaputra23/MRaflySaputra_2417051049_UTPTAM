package ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mraflysaputra_2417051049_utptam.R

@Composable
fun HalamanDetailTugas(modifier: Modifier = Modifier, navController: NavController) {
    Column(modifier = modifier.fillMaxSize().background(Color(0xFFf7ebf0)).padding(PaddingValues(14.dp))) {
        Row(
            modifier = Modifier.fillMaxWidth().clip(shape = RoundedCornerShape(16.dp))
                .background(Color(0xFFFC0362)).padding(PaddingValues(all = 20.dp)),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            IconButton (onClick = ({ navController.navigate("HalamanTugas") })) {
                Icon( imageVector = Icons.Default.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp),
                    tint = Color(0xFFFFFFFF))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Detail Tugas Teknologi Aplikasi Mobile",
                    fontWeight = FontWeight.Bold,
                    lineHeight = 28.sp,
                    fontSize = 25.sp,
                    color = Color(0xFFFFFFFF)
                )
            }
        }
        Spacer(modifier = Modifier.size(14.dp))
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Image(painter = painterResource(R.drawable.mobile), contentDescription = null, modifier = Modifier.fillMaxWidth().clip(shape = RoundedCornerShape(12.dp)))
            Column(modifier = Modifier.padding(PaddingValues(horizontal = 6.dp, vertical = 10.dp))) {
                Text(text = "Teknologi Aplikasi Mobile", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF000000))
                Text(text = "Status: Belum Selesai", fontSize = 14.sp, color = Color(0xFFFC0362), fontWeight = FontWeight.SemiBold)
            }
            Column(modifier = Modifier.fillMaxWidth().clip(shape = RoundedCornerShape(8.dp)).background(Color(0xFFFFFFFF)).padding(PaddingValues(all = 20.dp)), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "Deskripsi Tugas", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFFC0362))
                Text(text = "Mempelajari JetPack Compose dan navigasi antar layar", fontSize = 14.sp, color = Color(0xFF000000))
            }
            Spacer(modifier = Modifier.weight(1f))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { navController.navigate("HalamanTugas") }, colors = ButtonDefaults.buttonColors(Color(0xFFf7d0e0)), modifier = Modifier.weight(1f).padding(PaddingValues(vertical = 8.dp))) {
                    Text(text = "kembali", color = Color(0xFFFC0362))
                }
                Button(onClick = { }, colors = ButtonDefaults.buttonColors(Color(0xFFFC0362), contentColor = Color(0xFFFFFFFF)), modifier = Modifier.weight(1f).padding(PaddingValues(vertical = 8.dp))) {
                    Text(text = "Tandai Selesai", color = Color(0xFFFFFFFF))
                }
            }
        }

    }
}