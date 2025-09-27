package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                ArtSpaceLayout()
            }
        }
    }
}

    data class Artwork(
    @DrawableRes val imageId: Int,
    val artworkTitle: String,
    val artworkArtist: String,
    val artworkYear: String,
)

val ArtworkDataList: List<Artwork> = listOf(
    Artwork(R.drawable.sticker_smash, "Sailing Under the Bridge", "Kat Kuan", "(2017)"),
    Artwork(R.drawable.naina_s_painting, "Sunset Painting of Naina", "Naina Mehta", "(2024)"),
    Artwork(R.drawable.rishaedited, "Krishnakala in Vrindawan", "Risha Gupta", "(2021)"),
    Artwork(R.drawable.androidparty, "Android Party", "Android Developers", "(2020)"),
    Artwork(
        R.drawable.alena_aenami_eclipse_1k,
        "Eclipse of the Apocalypse",
        "Alena Aenami",
        "(2013)"
    ),
    Artwork(R.drawable.sketchbook, "Rough Sketches", "Anurag Mehra", "(2024)"),
)

@Composable
fun ArtSpaceLayout(modifier: Modifier = Modifier) {
        var currentArtworkIndex by remember { mutableIntStateOf(0) }
    var currentArtwork = ArtworkDataList[currentArtworkIndex]

    val updateArtwork: (operator: String) -> Unit = { operator ->
        when (operator) {
            "next" -> {
                currentArtworkIndex = (currentArtworkIndex + 1) % ArtworkDataList.size
                currentArtwork = ArtworkDataList[currentArtworkIndex]
            }

            "prev" -> {
                currentArtworkIndex =
                    (currentArtworkIndex - 1 + ArtworkDataList.size) % ArtworkDataList.size
                currentArtwork = ArtworkDataList[currentArtworkIndex]
            }
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Column(
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.weight(2f)
            ) {
                ArtworkWall(imageId = currentArtwork.imageId)
            }
            Column(
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                ArtworkInfo(
                    artworkTitle = currentArtwork.artworkTitle,
                    artworkArtist = currentArtwork.artworkArtist,
                    artworkYear = currentArtwork.artworkYear,
                )
                Spacer(modifier.padding(12.dp))
                ArtworkButtons(updateArtwork)
            }
        }
    }
}

@Composable
fun ArtworkWall(
    @DrawableRes imageId: Int,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .size(370.dp, 450.dp)
            .shadow(elevation = 5.dp)
    ) {
        Image(
            painter = painterResource(imageId),
            contentDescription = null,
            modifier = Modifier
                .size(350.dp)
                .padding(vertical = 20.dp)
        )
    }
}

@Composable
fun ArtworkInfo(
    artworkTitle: String,
    artworkArtist: String,
    artworkYear: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .background(color = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = artworkTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Light,
            )
            Row {
                Text(
                    text = artworkArtist,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = artworkYear,
                    fontWeight = FontWeight.Light
                )

            }
        }
    }
}

@Composable
fun ArtworkButtons(updateArtwork: (operator: String) -> Unit, modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
    ) {
        Button(
            onClick = { updateArtwork("prev") },
            modifier = Modifier.width(120.dp)
        ) {
            Text("Previous")
        }
        Button(
            onClick = { updateArtwork("next") },
            modifier = Modifier.width(120.dp)
        ) {
            Text("Next")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        ArtSpaceLayout()
    }
}