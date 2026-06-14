package com.example.ui.components

import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun WorkoutAnimation(
    animationType: String,
    modifier: Modifier = Modifier
) {
    var showYoutube by remember { mutableStateOf(true) }

    // Generate an infinite transitioning value between 0f and 1f for back-and-forth movement loops
    val transition = rememberInfiniteTransition(label = "WorkoutMotion")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "phase"
    )

    // Secondary running controller for continuous cycles (like running/jogging)
    val continuousPhase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "continuous"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
    ) {
        // Toggle tabs for YouTube coach vs 3D stick model
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                .padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        color = if (showYoutube) MaterialTheme.colorScheme.primary else Color.Transparent,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable { showYoutube = true }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📹 YouTube Video Tutorial",
                    color = if (showYoutube) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .background(
                        color = if (!showYoutube) MaterialTheme.colorScheme.primary else Color.Transparent,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable { showYoutube = false }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🤖 3D Stick Coach",
                    color = if (!showYoutube) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }

        if (showYoutube) {
            val videoId = getYoutubeVideoId(animationType)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(Color.Black, shape = RoundedCornerShape(16.dp))
            ) {
                AndroidView(
                    modifier = Modifier.fillMaxSize(),
                    factory = { context ->
                        WebView(context).apply {
                            layoutParams = ViewGroup.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                            settings.apply {
                                javaScriptEnabled = true
                                domStorageEnabled = true
                                useWideViewPort = true
                                loadWithOverviewMode = true
                                mediaPlaybackRequiresUserGesture = false
                            }
                            webViewClient = WebViewClient()
                            webChromeClient = WebChromeClient()
                        }
                    },
                    update = { webView ->
                        val embedHtml = """
                            <html>
                            <body style="margin:0;padding:0;background:#000;">
                                <iframe width="100%" height="100%" 
                                    src="https://www.youtube.com/embed/$videoId?autoplay=1&mute=1&loop=1&playlist=$videoId" 
                                    title="FitRoz Coach Clip" 
                                    frameborder="0" 
                                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" 
                                    allowfullscreen>
                                </iframe>
                            </body>
                            </html>
                        """.trimIndent()
                        webView.loadDataWithBaseURL("https://www.youtube.com", embedHtml, "text/html", "utf-8", null)
                    }
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.surfaceVariant,
                                MaterialTheme.colorScheme.surface
                            )
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
        val colorPrimary = MaterialTheme.colorScheme.primary
        val colorSecondary = MaterialTheme.colorScheme.secondary
        val colorTertiary = MaterialTheme.colorScheme.tertiary
        val colorOnSurface = MaterialTheme.colorScheme.onSurface

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            val centerX = canvasWidth / 2f
            val centerY = canvasHeight / 2f

            // Ground Line
            drawLine(
                color = colorOnSurface.copy(alpha = 0.2f),
                start = Offset(20f, canvasHeight - 20f),
                end = Offset(canvasWidth - 20f, canvasHeight - 20f),
                strokeWidth = 4f,
                cap = StrokeCap.Round
            )

            when (animationType) {
                "SQUATS" -> {
                    // Squat movement: body lowers downwards
                    val squatYOffset = phase * 40f
                    val pelvisY = centerY + 10f + squatYOffset
                    val headY = centerY - 50f + squatYOffset

                    // Draw Head
                    drawCircle(color = colorPrimary, radius = 18f, center = Offset(centerX, headY))
                    // Draw Spine / Torso
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, headY + 18f),
                        end = Offset(centerX, pelvisY),
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Thighs / Knees (Knees bend outward)
                    val kneeX = centerX - 30f - (phase * 15f)
                    val kneeY = pelvisY + 30f
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX, pelvisY),
                        end = Offset(kneeX, kneeY),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    // Shin to feet
                    drawLine(
                        color = colorTertiary,
                        start = Offset(kneeX, kneeY),
                        end = Offset(centerX - 25f, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    // Arms pushing forward
                    val wristX = centerX + 40f
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, headY + 30f),
                        end = Offset(wristX, headY + 25f - (phase * 10f)),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )
                }
                "PUSH_UPS" -> {
                    // Pushups: diagonal body pivoting around toes
                    val pushUpOffset = phase * 32f
                    // Pivot toes on ground
                    val toes = Offset(centerX - 60f, canvasHeight - 24f)
                    val shoulders = Offset(centerX + 60f, centerY + 10f + pushUpOffset)
                    val hips = Offset(centerX, centerY + 20f + (pushUpOffset * 0.7f))
                    val head = Offset(shoulders.x + 15f, shoulders.y - 12f)

                    // Draw Head
                    drawCircle(color = colorPrimary, radius = 14f, center = head)
                    // Draw diagonal body line (Spine to toes)
                    drawLine(
                        color = colorSecondary,
                        start = toes,
                        end = shoulders,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Arms (Pushing from floor to shoulders)
                    val elbow = Offset(centerX + 40f, canvasHeight - 20f)
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX + 50f, canvasHeight - 20f),
                        end = elbow,
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = elbow,
                        end = shoulders,
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
                "FIRE_HYDRANTS" -> {
                    // On hands and knees, lifting side leg
                    val coreX = centerX - 10f
                    val spineEnd = coreX + 50f
                    val neck = coreX - 40f
                    val tableY = centerY + 20f

                    // Hands in front
                    drawLine(
                        color = colorOnSurface.copy(alpha = 0.4f),
                        start = Offset(neck, tableY),
                        end = Offset(neck, canvasHeight - 22f),
                        strokeWidth = 7f,
                        cap = StrokeCap.Round
                    )
                    // Stabilizing knee
                    drawLine(
                        color = colorOnSurface.copy(alpha = 0.4f),
                        start = Offset(spineEnd, tableY),
                        end = Offset(spineEnd, canvasHeight - 22f),
                        strokeWidth = 7f,
                        cap = StrokeCap.Round
                    )
                    // Spine / Torso
                    drawLine(
                        color = colorSecondary,
                        start = Offset(neck, tableY),
                        end = Offset(spineEnd, tableY),
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Head
                    drawCircle(color = colorPrimary, radius = 14f, center = Offset(neck - 15f, tableY - 15f))

                    // Floating dynamic leg raising upward
                    val raiseAngle = phase * 45f
                    val legAngleRad = Math.toRadians(raiseAngle.toDouble())
                    val curLegKneeY = tableY - (sin(legAngleRad) * 40f).toFloat()
                    val curLegKneeX = spineEnd + (cos(legAngleRad) * 20f).toFloat()

                    drawLine(
                        color = colorTertiary,
                        start = Offset(spineEnd, tableY),
                        end = Offset(curLegKneeX, curLegKneeY),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
                "BRIDGES" -> {
                    // Lie on back, hoist pelvis
                    val bridgeRaise = phase * 45f
                    val head = Offset(centerX - 60f, canvasHeight - 23f)
                    val shoulders = Offset(centerX - 35f, canvasHeight - 23f)
                    val hips = Offset(centerX + 15f, canvasHeight - 50f - bridgeRaise)
                    val knees = Offset(centerX + 55f, canvasHeight - 55f)
                    val feet = Offset(centerX + 55f, canvasHeight - 22f)

                    // Draw Head
                    drawCircle(color = colorPrimary, radius = 14f, center = head)
                    // Shoulder base
                    drawLine(
                        color = colorSecondary,
                        start = shoulders,
                        end = hips,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Hips to knees
                    drawLine(
                        color = colorSecondary,
                        start = hips,
                        end = knees,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Knees to feet on floor
                    drawLine(
                        color = colorTertiary,
                        start = knees,
                        end = feet,
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
                "PLANK" -> {
                    // Perfectly flat hovering body
                    val cycleHover = sin(continuousPhase) * 4f
                    val toes = Offset(centerX - 70f, canvasHeight - 26f)
                    val head = Offset(centerX + 70f, canvasHeight - 48f + cycleHover)
                    val shoulders = Offset(centerX + 50f, canvasHeight - 48f + cycleHover)
                    val hips = Offset(centerX - 10f, canvasHeight - 38f + (cycleHover * 0.5f))

                    // Draw head
                    drawCircle(color = colorPrimary, radius = 13f, center = head)
                    // Spine
                    drawLine(
                        color = colorSecondary,
                        start = toes,
                        end = shoulders,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Forearm resting on deck
                    drawLine(
                        color = colorTertiary,
                        start = shoulders,
                        end = Offset(centerX + 50f, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
                "LEG_RAISES" -> {
                    // Lie on back, swing legs 0 to 90 deg
                    val legAngle = phase * 90f
                    val rad = Math.toRadians(legAngle.toDouble())
                    val head = Offset(centerX - 50f, canvasHeight - 23f)
                    val hips = Offset(centerX, canvasHeight - 23f)
                    
                    val footX = hips.x + (cos(rad) * 75f).toFloat()
                    val footY = hips.y - (sin(rad) * 75f).toFloat()

                    // Head
                    drawCircle(color = colorPrimary, radius = 14f, center = head)
                    // Spine flat
                    drawLine(
                        color = colorSecondary,
                        start = head,
                        end = hips,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Raised Legs
                    drawLine(
                        color = colorTertiary,
                        start = hips,
                        end = Offset(footX, footY),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
                "BICYCLE_CRUNCHES" -> {
                    // Alternate knees bicycling
                    val cycleAngle = continuousPhase
                    val kneeX1 = centerX + 10f + cos(cycleAngle) * 30f
                    val kneeY1 = centerY + sin(cycleAngle) * 20f
                    val kneeX2 = centerX + 10f - cos(cycleAngle) * 30f
                    val kneeY2 = centerY - sin(cycleAngle) * 20f

                    val head = Offset(centerX - 40f, centerY + 20f)
                    val shoulders = Offset(centerX - 25f, centerY + 20f)
                    val hips = Offset(centerX + 20f, centerY + 20f)

                    // Head
                    drawCircle(color = colorPrimary, radius = 13f, center = head)
                    // Torso flat
                    drawLine(
                        color = colorSecondary,
                        start = shoulders,
                        end = hips,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Legs cycling
                    drawLine(
                        color = colorTertiary,
                        start = hips,
                        end = Offset(kneeX1, kneeY1),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = hips,
                        end = Offset(kneeX2, kneeY2),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )
                }
                "PRESS" -> {
                    // Dumbbell chest press: lying down, driving weights up
                    val weightRaise = phase * 50f
                    val head = Offset(centerX - 50f, canvasHeight - 23f)
                    val hips = Offset(centerX + 50f, canvasHeight - 23f)
                    val shoulders = Offset(centerX - 20f, canvasHeight - 23f)

                    // Flat Body
                    drawCircle(color = colorPrimary, radius = 14f, center = head)
                    drawLine(
                        color = colorSecondary,
                        start = head,
                        end = hips,
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )

                    // Arms squeezing weight up
                    val gearY = canvasHeight - 40f - weightRaise
                    drawLine(
                        color = colorTertiary,
                        start = shoulders,
                        end = Offset(shoulders.x, gearY),
                        strokeWidth = 7f,
                        cap = StrokeCap.Round
                    )
                    // Dumbbell block
                    drawLine(
                        color = colorOnSurface,
                        start = Offset(shoulders.x - 18f, gearY),
                        end = Offset(shoulders.x + 18f, gearY),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
                "CURLS" -> {
                    // Stand up curls
                    val curlLift = phase * 45f
                    val headY = centerY - 55f
                    val spineBottomY = centerY + 30f

                    // Standing base
                    drawCircle(color = colorPrimary, radius = 15f, center = Offset(centerX, headY))
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, headY + 15f),
                        end = Offset(centerX, spineBottomY),
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, spineBottomY),
                        end = Offset(centerX, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )

                    // Bicep lift
                    val elbow = Offset(centerX - 15f, centerY - 10f)
                    val wristAngle = Math.toRadians((140f - curlLift).toDouble())
                    val wristX = elbow.x + (cos(wristAngle) * 30f).toFloat()
                    val wristY = elbow.y - (sin(wristAngle) * 30f).toFloat()

                    // Arm and Weight
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX, centerY - 25f),
                        end = elbow,
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = elbow,
                        end = Offset(wristX, wristY),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )
                    // Symmetrical Dumbbell in hand
                    drawCircle(color = colorOnSurface, radius = 10f, center = Offset(wristX, wristY))
                }
                "JUMPING_JACKS" -> {
                    // Star jumping and leg spreading
                    val feetOuter = phase * 40f
                    val armRaise = phase * 75f

                    // Head
                    drawCircle(color = colorPrimary, radius = 16f, center = Offset(centerX, centerY - 50f))
                    // Spine
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, centerY - 34f),
                        end = Offset(centerX, centerY + 15f),
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    // Left leg & Right leg spreading
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX, centerY + 15f),
                        end = Offset(centerX - 10f - feetOuter, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX, centerY + 15f),
                        end = Offset(centerX + 10f + feetOuter, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    // Arms rising
                    val radArmL = Math.toRadians((20f + armRaise).toDouble())
                    val radArmR = Math.toRadians((160f - armRaise).toDouble())
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, centerY - 25f),
                        end = Offset(centerX - (cos(radArmL)*45f).toFloat(), centerY - 25f - (sin(radArmL)*45f).toFloat()),
                        strokeWidth = 7f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, centerY - 25f),
                        end = Offset(centerX + (cos(radArmR)*45f).toFloat() - 40f, centerY - 25f - (sin(radArmR)*45f).toFloat() + 20f),
                        strokeWidth = 7f,
                        cap = StrokeCap.Round
                    )
                }
                "JOGGING" -> {
                    // Running loop simulation
                    val legsAng1 = sin(continuousPhase) * 35f
                    val legsAng2 = cos(continuousPhase) * 35f

                    // Head
                    drawCircle(color = colorPrimary, radius = 15f, center = Offset(centerX - 10f, centerY - 50f))
                    // Spine slightly angled forward
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX - 10f, centerY - 35f),
                        end = Offset(centerX - 3f, centerY + 15f),
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )

                    // Swinging Legs
                    val radLeg1 = Math.toRadians((90f + legsAng1).toDouble())
                    val radLeg2 = Math.toRadians((90f - legsAng2).toDouble())
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX - 3f, centerY + 15f),
                        end = Offset(centerX - 3f - (sin(radLeg1)*45f).toFloat(), canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX - 3f, centerY + 15f),
                        end = Offset(centerX - 3f + (sin(radLeg2)*45f).toFloat(), canvasHeight - 22f),
                        strokeWidth = 6f,
                        cap = StrokeCap.Round
                    )
                }
                "BREATHING" -> {
                    // Gentle glowing breathing ring expanding
                    val scaleFactor = 0.5f + (phase * 0.5f)
                    drawCircle(
                        color = colorSecondary.copy(alpha = 0.3f),
                        radius = 110f * scaleFactor,
                        center = Offset(centerX, centerY)
                    )
                    drawCircle(
                        color = colorPrimary,
                        radius = 65f * scaleFactor,
                        center = Offset(centerX, centerY),
                        style = Stroke(width = 8f)
                    )
                }
                else -> {
                    // Generic elegant stretch pose
                    val stretchPhase = phase * 15f
                    drawCircle(color = colorPrimary, radius = 16f, center = Offset(centerX, centerY - 45f - stretchPhase))
                    drawLine(
                        color = colorSecondary,
                        start = Offset(centerX, centerY - 30f - stretchPhase),
                        end = Offset(centerX, centerY + 30f),
                        strokeWidth = 10f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX, centerY + 30f),
                        end = Offset(centerX - 15f, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = colorTertiary,
                        start = Offset(centerX, centerY + 30f),
                        end = Offset(centerX + 15f, canvasHeight - 22f),
                        strokeWidth = 8f,
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        // Overlay small helper state text
        val motionLabel = if (animationType == "BREATHING") {
            if (phase > 0.5f) "EXHALE..." else "INHALE..."
        } else {
            "PERFECT FORM CHECK ✔"
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(8.dp)
                .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = motionLabel,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
}
}

fun getYoutubeVideoId(animationType: String): String {
    return when (animationType.uppercase()) {
        "SQUATS" -> "aclHkVaku9U"
        "PUSH_UPS" -> "IODxDxX7oi4"
        "FIRE_HYDRANTS" -> "7V2Yt2fN9h0"
        "BRIDGES" -> "wPM8co452C0"
        "PLANK" -> "B296mQDhrW4"
        "LEG_RAISES" -> "JB2oyawG9KI"
        "BICYCLE_CRUNCHES" -> "Iwyvozck_v8"
        "PRESS" -> "v9EitS875A8"
        "CURLS" -> "ykJgrb560_Y"
        "JUMPING_JACKS" -> "nGAHsVR0S_c"
        "JOGGING" -> "H0g_f0Vq_pI"
        "BREATHING" -> "aNXKjGF_p9w"
        else -> "4bO042S3YRE" // Default stretch
    }
}
