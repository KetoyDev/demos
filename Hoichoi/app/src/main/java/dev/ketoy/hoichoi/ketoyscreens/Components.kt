package dev.ketoy.hoichoi.ketoyscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import dev.ketoy.annotations.KetoyComposable

// Hoichoi palette (inlined as literals — KBC folds Color(0x..) statically).
internal const val BG = 0xFF0E0E12
internal const val CARD = 0xFF1B1B22
internal const val WHITE = 0xFFFFFFFF
internal const val GRAY = 0xFFB0B0B8
internal const val DIM = 0xFF7A7A82
internal const val RED = 0xFFE50914
internal const val MAGENTA = 0xFFB0106F

/** Full-width red→magenta gradient button (Subscribe / Send OTP / Pay / Discover …). */
@KetoyComposable
@Composable
fun GradientButton(
    label: String,
    onClick: () -> Unit,
) {
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(brush = Brush.horizontalGradient(listOf(Color(RED), Color(MAGENTA))))
                .clickable { onClick() },
        contentAlignment = Alignment.Center,
    ) {
        Text(text = label, color = Color(WHITE), fontSize = 17.sp, fontWeight = FontWeight.Bold)
    }
}

internal const val SHIMMER = 0xFF23232B // static skeleton fill (no animation in KBC)

/**
 * A static skeleton block — a full-width rounded gray placeholder of [heightDp].
 * Non-animated (KBC has no animation support); it simply occupies the real
 * content's footprint while data loads, then the screen swaps to real content
 * the moment its StateFlow reports `loading = false`.
 */
@KetoyComposable
@Composable
fun SkeletonBlock(heightDp: Int) {
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(heightDp.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(SHIMMER)),
    )
}

/** A short skeleton text bar ([widthDp] × [heightDp]) for a title / caption line. */
@KetoyComposable
@Composable
fun SkeletonBar(
    widthDp: Int,
    heightDp: Int,
) {
    Box(
        modifier =
            Modifier
                .width(widthDp.dp)
                .height(heightDp.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(Color(SHIMMER)),
    )
}

/** One fixed-size skeleton poster tile for a horizontal rail. */
@KetoyComposable
@Composable
fun SkeletonPoster() {
    Box(
        modifier =
            Modifier
                .width(140.dp)
                .height(200.dp)
                .padding(end = 12.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(SHIMMER)),
    )
}

/** A horizontal rail of skeleton poster tiles (matches [RailRow]'s footprint). */
@KetoyComposable
@Composable
fun SkeletonRail() {
    Row(modifier = Modifier.fillMaxWidth().padding(start = 16.dp)) {
        SkeletonPoster()
        SkeletonPoster()
        SkeletonPoster()
    }
}

/** The Home loading skeleton — hero + featured meta + two poster rails. */
@KetoyComposable
@Composable
fun HomeShimmer() {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) {
        Box(modifier = Modifier.padding(horizontal = 16.dp)) { SkeletonBlock(400) }
        Spacer(modifier = Modifier.height(16.dp))
        Box(modifier = Modifier.padding(start = 16.dp)) { SkeletonBar(220, 26) }
        Spacer(modifier = Modifier.height(8.dp))
        Box(modifier = Modifier.padding(start = 16.dp)) { SkeletonBar(140, 16) }
        Spacer(modifier = Modifier.height(24.dp))
        Box(modifier = Modifier.padding(start = 16.dp)) { SkeletonBar(160, 20) }
        Spacer(modifier = Modifier.height(12.dp))
        SkeletonRail()
        Spacer(modifier = Modifier.height(24.dp))
        Box(modifier = Modifier.padding(start = 16.dp)) { SkeletonBar(160, 20) }
        Spacer(modifier = Modifier.height(12.dp))
        SkeletonRail()
    }
}

/** The Search loading skeleton — a 2-column grid of card placeholders. */
@KetoyComposable
@Composable
fun SearchShimmer() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.padding(bottom = 12.dp)) { SkeletonBlock(110) }
        Box(modifier = Modifier.padding(bottom = 12.dp)) { SkeletonBlock(110) }
        Box(modifier = Modifier.padding(bottom = 12.dp)) { SkeletonBlock(110) }
    }
}

/** The Upcoming loading skeleton — stacked large banner placeholders. */
@KetoyComposable
@Composable
fun UpcomingShimmer() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(modifier = Modifier.padding(bottom = 24.dp)) { SkeletonBlock(200) }
        Box(modifier = Modifier.padding(bottom = 24.dp)) { SkeletonBlock(200) }
    }
}

/**
 * The Details loading skeleton for the content *below* the hero banner (the real
 * banner Box — with the back button — stays visible and shows its own gray fill
 * while the poster loads).
 */
@KetoyComposable
@Composable
fun DetailsShimmer() {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
        Box(modifier = Modifier.padding(start = 16.dp)) { SkeletonBar(240, 28) }
        Spacer(modifier = Modifier.height(10.dp))
        Box(modifier = Modifier.padding(start = 16.dp)) { SkeletonBar(150, 16) }
        Spacer(modifier = Modifier.height(24.dp))
        Box(modifier = Modifier.padding(horizontal = 16.dp)) { SkeletonBlock(56) }
        Spacer(modifier = Modifier.height(24.dp))
        SkeletonRail()
    }
}

/** A vertical poster card (image + caption) used in the home + recommended rails. */
@KetoyComposable
@Composable
fun PosterCard(
    image: String,
    title: String,
) {
    Column(
        modifier =
            Modifier
                .width(140.dp)
                .padding(end = 12.dp),
    ) {
        RemotePoster(image, 200)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = title,
            color = Color(GRAY),
            fontSize = 13.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

internal const val NAV_INACTIVE = 0xFFBFBFC7

/**
 * The 5-tab bottom navigation. [selected] is the current route. Items are
 * unrolled with direct `Icons.Filled.*` references — a `when`-over-`ImageVector`
 * doesn't fold to the canonical icon FQ the runtime resolver needs, so each icon
 * is passed statically.
 */
internal const val NAV_BAR = 0xEE1C1C24 // ~93% alpha — floats over screen content

/**
 * Floating, rounded bottom navigation with horizontal margins + outlined icons.
 * Items are unrolled with static `Icons.Outlined.*` references — a
 * `when`-over-`ImageVector` doesn't fold to the canonical icon FQ the runtime
 * resolver needs, so each icon is passed statically.
 */
@KetoyComposable
@Composable
fun BottomNav(selected: String) {
    Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)) {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(26.dp))
                    .background(Color(NAV_BAR))
                    .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            Column(
                modifier = Modifier.clickable { navigateTo("home") },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(Icons.Outlined.Home, "Home", tint = if (selected == "home") Color(RED) else Color(NAV_INACTIVE), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Home", color = if (selected == "home") Color(RED) else Color(NAV_INACTIVE), fontSize = 11.sp)
            }
            Column(
                modifier = Modifier.clickable { navigateTo("search") },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(Icons.Outlined.Search, "Search", tint = if (selected == "search") Color(RED) else Color(NAV_INACTIVE), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Search", color = if (selected == "search") Color(RED) else Color(NAV_INACTIVE), fontSize = 11.sp)
            }
            Column(
                modifier = Modifier.clickable { navigateTo("downloads") },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(Icons.Outlined.FileDownload, "Downloads", tint = if (selected == "downloads") Color(RED) else Color(NAV_INACTIVE), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Downloads", color = if (selected == "downloads") Color(RED) else Color(NAV_INACTIVE), fontSize = 11.sp)
            }
            Column(
                modifier = Modifier.clickable { navigateTo("upcoming") },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(Icons.Outlined.Notifications, "Upcoming", tint = if (selected == "upcoming") Color(RED) else Color(NAV_INACTIVE), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Upcoming", color = if (selected == "upcoming") Color(RED) else Color(NAV_INACTIVE), fontSize = 11.sp)
            }
            Column(
                modifier = Modifier.clickable { navigateTo("account") },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Icon(Icons.Outlined.Person, "Account", tint = if (selected == "account") Color(RED) else Color(NAV_INACTIVE), modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Account", color = if (selected == "account") Color(RED) else Color(NAV_INACTIVE), fontSize = 11.sp)
            }
        }
    }
}

/** A rounded remote image (TVMaze poster). */
@KetoyComposable
@Composable
fun RemotePoster(
    image: String,
    heightDp: Int,
) {
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .height(heightDp.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color(CARD)),
    ) {
        AsyncImage(
            model = image,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(heightDp.dp),
            contentScale = ContentScale.Crop,
        )
    }
}

/**
 * A horizontally-scrolling rail of poster cards for one section. Takes the rail's
 * index-aligned image / title / id lists as parameters so the inner loop is a single
 * `forEachIndexed` over component params (`c` is a local index; no captured outer
 * loop variable), which iterates + navigates reliably.
 */
@KetoyComposable
@Composable
fun RailRow(
    images: List<String>,
    titles: List<String>,
    ids: List<String>,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 4.dp),
    ) {
        images.forEachIndexed { c, img ->
            Box(modifier = Modifier.clickable { openDetails(ids[c]) }) {
                PosterCard(image = img, title = titles[c])
            }
        }
    }
}

/** Section header ("Detective's Club", "Cast & Crew", …). */
@KetoyComposable
@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        color = Color(WHITE),
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Start,
        modifier = Modifier.padding(start = 16.dp, top = 18.dp, bottom = 10.dp),
    )
}
