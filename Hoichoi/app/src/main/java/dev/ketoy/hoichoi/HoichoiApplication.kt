package dev.ketoy.hoichoi

import android.app.Application
import dev.ketoy.adapters.material3.registerGeneratedAdapters
import dev.ketoy.adapters.material3.registerGeneratedConstructors
import dev.ketoy.hoichoi.di.appModule
import dev.ketoy.hoichoi.di.resolversModule
import dev.ketoy.koin.ketoyModule
import dev.ketoy.runtime.KetoyRuntime
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

/** Boots Koin with the app graph + Ketoy runtime module. */
class HoichoiApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val koinApp =
            startKoin {
                androidContext(this@HoichoiApplication)
                modules(appModule, resolversModule, ketoyModule())
            }

        // Register the KSP-generated Material3 composable + constructor adapters on the
        // runtime's registries so the interpreter can resolve COMPOSABLE_CALL /
        // CONSTRUCT_JVM ids (Text=0x01, Column=0x02, …). Without this the VM throws
        // "no composable registered for id=…". Mirrors the Hilt sample's Application.
        val runtime = koinApp.koin.get<KetoyRuntime>()
        registerGeneratedAdapters(runtime.adapterRegistry)
        registerGeneratedConstructors(runtime.constructorRegistry)
    }
}
