@file:Suppress("UnusedParameter") // Stub bodies discard params; the compiler reads them from the signature.

package dev.ketoy.hoichoi.ketoyscreens

import dev.ketoy.annotations.KetoyCapabilityStub

private const val STUB = "KetoyVM capability stub — replaced by INVOKE_CAPABILITY at compile time"

// ── Navigation + mocked backend actions (host-provided) ─────────────────

@KetoyCapabilityStub(id = 0x4000, name = "NAVIGATE_TO")
public fun navigateTo(route: String): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4001, name = "GO_BACK")
public fun goBack(): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4002, name = "TOAST")
public fun toast(message: String): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4003, name = "SEND_OTP")
public fun sendOtp(phone: String): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4004, name = "LOGIN")
public fun login(): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4005, name = "IS_LOGGED_IN")
public fun isLoggedIn(): Boolean = error(STUB)

@KetoyCapabilityStub(id = 0x4006, name = "SUBSCRIBE")
public fun subscribe(plan: String): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4007, name = "IS_SUBSCRIBED")
public fun isSubscribed(): Boolean = error(STUB)

// ── Home data (TVMaze-backed, suspend) ──────────────────────────────────

@KetoyCapabilityStub(id = 0x4010, name = "HOME_FEATURED")
public suspend fun homeFeatured(): List<String> = error(STUB)

// The featured carousel: each entry is [image, title, meta, id] for one hero page.
@KetoyCapabilityStub(id = 0x4015, name = "HOME_FEATURED_LIST")
public suspend fun homeFeaturedList(): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4011, name = "HOME_RAIL_TITLES")
public suspend fun homeRailTitles(): List<String> = error(STUB)

@KetoyCapabilityStub(id = 0x4012, name = "HOME_RAIL_IMAGES")
public suspend fun homeRailImages(): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4013, name = "HOME_RAIL_ITEM_TITLES")
public suspend fun homeRailItemTitles(): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4014, name = "HOME_RAIL_ITEM_IDS")
public suspend fun homeRailItemIds(): List<List<String>> = error(STUB)

// ── Detail data (suspend) ───────────────────────────────────────────────

@KetoyCapabilityStub(id = 0x4020, name = "DETAIL_INFO")
public suspend fun detailInfo(id: String): List<String> = error(STUB)

@KetoyCapabilityStub(id = 0x4021, name = "DETAIL_SEASONS")
public suspend fun detailSeasons(id: String): List<String> = error(STUB)

@KetoyCapabilityStub(id = 0x4022, name = "DETAIL_EPISODES")
public suspend fun detailEpisodes(
    id: String,
    seasonIndex: Int,
): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4023, name = "DETAIL_CAST")
public suspend fun detailCast(id: String): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4024, name = "DETAIL_RECOMMENDED")
public suspend fun detailRecommended(id: String): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4025, name = "OPEN_DETAILS")
public fun openDetails(id: String): Unit = error(STUB)

@KetoyCapabilityStub(id = 0x4026, name = "SELECTED_SHOW_ID")
public fun selectedShowId(): String = error(STUB)

// ── Search data (suspend) ───────────────────────────────────────────────

@KetoyCapabilityStub(id = 0x4030, name = "SEARCH_POPULAR")
public suspend fun searchPopular(): List<List<String>> = error(STUB)

@KetoyCapabilityStub(id = 0x4031, name = "SEARCH_QUERY")
public suspend fun searchQuery(query: String): List<List<String>> = error(STUB)

// ── Upcoming data (suspend) ─────────────────────────────────────────────

@KetoyCapabilityStub(id = 0x4040, name = "UPCOMING_LIST")
public suspend fun upcomingList(): List<List<String>> = error(STUB)
