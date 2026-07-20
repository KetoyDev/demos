package dev.ketoy.hoichoi.ketoyscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cast
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import dev.ketoy.annotations.KetoyComposable
import dev.ketoy.annotations.KetoyEntryPoint
import dev.ketoy.runtime.compose.ketoyViewModel

data class HomeUiState(
    // The featured carousel: each page is a [image, title, meta, id] tuple.
    val featured: List<List<String>> = emptyList(),
    val railTitles: List<String> = emptyList(),
    // Parallel, index-aligned per-rail lists.
    val railImages: List<List<String>> = emptyList(),
    val railItemTitles: List<List<String>> = emptyList(),
    val railItemIds: List<List<String>> = emptyList(),
    val loading: Boolean = true,
)

@KetoyEntryPoint
@KetoyComposable
@Composable
fun HomeScreen() {
    // Shared, app-scoped catalog VM (ADR-0011) — the same instance backs Home,
    // Upcoming and Search under the KetoyRuntimeHost.
    val vm = ketoyViewModel<CatalogViewModel>()
    val state by vm.home.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(Color(BG))) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        ) {
            HomeTopBar()
            if (state.loading) {
                // Skeleton placeholder while the featured + rail data loads. The
                // swap is driven purely by `state.loading` flipping false when the
                // fetch completes — no fixed timer.
                HomeShimmer()
            } else {
                // Featured hero — a real horizontal pager: swipe between the top shows.
                // A local `val` gives the pageCount + pageContent clean plain-local
                // captures (rather than the by-delegate state).
                val featured = state.featured
                HorizontalPager(
                    state = rememberPagerState(pageCount = { featured.size }),
                    modifier = Modifier.fillMaxWidth().height(430.dp),
                    pageSpacing = 6.dp,
                ) { page ->
                    HeroCard(featured[page])
                }
                state.railTitles.forEachIndexed { r, title ->
                    SectionTitle(title)
                    RailRow(
                        images = state.railImages[r],
                        titles = state.railItemTitles[r],
                        ids = state.railItemIds[r],
                    )
                }
            }
            Spacer(modifier = Modifier.height(100.dp))
        }
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            BottomNav("home")
        }
    }
}

@KetoyComposable
@Composable
fun HomeTopBar() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = "Home", color = Color(WHITE), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(20.dp))
        Text(text = "Movies", color = Color(GRAY), fontSize = 18.sp)
        Spacer(modifier = Modifier.width(20.dp))
        Text(text = "Shows", color = Color(GRAY), fontSize = 18.sp)
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier =
                Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(brush = Brush.horizontalGradient(listOf(Color(RED), Color(MAGENTA))))
                    .clickable { navigateTo("subscribe") }
                    .padding(horizontal = 16.dp, vertical = 7.dp),
        ) {
            Text(text = "Subscribe", color = Color(WHITE), fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Icon(
            imageVector = Icons.Filled.Cast,
            contentDescription = "Cast",
            tint = Color(WHITE),
            modifier = Modifier.size(24.dp),
        )
    }
}

/**
 * One featured hero page: a moderately-sized poster with a vertical gradient scrim
 * fading into the page background, and the title / meta / Play controls **below**
 * the image (matching the Hoichoi home carousel). [item] is `[image, title, meta, id]`.
 */
@KetoyComposable
@Composable
fun HeroCard(item: List<String>) {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(CARD))
                    .clickable { openDetails(item[3]) },
            contentAlignment = Alignment.BottomCenter,
        ) {
            AsyncImage(
                model = item[0],
                contentDescription = item[1],
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            // Bottom scrim: transparent → BG, blends the poster into the text below.
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .background(brush = Brush.verticalGradient(listOf(Color(0x000E0E12), Color(0xFF0E0E12)))),
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = item[1], color = Color(WHITE), fontSize = 22.sp, fontWeight = FontWeight.Bold, maxLines = 1)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = item[2], color = Color(GRAY), fontSize = 13.sp, maxLines = 1)
        Spacer(modifier = Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(brush = Brush.horizontalGradient(listOf(Color(RED), Color(MAGENTA))))
                        .clickable { openDetails(item[3]) }
                        .padding(horizontal = 26.dp, vertical = 10.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Play",
                        tint = Color(WHITE),
                        modifier = Modifier.size(20.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Play", color = Color(WHITE), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Watchlist",
                tint = Color(WHITE),
                modifier = Modifier.size(30.dp).clickable { toast("Added to watchlist") },
            )
        }
    }
}
