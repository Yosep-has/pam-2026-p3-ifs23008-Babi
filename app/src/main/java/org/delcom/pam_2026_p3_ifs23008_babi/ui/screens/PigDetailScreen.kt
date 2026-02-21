package org.delcom.pam_2026_p3_ifs23008_babi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23008_babi.data.DummyData
import org.delcom.pam_2026_p3_ifs23008_babi.data.PigData
import org.delcom.pam_2026_p3_ifs23008_babi.helper.RouteHelper
import org.delcom.pam_2026_p3_ifs23008_babi.ui.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23008_babi.ui.components.LoadingUI
import org.delcom.pam_2026_p3_ifs23008_babi.ui.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23008_babi.ui.theme.DelcomTheme

@Composable
fun PigDetailScreen(
    navController: NavHostController,
    pigName: String
) {
    var pig by remember { mutableStateOf<PigData?>(null) }

    LaunchedEffect(Unit) {
        pig = DummyData.getPigData().find { it.nama == pigName }
        if (pig == null) {
            RouteHelper.back(navController)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (pig != null) {
            TopAppBarComponent(
                navController = navController,
                title = pigName,
                showBackButton = true
            )

            Box(modifier = Modifier.weight(1f)) {
                PigDetailUI(pig = pig!!)
            }

            BottomNavComponent(navController = navController)
        } else {
            LoadingUI()
        }
    }
}

@Composable
fun PigDetailUI(
    pig: PigData
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        // Gambar & Nama
        Column(
            modifier = Modifier.padding(vertical = 16.dp)
        ) {
            Image(
                painter = painterResource(id = pig.gambar),
                contentDescription = pig.nama,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = pig.nama,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Asal & Perkembangan
        PigSectionCard(
            title = "Asal & Perkembangan",
            content = pig.deskripsi
        )

        // Ciri-ciri
        PigSectionCard(
            title = "Ciri-ciri",
            content = pig.ciriCiri
        )

        // Keunggulan
        PigSectionCard(
            title = "Keunggulan",
            content = pig.keunggulan
        )
    }
}

@Composable
fun PigSectionCard(
    title: String,
    content: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPigDetailUI() {
    DelcomTheme {
        PigDetailUI(
            pig = DummyData.getPigData()[0]
        )
    }
}