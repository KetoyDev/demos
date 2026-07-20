@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package dev.ketoy.hoichoi.ketoyscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Redeem
import androidx.compose.material.icons.filled.SettingsRemote
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.ketoy.annotations.KetoyComposable
import dev.ketoy.annotations.KetoyEntryPoint

// ── Downloads (empty state) ─────────────────────────────────────────────

@KetoyEntryPoint
@KetoyComposable
@Composable
fun DownloadsScreen() {
    Box(modifier = Modifier.fillMaxSize().background(Color(BG))) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "My Downloads",
                color = Color(WHITE),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(20.dp),
            )
            Column(
                modifier = Modifier.fillMaxWidth().weight(1f).padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
            Icon(
                imageVector = Icons.Filled.Download,
                contentDescription = null,
                tint = Color(RED),
                modifier = Modifier.size(48.dp),
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "No Downloads Yet!", color = Color(WHITE), fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your downloaded movies, shows and music will show up here.",
                color = Color(GRAY),
                fontSize = 14.sp,
            )
            Spacer(modifier = Modifier.height(28.dp))
            GradientButton(label = "Discover Movies & Shows") { navigateTo("home") }
            }
        }
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            BottomNav("downloads")
        }
    }
}

// ── Account / Profile ───────────────────────────────────────────────────

@KetoyEntryPoint
@KetoyComposable
@Composable
fun AccountScreen() {
    var showLogin by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize().background(Color(BG))) {
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        ) {
            GradientButton(label = "Subscribe Now") { navigateTo("subscribe") }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(27.dp))
                        .background(Color(0xFF26262C))
                        .clickable { showLogin = true },
                contentAlignment = Alignment.Center,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Person, contentDescription = null, tint = Color(WHITE), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Login / Sign Up", color = Color(WHITE), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "App Settings", color = Color(GRAY), fontSize = 15.sp, modifier = Modifier.padding(vertical = 8.dp))
            SettingRow("App Language", "English") {
                Icon(Icons.Filled.Language, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            SettingRow("Redeem Code", "") {
                Icon(Icons.Filled.Redeem, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            SettingRow("Activate TV", "") {
                Icon(Icons.Filled.Tv, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            SettingRow("Device Management", "Add/Remove Your Connected Devices") {
                Icon(Icons.Filled.Devices, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            SettingRow("Parental Control", "") {
                Icon(Icons.Filled.Group, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Video Settings", color = Color(GRAY), fontSize = 15.sp, modifier = Modifier.padding(vertical = 8.dp))
            SettingRow("Download Settings", "") {
                Icon(Icons.Filled.Download, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            SettingRow("Streaming Quality", "Auto") {
                Icon(Icons.Filled.SettingsRemote, null, tint = Color(WHITE), modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.height(24.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                FooterAction("Share") {
                    Icon(Icons.Filled.OpenInNew, null, tint = Color(GRAY), modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(40.dp))
                FooterAction("Rate Us") {
                    Icon(Icons.Filled.StarBorder, null, tint = Color(GRAY), modifier = Modifier.size(24.dp))
                }
                Spacer(modifier = Modifier.width(40.dp))
                FooterAction("Support") {
                    Icon(Icons.Filled.SupportAgent, null, tint = Color(GRAY), modifier = Modifier.size(24.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Version: 3.1.44 | Terms & Policy",
                color = Color(DIM),
                fontSize = 12.sp,
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            )
            Spacer(modifier = Modifier.height(100.dp))
            if (showLogin) {
                LoginSheet { showLogin = false }
            }
        }
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
            BottomNav("account")
        }
    }
}

@KetoyComposable
@Composable
fun LoginSheet(onClose: () -> Unit) {
    var phone by remember { mutableStateOf("") }
    ModalBottomSheet(
        onDismissRequest = { onClose() },
        containerColor = Color(0xFF16161C),
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Login/Signup", color = Color(WHITE), fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Close",
                    tint = Color(WHITE),
                    modifier = Modifier.size(24.dp).clickable { onClose() },
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "Login with Mobile Number", color = Color(GRAY), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "+91", color = Color(WHITE), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.Filled.KeyboardArrowDown, contentDescription = null, tint = Color(WHITE), modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Box(modifier = Modifier.weight(1f)) {
                    TextField(
                        value = phone,
                        onValueChange = { phone = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors =
                            TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFF22222A),
                                unfocusedContainerColor = Color(0xFF22222A),
                                focusedTextColor = Color(WHITE),
                                unfocusedTextColor = Color(WHITE),
                            ),
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            GradientButton(label = "Send OTP") {
                sendOtp(phone)
                login()
                onClose()
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "or continue with",
                color = Color(GRAY),
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                SocialButton()
                Spacer(modifier = Modifier.width(20.dp))
                SocialButton()
                Spacer(modifier = Modifier.width(20.dp))
                SocialButton()
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "I agree to the Terms & Privacy policy and am above 18+ years of age.",
                color = Color(GRAY),
                fontSize = 12.sp,
                modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
            )
        }
    }
}

@KetoyComposable
@Composable
fun SocialButton() {
    Box(
        modifier =
            Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(WHITE))
                .clickable { login() },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Filled.Email,
            contentDescription = "Continue",
            tint = Color(0xFF16161C),
            modifier = Modifier.size(24.dp),
        )
    }
}

/**
 * A settings row. The leading [icon] is a content slot so each call site passes a
 * static `Icons.Filled.*` — a `when`-over-`ImageVector` doesn't fold to the
 * canonical FQ the runtime icon resolver needs.
 */
@KetoyComposable
@Composable
fun SettingRow(
    title: String,
    subtitle: String,
    icon: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable { toast(title) }.padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon()
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, color = Color(WHITE), fontSize = 16.sp, fontWeight = FontWeight.Bold)
            if (subtitle.isNotEmpty()) {
                Text(text = subtitle, color = Color(GRAY), fontSize = 13.sp)
            }
        }
        Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = Color(GRAY), modifier = Modifier.size(22.dp))
    }
}

@KetoyComposable
@Composable
fun FooterAction(
    label: String,
    icon: @Composable () -> Unit,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { toast(label) }) {
        icon()
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, color = Color(GRAY), fontSize = 12.sp)
    }
}
