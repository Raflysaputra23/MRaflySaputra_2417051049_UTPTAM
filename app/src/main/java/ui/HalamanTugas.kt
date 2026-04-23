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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mraflysaputra_2417051049_utptam.R
import model.Data

@Composable
fun HalamanTugas(modifier: Modifier = Modifier, navController: NavController) {
    val data = Data.datas

    Column(modifier = modifier.background(Color(0xFFf7ebf0)).padding(PaddingValues(14.dp))) {
        Row(modifier = Modifier.fillMaxWidth().clip(shape = RoundedCornerShape(16.dp)).background(Color(0xFFFC0362)).padding(PaddingValues(all = 20.dp)), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(18.dp)) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                modifier = Modifier.size(30.dp).clip(shape = RoundedCornerShape(50.dp))
                    .background(Color(0xFFFFFFFF)),
                tint = Color(0xFF000000)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Daftar Tugas Kuliah",
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    color = Color(0xFFFFFFFF)
                )
                Text(text = "6 tugas belum selesai", fontSize = 14.sp, color = Color(0xFFFFFFFF))
            }
        }
        Spacer(modifier = Modifier.size(12.dp))
        LazyColumn(modifier = Modifier.fillMaxWidth(),verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(data) { d ->
                Column(modifier = Modifier.fillMaxWidth().clip(shape = RoundedCornerShape(16.dp)).background(Color(0xFFf7bcd2)).padding(PaddingValues(all = 20.dp)), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Image(painter = painterResource(id = d.image),
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth().height(110.dp).clip(shape = RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop)
                    Text(text = d.judul, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF000000), modifier = Modifier.padding(PaddingValues(top = 4.dp)))
                    Text(text = d.deskripsi, fontSize = 14.sp, color = Color(0X80000000))
                    Button(onClick = {( navController.navigate("HalamanDetailTugas") )}, shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(Color(0xFFFC0362)), modifier = Modifier.fillMaxWidth().padding(PaddingValues(vertical = 8.dp))) {
                        Text(text = "Tandai Sudah Selesai", color = Color(0xFFFFFFFF))
                    }
                }
            }
        }
//
    }
}