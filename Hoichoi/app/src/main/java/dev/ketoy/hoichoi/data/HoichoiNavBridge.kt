package dev.ketoy.hoichoi.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController

/**
 * Host-side navigation + toast bridge. A [NavHostController] is an inherently
 * native object, so KBC screens dispatch route changes through this singleton
 * (wired by `MainActivity` once the NavHost is composed) via the `navigateTo` /
 * `goBack` capabilities. Toasts back the mocked backend actions (Send OTP, Pay,
 * Play) that TVMaze can't fulfil.
 */
class HoichoiNavBridge(private val appContext: Context) {
    @Volatile
    private var controller: NavHostController? = null

    fun attach(navController: NavHostController) {
        controller = navController
    }

    fun navigate(route: String) {
        val nav = controller ?: return
        // Never let a bad route (e.g. an empty details id) crash the app.
        runCatching { nav.navigate(route) }
            .onFailure { android.util.Log.w("HoichoiNav", "navigate('$route') failed", it) }
    }

    fun back() {
        val nav = controller ?: return
        if (!nav.popBackStack()) nav.navigate(Routes.HOME)
    }

    fun toast(message: String) {
        if (message.isNotBlank()) {
            Toast.makeText(appContext, message, Toast.LENGTH_SHORT).show()
        }
    }
}

/** Canonical route strings shared between the host NavHost and the KBC `navigateTo` calls. */
object Routes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val DOWNLOADS = "downloads"
    const val UPCOMING = "upcoming"
    const val ACCOUNT = "account"
    const val SUBSCRIBE = "subscribe"
    const val DETAILS = "details"
}
