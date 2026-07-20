package dev.ketoy.hoichoi.ketoyscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

data class SearchUiState(
    val popular: List<List<String>> = emptyList(),
    val results: List<List<String>> = emptyList(),
    val loading: Boolean = true,
)

@KetoyEntryPoint
@KetoyComposable
@Composable
fun SearchScreen() {
    // Shared, app-scoped catalog VM (ADR-0011) — `search(query)` updates the shared
    // search slice; the popular list is preloaded once for the whole app session.
    val vm = ketoyViewModel<CatalogViewModel>()
    val state by vm.search.collectAsState()
    var query by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(Color(BG))) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            TextField(
                value = query,
                onValueChange = {
                    query = it
                    vm.search(it)
                },
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(28.dp)),
                colors =
                    TextFieldDefaults.colors(
                        focusedContainerColor = Color(WHITE),
                        unfocusedContainerColor = Color(WHITE),
                    ),
            )
            Spacer(modifier = Modifier.height(18.dp))
            if (query.isEmpty()) {
                Text(text = "Popular Searches", color = Color(WHITE), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                if (state.loading) {
                    SearchShimmer()
                } else {
                    ResultGrid(state.popular)
                }
            } else {
                ResultGrid(state.results)
            }
            Spacer(modifier = Modifier.height(100.dp))
        }
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            BottomNav("search")
        }
    }
}

@KetoyComposable
@Composable
fun ResultGrid(items: List<List<String>>) {
    FlowRow(modifier = Modifier.fillMaxWidth(), maxItemsInEachRow = 2) {
        items.forEach { item ->
            Box(modifier = Modifier.clickable { openDetails(item[2]) }) {
                SearchCard(image = item[0], title = item[1])
            }
        }
    }
}

@KetoyComposable
@Composable
fun SearchCard(
    image: String,
    title: String,
) {
    Column(modifier = Modifier.width(168.dp).padding(6.dp)) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(CARD)),
        ) {
            AsyncImage(
                model = image,
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = title, color = Color(GRAY), fontSize = 13.sp)
    }
}
