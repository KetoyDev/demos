package dev.ketoy.hoichoi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dev.ketoy.hoichoi.data.HoichoiNavBridge
import dev.ketoy.hoichoi.data.Routes
import dev.ketoy.hoichoi.ui.theme.HoichoiTheme
import dev.ketoy.koin.KetoyKoinProvider
import dev.ketoy.runtime.bundle.KetoyBundleSource
import dev.ketoy.runtime.compose.KetoyRuntimeHost
import dev.ketoy.runtime.compose.KetoyScreen
import org.koin.compose.koinInject

private const val BUNDLE_ASSET = "ketoy/main.ktx"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HoichoiTheme {
                KetoyKoinProvider {
                    HoichoiNavGraph()
                }
            }
        }
    }
}

@Composable
private fun HoichoiNavGraph() {
    val navController = rememberNavController()
    val navBridge = koinInject<HoichoiNavBridge>()
    navBridge.attach(navController)

    // Inset the whole nav area for the status + gesture bars. Applied here (host
    // level) rather than on the KetoyScreen modifier so the KBC content — which
    // can't read WindowInsets — always clears the system bars and the bottom nav
    // stays out of the gesture-bar tap-steal zone.
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF0E0E12)).systemBarsPadding()) {
        HoichoiNavHostContent(navController)
    }
}

@Composable
private fun HoichoiNavHostContent(navController: androidx.navigation.NavHostController) {
    // ADR-0011: load the KBC bundle ONCE into an app-scoped shared runtime. Every
    // tab that resolves `ketoyViewModel<CatalogViewModel>()` shares one instance +
    // one lifecycle. Details opts out (`shared = false`) to keep a per-screen VM
    // keyed by the tapped show id.
    KetoyRuntimeHost(
        bundleSource = KetoyBundleSource.Asset(BUNDLE_ASSET),
        loadingContent = { LoadingScreen() },
    ) {
        NavHost(navController = navController, startDestination = Routes.HOME) {
            kbcRoute(Routes.HOME, "HomeScreen")
            kbcRoute(Routes.SEARCH, "SearchScreen")
            kbcRoute(Routes.DOWNLOADS, "DownloadsScreen")
            kbcRoute(Routes.UPCOMING, "UpcomingScreen")
            kbcRoute(Routes.ACCOUNT, "AccountScreen")
            kbcRoute(Routes.SUBSCRIBE, "SubscribeScreen")
            kbcRoute(Routes.DETAILS, "DetailsScreen", shared = false)
        }
    }
}

/**
 * Registers a route that renders a KBC entry point. Tab screens use the shared
 * app-scoped runtime ([shared] = true); Details opts out for a per-navigation VM.
 */
private fun androidx.navigation.NavGraphBuilder.kbcRoute(
    route: String,
    entryPoint: String,
    shared: Boolean = true,
) {
    composable(route) {
        KetoyScreen(
            entryPoint = entryPoint,
            bundleSource = KetoyBundleSource.Asset(BUNDLE_ASSET),
            modifier = Modifier.fillMaxSize(),
            useSharedRuntime = shared,
            nativeFallback = { LoadingScreen() },
        )
    }
}

@Composable
private fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF0E0E12)),
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = Color(0xFFE50914))
    }
}
