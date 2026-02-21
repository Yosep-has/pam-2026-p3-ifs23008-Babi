package org.delcom.pam_2026_p3_ifs23008_babi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23008_babi.data.DummyData
import org.delcom.pam_2026_p3_ifs23008_babi.data.PigData
import org.delcom.pam_2026_p3_ifs23008_babi.helper.RouteHelper
import org.delcom.pam_2026_p3_ifs23008_babi.ui.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23008_babi.ui.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23008_babi.ui.theme.DelcomTheme

@Composable
fun PigScreen(
    navController: NavHostController,
) {
    // Load data
    var pigs by remember { mutableStateOf(DummyData.getPigData()) }
    var searchQuery by remember { mutableStateOf("") }

    fun onOpen(pigName: String) {
        RouteHelper.to(
            navController = navController,
            destination = "pigs/$pigName"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar
        TopAppBarComponent(
            navController = navController,
            title = "Pig List",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { query ->
                searchQuery = query
                pigs = DummyData.getPigData().filter {
                    it.nama.lowercase().contains(query.lowercase())
                }
            }
        )

        // Content
        Box(
            modifier = Modifier.weight(1f)
        ) {
            PigsUI(
                pigs = pigs,
                onOpen = ::onOpen
            )
        }

        // Bottom Nav
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun PigsUI(
    pigs: List<PigData>,
    onOpen: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(pigs) { pig ->
            PigItemUI(
                pig = pig,
                onOpen = onOpen
            )
        }
    }

    if (pigs.isEmpty()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Text(
                text = "Tidak ada data!",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun PigItemUI(
    pig: PigData,
    onOpen: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onOpen(pig.nama) },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = pig.gambar),
                contentDescription = pig.nama,
                modifier = Modifier
                    .size(70.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = pig.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = pig.deskripsi,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun PreviewPigsUI() {
    DelcomTheme {
        PigsUI(
            pigs = DummyData.getPigData(),
            onOpen = {}
        )
    }
}