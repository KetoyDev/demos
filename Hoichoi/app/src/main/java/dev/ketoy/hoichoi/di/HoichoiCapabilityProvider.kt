package dev.ketoy.hoichoi.di

import dev.ketoy.hoichoi.data.HoichoiNavBridge
import dev.ketoy.hoichoi.data.HoichoiRepository
import dev.ketoy.hoichoi.data.MockSessionStore
import dev.ketoy.hoichoi.data.Routes
import dev.ketoy.hoichoi.data.SelectionStore
import dev.ketoy.koin.KetoyCapabilityProvider
import dev.ketoy.runtime.capability.CapabilityRegistry

/**
 * Registers every capability the KBC bundle can invoke: TVMaze-backed data
 * (suspend), host navigation, and the mocked login/subscribe flows (sync). Each
 * `id` matches [HoichoiCapabilityIds], `ketoy-capabilities.json`, and a KBC
 * `@KetoyCapabilityStub`.
 */
class HoichoiCapabilityProvider(
    private val repo: HoichoiRepository,
    private val nav: HoichoiNavBridge,
    private val session: MockSessionStore,
    private val selection: SelectionStore,
) : KetoyCapabilityProvider {
    override fun buildRegistry(): CapabilityRegistry =
        CapabilityRegistry().apply {
            registerNavAndMock()
            registerData()
        }

    private fun CapabilityRegistry.registerNavAndMock() {
        register(HoichoiCapabilityIds.NAVIGATE_TO) { args -> nav.navigate(args.str(0)) }
        register(HoichoiCapabilityIds.GO_BACK) { nav.back() }
        register(HoichoiCapabilityIds.TOAST) { args -> nav.toast(args.str(0)) }
        register(HoichoiCapabilityIds.SEND_OTP) { args ->
            nav.toast("OTP sent to +91 ${args.str(0)} (demo — any code works)")
        }
        register(HoichoiCapabilityIds.LOGIN) {
            session.login()
            nav.toast("Logged in (demo)")
        }
        register(HoichoiCapabilityIds.IS_LOGGED_IN) { session.isLoggedIn }
        register(HoichoiCapabilityIds.SUBSCRIBE) { args ->
            session.subscribe()
            nav.toast("Subscribed to ${args.str(0)} plan (demo)")
        }
        register(HoichoiCapabilityIds.IS_SUBSCRIBED) { session.isSubscribed }
        register(HoichoiCapabilityIds.OPEN_DETAILS) { args ->
            val id = args.str(0)
            android.util.Log.d("Hoichoi", "openDetails(id='$id')")
            selection.showId = id
            nav.navigate(Routes.DETAILS)
        }
        register(HoichoiCapabilityIds.SELECTED_SHOW_ID) { selection.showId }
    }

    private fun CapabilityRegistry.registerData() {
        registerSuspend(HoichoiCapabilityIds.HOME_FEATURED) { repo.featured().also { log("homeFeatured", it) } }
        registerSuspend(HoichoiCapabilityIds.HOME_FEATURED_LIST) {
            repo.featuredList().also { log("homeFeaturedList", "${it.size} featured") }
        }
        registerSuspend(HoichoiCapabilityIds.HOME_RAIL_TITLES) { repo.railTitles().also { log("railTitles", it) } }
        registerSuspend(HoichoiCapabilityIds.HOME_RAIL_IMAGES) { repo.railImages().also { log("railImages", "${it.size} rails") } }
        registerSuspend(HoichoiCapabilityIds.HOME_RAIL_ITEM_TITLES) {
            repo.railItemTitles().also { log("railItemTitles", it.map { r -> r.size }) }
        }
        registerSuspend(HoichoiCapabilityIds.HOME_RAIL_ITEM_IDS) {
            repo.railItemIds().also { log("railItemIds", it.map { r -> r.size }) }
        }

        registerSuspend(HoichoiCapabilityIds.DETAIL_INFO) { args -> repo.detailInfo(args.str(0)) }
        registerSuspend(HoichoiCapabilityIds.DETAIL_SEASONS) { args -> repo.seasonLabels(args.str(0)) }
        registerSuspend(HoichoiCapabilityIds.DETAIL_EPISODES) { args -> repo.episodes(args.str(0), args.int(1)) }
        registerSuspend(HoichoiCapabilityIds.DETAIL_CAST) { args -> repo.cast(args.str(0)) }
        registerSuspend(HoichoiCapabilityIds.DETAIL_RECOMMENDED) { args -> repo.recommended(args.str(0)) }

        registerSuspend(HoichoiCapabilityIds.SEARCH_POPULAR) { repo.popularSearches() }
        registerSuspend(HoichoiCapabilityIds.SEARCH_QUERY) { args -> repo.search(args.str(0)) }

        registerSuspend(HoichoiCapabilityIds.UPCOMING_LIST) { repo.upcoming() }
    }

    private fun List<Any?>.str(index: Int): String = getOrNull(index)?.toString().orEmpty()

    private fun List<Any?>.int(index: Int): Int = (getOrNull(index) as? Number)?.toInt() ?: 0

    private fun log(
        name: String,
        value: Any?,
    ) {
        android.util.Log.d("HoichoiCap", "$name -> $value")
    }
}
