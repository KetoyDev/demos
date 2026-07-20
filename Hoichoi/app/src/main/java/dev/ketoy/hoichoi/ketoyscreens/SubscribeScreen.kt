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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.HighQuality
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.ketoy.annotations.KetoyComposable
import dev.ketoy.annotations.KetoyEntryPoint

@KetoyEntryPoint
@KetoyComposable
@Composable
fun SubscribeScreen() {
    var selected by remember { mutableStateOf("annual") }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color(BG))
        .padding(16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color(WHITE),
                modifier = Modifier
                    .size(26.dp)
                    .clickable { goBack() },
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "Choose Your Plan",
                color = Color(WHITE),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier =
                    Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                listOf(
                                    Color(RED),
                                    Color(MAGENTA)
                                )
                            )
                        )
                        .clickable { login() }
                        .padding(horizontal = 18.dp, vertical = 6.dp),
            ) {
                Text(
                    text = "Login",
                    color = Color(WHITE),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Reactive selection without a runtime-conditional modifier: the whole pair of
        // cards is re-rendered from the recomposing Column scope, and each branch uses
        // a *static* background (gradient for the selected plan, gray for the other).
        // Tapping a card mutates `selected`, which re-runs this `if` and swaps the fills.

//        Box(
//            modifier =
//                Modifier
//                    .fillMaxWidth()
//                    .clip(RoundedCornerShape(18.dp))
//                    .background(
//                        brush = Brush.horizontalGradient(
//                            colors = if (selected == "annual") listOf(
//                                Color(RED),
//                                Color(MAGENTA)
//                            ) else listOf(Color(0xFF2A2A31), Color(0xFF2A2A31))
//                        )
//                    )
//                    .clickable { selected = "annual" },
//        ) {
//            PlanCard("ANNUAL", "₹ 999", "/ billed annually", "4 Devices", "2 Streams")
//        }
//        Spacer(modifier = Modifier.height(14.dp))
//        Box(
//            modifier =
//                Modifier
//                    .fillMaxWidth()
//                    .clip(RoundedCornerShape(18.dp))
//                    .background(
//                        brush = Brush.horizontalGradient(
//                            colors = if (selected == "quarterly") listOf(
//                                Color(RED),
//                                Color(MAGENTA)
//                            ) else listOf(Color(0xFF2A2A31), Color(0xFF2A2A31))
//                        )
//                    )
//                    .clickable { selected = "quarterly" },
//        ) {
//            PlanCard("QUARTERLY", "₹ 499", "/ billed quarterly", "2 Devices", "1 Stream")
//        }

        if (selected == "annual") {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                listOf(
                                    Color(RED),
                                    Color(MAGENTA)
                                )
                            )
                        )
                        .clickable { selected = "annual" },
            ) {
                PlanCard("ANNUAL", "₹ 999", "/ billed annually", "4 Devices", "2 Streams")
            }
            Spacer(modifier = Modifier.height(14.dp))
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFF2A2A31))
                        .clickable { selected = "quarterly" },
            ) {
                PlanCard("QUARTERLY", "₹ 499", "/ billed quarterly", "2 Devices", "1 Stream")
            }
        } else {
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFF2A2A31))
                        .clickable { selected = "annual" },
            ) {
                PlanCard("ANNUAL", "₹ 999", "/ billed annually", "4 Devices", "2 Streams")
            }
            Spacer(modifier = Modifier.height(14.dp))
            Box(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                listOf(
                                    Color(RED),
                                    Color(MAGENTA)
                                )
                            )
                        )
                        .clickable { selected = "quarterly" },
            ) {
                PlanCard("QUARTERLY", "₹ 499", "/ billed quarterly", "2 Devices", "1 Stream")
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "UPI / CARD ▾",
                color = Color(WHITE),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(16.dp))
            Box(modifier = Modifier.weight(1f)) {
                GradientButton(label = if (selected == "annual") "Pay ₹ 999" else "Pay ₹ 499") {
                    subscribe(
                        selected
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Apply Promo Code",
            color = Color(WHITE),
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { toast("Enter a promo code (demo)") },
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Subscription auto-renews. Cancel anytime. See Terms of Use & Privacy Policy.",
            color = Color(DIM),
            fontSize = 12.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
        )
    }
}

@KetoyComposable
@Composable
fun PlanCard(
    title: String,
    price: String,
    billing: String,
    devices: String,
    streams: String,
) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(18.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(text = title, color = Color(WHITE), fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.weight(1f))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = price,
                    color = Color(WHITE),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(text = billing, color = Color(0xFFEDEDED), fontSize = 13.sp)
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            PlanFeature(devices) {
                Icon(
                    Icons.Filled.Tv,
                    null,
                    tint = Color(WHITE),
                    modifier = Modifier.size(24.dp)
                )
            }
            PlanFeature(streams) {
                Icon(
                    Icons.Filled.Sensors,
                    null,
                    tint = Color(WHITE),
                    modifier = Modifier.size(24.dp)
                )
            }
            PlanFeature("Full HD") {
                Icon(
                    Icons.Filled.HighQuality,
                    null,
                    tint = Color(WHITE),
                    modifier = Modifier.size(24.dp)
                )
            }
            PlanFeature("Stereo") {
                Icon(
                    Icons.Filled.Speaker,
                    null,
                    tint = Color(WHITE),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@KetoyComposable
@Composable
fun PlanFeature(
    label: String,
    icon: @Composable () -> Unit,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        icon()
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, color = Color(WHITE), fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}
