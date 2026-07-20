package dev.ketoy.hoichoi.di

import dev.ketoy.hoichoi.data.HoichoiNavBridge
import dev.ketoy.hoichoi.data.HoichoiRepository
import dev.ketoy.hoichoi.data.MockSessionStore
import dev.ketoy.hoichoi.data.SelectionStore
import dev.ketoy.hoichoi.data.tvmaze.TvMazeClient
import dev.ketoy.koin.KetoyCapabilityProvider
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Host DI graph. [dev.ketoy.koin.ketoyModule] consumes the
 * [KetoyCapabilityProvider] `single` registered here to build the shared
 * runtime + capability registry the KBC bundle executes against.
 */
val appModule =
    module {
        single { TvMazeClient() }
        single { HoichoiRepository(get()) }
        single { HoichoiNavBridge(androidContext()) }
        single { MockSessionStore() }
        single { SelectionStore() }
        single<KetoyCapabilityProvider> { HoichoiCapabilityProvider(get(), get(), get(), get()) }
    }
