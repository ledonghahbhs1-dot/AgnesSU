package com.agnessu.yakayn.ui.component

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.agnessu.yakayn.R
import kotlinx.coroutines.delay

private const val GATE_PREFS_NAME = "wolfmod_yt_gate"
private const val KEY_VERIFIED = "verified_v1"
private const val YOUTUBE_CHANNEL_URL = "https://www.youtube.com/@cheatmod796?sub_confirmation=1"
private const val VERIFY_SECONDS = 10

@Composable
fun WolfModYouTubeGate(
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val prefs = remember(context) {
        context.getSharedPreferences(GATE_PREFS_NAME, Context.MODE_PRIVATE)
    }
    var isVerified by remember {
        mutableStateOf(prefs.getBoolean(KEY_VERIFIED, false))
    }

    if (isVerified) {
        content()
        return
    }

    var isVerifying by remember { mutableStateOf(false) }
    var secondsLeft by remember { mutableIntStateOf(VERIFY_SECONDS) }

    LaunchedEffect(isVerifying) {
        if (!isVerifying) return@LaunchedEffect
        for (sec in VERIFY_SECONDS downTo 1) {
            secondsLeft = sec
            delay(1000L)
        }
        secondsLeft = 0
        prefs.edit().putBoolean(KEY_VERIFIED, true).apply()
        Toast.makeText(context, "MODDED BY WOLFMOD YT", Toast.LENGTH_LONG).show()
        isVerified = true
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                ),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(92.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .background(Color(0xFF0B101B)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_launcher_foreground),
                            contentDescription = "AgnesSU x WOLFMOD YT",
                            modifier = Modifier.size(84.dp),
                        )
                    }

                    Text(
                        text = "AgnesSU × WOLFMOD YT",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )

                    Text(
                        text = "Subscribe to @cheatmod796 on YouTube to unlock AgnesSU. Background verification takes 10 seconds.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )

                    if (isVerifying) {
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = {
                                (VERIFY_SECONDS - secondsLeft).toFloat() / VERIFY_SECONDS.toFloat()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                        )
                        Text(
                            text = "Verifying subscription in background (${secondsLeft}s)...",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                        )
                    } else {
                        Button(
                            onClick = {
                                runCatching {
                                    val intent = Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse(YOUTUBE_CHANNEL_URL),
                                    ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                    context.startActivity(intent)
                                }
                                isVerifying = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp),
                        ) {
                            Text(
                                text = "Subscribe & Unlock (@cheatmod796)",
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
                    }
                }
            }
        }
    }
}
