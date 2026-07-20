package dev.ketoy.hoichoi.ketoyscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImage
import dev.ketoy.annotations.KetoyComposable
import dev.ketoy.annotations.KetoyEntryPoint
import dev.ketoy.annotations.KetoyViewModel
import dev.ketoy.runtime.compose.ketoyViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailsUiState(
    val id: String = "",
    val banner: String = "",
    val title: String = "",
    val meta: String = "",
    val description: String = "",
    val seasons: List<String> = emptyList(),
    val episodes: List<List<String>> = emptyList(),
    val cast: List<List<String>> = emptyList(),
    val recommended: List<List<String>> = emptyList(),
    val loading: Boolean = true,
)

@KetoyViewModel
class DetailsViewModel : ViewModel() {
    private val _state = MutableStateFlow(DetailsUiState())
    val state: StateFlow<DetailsUiState> = _state.asStateFlow()

    init {
        // The tapped show id was stored host-side by openDetails(); a fresh VM is
        // created per navigation, so this always loads the most-recently-tapped show.
        load(selectedShowId())
    }

    fun load(id: String) =
        viewModelScope.launch {
            val info = detailInfo(id)
            _state.value =
                DetailsUiState(
                    id = id,
                    banner = info[0],
                    title = info[1],
                    meta = info[2],
                    description = info[3],
                    seasons = detailSeasons(id),
                    episodes = detailEpisodes(id, 0),
                    cast = detailCast(id),
                    recommended = detailRecommended(id),
                    loading = false,
                )
        }

    fun selectSeason(
        id: String,
        index: Int,
    ) = viewModelScope.launch {
        _state.value = _state.value.copy(episodes = detailEpisodes(id, index))
    }
}

@KetoyEntryPoint
@KetoyComposable
@Composable
fun DetailsScreen() {
    val vm = ketoyViewModel<DetailsViewModel>()
    val state by vm.state.collectAsState()
    var selectedSeason by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize().background(Color(BG)).verticalScroll(rememberScrollState()),
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .clip(RoundedCornerShape(bottomStart = 18.dp, bottomEnd = 18.dp))
                    .background(Color(CARD)),
        ) {
            AsyncImage(
                model = state.banner,
                contentDescription = state.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color(WHITE),
                modifier = Modifier.padding(14.dp).size(26.dp).clickable { goBack() },
            )
        }
        if (state.loading) {
            // Banner (with the back button) stays above; the content below swaps
            // to real data the instant `loading` flips false — no fixed timer.
            DetailsShimmer()
        } else {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = state.title, color = Color(WHITE), fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = state.meta, color = Color(GRAY), fontSize = 14.sp)
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = state.description, color = Color(GRAY), fontSize = 14.sp)
            Spacer(modifier = Modifier.height(18.dp))
            GradientButton(label = "Subscribe Now To Watch") { navigateTo("subscribe") }
            Spacer(modifier = Modifier.height(20.dp))
            // Action row — icons are unrolled with static `Icons.Outlined.*` refs
            // (a `when`-over-ImageVector doesn't fold to the resolver's canonical FQ).
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { toast("Added to Watchlist") }) {
                    Icon(Icons.Outlined.Add, "Watchlist", tint = Color(WHITE), modifier = Modifier.size(26.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Watchlist", color = Color(WHITE), fontSize = 13.sp)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { toast("Liked") }) {
                    Icon(Icons.Outlined.FavoriteBorder, "Like", tint = Color(WHITE), modifier = Modifier.size(26.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Like", color = Color(WHITE), fontSize = 13.sp)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { toast("Share") }) {
                    Icon(Icons.Outlined.Share, "Share", tint = Color(WHITE), modifier = Modifier.size(26.dp))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Share", color = Color(WHITE), fontSize = 13.sp)
                }
            }
        }
        if (state.seasons.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            ) {
                state.seasons.forEachIndexed { i, label ->
                    val active = i == selectedSeason
                    Text(
                        text = label,
                        color = if (active) Color(WHITE) else Color(GRAY),
                        fontSize = 16.sp,
                        fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                        modifier =
                            Modifier
                                .padding(end = 20.dp, top = 8.dp, bottom = 8.dp)
                                .clickable {
                                    selectedSeason = i
                                    vm.selectSeason(state.id, i)
                                },
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
            state.episodes.forEach { ep ->
                EpisodeCard(ep[0], ep[1], ep[2], ep[3], ep[4])
            }
        }
        SectionTitle("Cast & Crew")
        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
            state.cast.forEach { member ->
                CastAvatar(member[0], member[1], member[2])
            }
        }
        SectionTitle("Recommended Contents")
        Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
            state.recommended.forEach { rec ->
                Box(modifier = Modifier.clickable { openDetails(rec[2]) }) {
                    PosterCard(image = rec[0], title = rec[1])
                }
            }
        }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@KetoyComposable
@Composable
fun EpisodeCard(
    badge: String,
    thumb: String,
    title: String,
    duration: String,
    description: String,
) {
    Column(modifier = Modifier.width(280.dp).padding(end = 14.dp, top = 10.dp)) {
        Box(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(CARD)),
        ) {
            AsyncImage(
                model = thumb,
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            Text(
                text = badge,
                color = Color(WHITE),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(8.dp),
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = Color(WHITE), fontSize = 16.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(text = duration, color = Color(GRAY), fontSize = 12.sp)
            }
            Icon(Icons.Outlined.FileDownload, "Download", tint = Color(WHITE), modifier = Modifier.size(22.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = description, color = Color(GRAY), fontSize = 12.sp, maxLines = 3)
    }
}

@KetoyComposable
@Composable
fun CastAvatar(
    image: String,
    name: String,
    role: String,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(96.dp).padding(end = 8.dp),
    ) {
        Box(modifier = Modifier.size(76.dp).clip(CircleShape).background(Color(0xFF3A3A42))) {
            AsyncImage(
                model = image,
                contentDescription = name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = name, color = Color(WHITE), fontSize = 12.sp, maxLines = 1)
        Text(text = role, color = Color(GRAY), fontSize = 11.sp)
    }
}
