package dev.ketoy.hoichoi.ketoyscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import dev.ketoy.annotations.KetoyComposable
import dev.ketoy.annotations.KetoyEntryPoint
import dev.ketoy.runtime.compose.ketoyViewModel

data class UpcomingUiState(
    val items: List<List<String>> = emptyList(),
    val loading: Boolean = true,
)

@KetoyEntryPoint
@KetoyComposable
@Composable
fun UpcomingScreen() {
    // Shared, app-scoped catalog VM (ADR-0011).
    val vm = ketoyViewModel<CatalogViewModel>()
    val state by vm.upcoming.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(Color(BG))) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "Upcoming",
                color = Color(WHITE),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(20.dp),
            )
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            ) {
                if (state.loading) {
                    UpcomingShimmer()
                } else {
                    state.items.forEach { item ->
                        UpcomingCard(item[0], item[1], item[2], item[3])
                    }
                }
                Spacer(modifier = Modifier.height(100.dp))
            }
        }
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            BottomNav("upcoming")
        }
    }
}

@KetoyComposable
@Composable
fun UpcomingCard(
    image: String,
    title: String,
    genre: String,
    description: String,
) {
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(CARD)),
        ) {
            AsyncImage(
                model = image,
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = title, color = Color(WHITE), fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = genre, color = Color(WHITE), fontSize = 14.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = description, color = Color(GRAY), fontSize = 14.sp)
    }
}
