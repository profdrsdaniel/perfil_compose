package br.com.ulbra.perfil.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.ulbra.perfil.R
import coil.compose.AsyncImage

@Composable
fun CardPerfilComponent(nome: String, profissao: String, fotoUrl: String) {
    val isPreview = LocalInspectionMode.current

    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(12.dp)) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {


            if (isPreview) {
                Image(
                    painter = painterResource(R.drawable.ic_launcher_background),
                    contentDescription = nome,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

            } else {
                AsyncImage(
                    model = fotoUrl,
                    contentDescription = nome,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                )
            }

            Column {
                Text(text = nome, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(text = profissao, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CardPerfilComponentPreview() {
    CardPerfilComponent("teste", "profissao", "https://i.pravatar.cc/150?u=daniel")
}