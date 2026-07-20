package dev.ketoy.hoichoi.di

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cast
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.HighQuality
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Redeem
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material.icons.filled.SettingsRemote
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Share
import dev.ketoy.adapters.material3.materialIconsResolver
import dev.ketoy.koin.KetoyConfigCustomizer
import org.koin.dsl.module

/**
 * Wires the host-side resolvers KBC `Icon(...)` calls dispatch through. The KBC
 * source references `Icons.Filled.X` / `Icons.AutoMirrored.Filled.ArrowBack`
 * (encoded to a canonical FQ string); the resolver maps that FQ back to the real
 * `ImageVector`. R8-safe: the direct icon references below keep the icon classes.
 */
val resolversModule =
    module {
        single<KetoyConfigCustomizer> {
            KetoyConfigCustomizer { default ->
                default.copy(imageVectorResolver = hoichoiIcons())
            }
        }
    }

private fun hoichoiIcons() =
    materialIconsResolver {
        // Bottom navigation (outlined)
        registerOutlined("Home", Icons.Outlined.Home)
        registerOutlined("Search", Icons.Outlined.Search)
        registerOutlined("FileDownload", Icons.Outlined.FileDownload)
        registerOutlined("Notifications", Icons.Outlined.Notifications)
        registerOutlined("Person", Icons.Outlined.Person)
        // Details action row (outlined)
        registerOutlined("Add", Icons.Outlined.Add)
        registerOutlined("FavoriteBorder", Icons.Outlined.FavoriteBorder)
        registerOutlined("Share", Icons.Outlined.Share)
        // Legacy filled fallbacks still used elsewhere
        registerFilled("Home", Icons.Filled.Home)
        registerFilled("Search", Icons.Filled.Search)
        registerFilled("Download", Icons.Filled.Download)
        registerFilled("Notifications", Icons.Filled.Notifications)
        registerFilled("Person", Icons.Filled.Person)
        // Top bar / details actions
        registerFilled("Cast", Icons.Filled.Cast)
        registerFilled("PlayArrow", Icons.Filled.PlayArrow)
        registerFilled("Add", Icons.Filled.Add)
        registerFilled("Favorite", Icons.Filled.Favorite)
        registerFilled("FavoriteBorder", Icons.Filled.FavoriteBorder)
        registerFilled("Share", Icons.Filled.Share)
        registerFilled("Close", Icons.Filled.Close)
        registerFilled("Check", Icons.Filled.Check)
        registerFilled("KeyboardArrowDown", Icons.Filled.KeyboardArrowDown)
        registerAutoMirroredFilled("ArrowBack", Icons.AutoMirrored.Filled.ArrowBack)
        // Account / settings rows
        registerFilled("Language", Icons.Filled.Language)
        registerFilled("Redeem", Icons.Filled.Redeem)
        registerFilled("Tv", Icons.Filled.Tv)
        registerFilled("Devices", Icons.Filled.Devices)
        registerFilled("Group", Icons.Filled.Group)
        registerFilled("SettingsRemote", Icons.Filled.SettingsRemote)
        registerFilled("ChevronRight", Icons.Filled.ChevronRight)
        registerFilled("OpenInNew", Icons.Filled.OpenInNew)
        registerFilled("Star", Icons.Filled.Star)
        registerFilled("StarBorder", Icons.Filled.StarBorder)
        registerFilled("SupportAgent", Icons.Filled.SupportAgent)
        registerFilled("Email", Icons.Filled.Email)
        // Subscribe plan feature icons
        registerFilled("Sensors", Icons.Filled.Sensors)
        registerFilled("HighQuality", Icons.Filled.HighQuality)
        registerFilled("Speaker", Icons.Filled.Speaker)
    }
