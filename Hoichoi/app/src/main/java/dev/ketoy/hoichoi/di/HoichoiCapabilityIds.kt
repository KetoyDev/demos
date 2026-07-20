package dev.ketoy.hoichoi.di

/**
 * Stable capability IDs (app-specific `0x4000+` range) shared by the host
 * registration ([HoichoiCapabilityProvider]), the `ketoy-capabilities.json`
 * manifest, and the KBC `@KetoyCapabilityStub` declarations. All three must
 * agree on `id` + `kind`.
 */
object HoichoiCapabilityIds {
    // ── Navigation + mocked backend actions (SYNC) ──────────────────────
    const val NAVIGATE_TO: Short = 0x4000
    const val GO_BACK: Short = 0x4001
    const val TOAST: Short = 0x4002
    const val SEND_OTP: Short = 0x4003
    const val LOGIN: Short = 0x4004
    const val IS_LOGGED_IN: Short = 0x4005
    const val SUBSCRIBE: Short = 0x4006
    const val IS_SUBSCRIBED: Short = 0x4007

    // ── Home data (suspend) ─────────────────────────────────────────────
    const val HOME_FEATURED: Short = 0x4010
    const val HOME_FEATURED_LIST: Short = 0x4015
    const val HOME_RAIL_TITLES: Short = 0x4011
    const val HOME_RAIL_IMAGES: Short = 0x4012
    const val HOME_RAIL_ITEM_TITLES: Short = 0x4013
    const val HOME_RAIL_ITEM_IDS: Short = 0x4014

    // ── Detail data (suspend) ───────────────────────────────────────────
    const val DETAIL_INFO: Short = 0x4020
    const val DETAIL_SEASONS: Short = 0x4021
    const val DETAIL_EPISODES: Short = 0x4022
    const val DETAIL_CAST: Short = 0x4023
    const val DETAIL_RECOMMENDED: Short = 0x4024

    // Selection bridge: store the tapped show id + read it back on the Details screen.
    const val OPEN_DETAILS: Short = 0x4025
    const val SELECTED_SHOW_ID: Short = 0x4026

    // ── Search data (suspend) ───────────────────────────────────────────
    const val SEARCH_POPULAR: Short = 0x4030
    const val SEARCH_QUERY: Short = 0x4031

    // ── Upcoming data (suspend) ─────────────────────────────────────────
    const val UPCOMING_LIST: Short = 0x4040
}
