package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.ui.components.WorkoutAnimation
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.cos
import kotlin.math.sin

// Global Translation Object
object Loc {
    val translations = mapOf(
        "en" to mapOf(
            "dashboard" to "Dashboard",
            "workouts" to "Workouts",
            "habits" to "Habits",
            "nutrition" to "Nutrition",
            "settings" to "Settings",
            "app_title" to "FitRoz",
            "app_tagline" to "Everyday Fitness & Lifestyle",
            "streak" to "Streak",
            "days" to "Days",
            "streak_cheer" to "Keep grinding! Consistency is key. 🔥",
            "hydration" to "Hydration Tracker",
            "water_glasses" to "Glasses Drunk",
            "water_tip" to "Tip: 3.5 - 4 Liters required daily. Consume 1-2 sips between sets, never gulp big glasses.",
            "target" to "Daily Target: 8 Glasses (2-3 Liters)",
            "challenges" to "Challenge Engine",
            "start_7d" to "Start 7-Day Challenge",
            "start_30d" to "Start 30-Day Challenge",
            "start_60d" to "Start 60-Day Challenge",
            "active_challenge" to "Active Challenge",
            "no_active_challenge" to "No challenge active! Join a tier to gamify your streak.",
            "custom_challenge" to "Custom Day Challenge",
            "start_custom" to "Join Custom Days",
            "progress" to "Your Consistency Progress",
            "habits_title" to "Daily Habits Checklist",
            "habits_subtitle" to "Adherence to North-Indian Vegetarian Diet & Muscle Building Rules",
            "view_daily" to "Daily Checklist",
            "view_weekly" to "Weekly Summary",
            "morning_title" to "Morning Routine (Bodyweight)",
            "morning_subtitle" to "Bodyweight strength, posture corrections & height elongations",
            "evening_title" to "Evening Routine (Dumbbells)",
            "evening_subtitle" to "Dumbbell strength, shoulder width & hip framing",
            "start_button" to "Start Workout",
            "rest_time" to "Rest Remaining:",
            "back_to_overview" to "Back to Overview List",
            "exercises_count" to "Exercises Scheduled",
            "custom_ex_title" to "Add Custom Exercise",
            "add_button" to "Insert Exercise",
            "field_name" to "Exercise Name",
            "field_sets" to "Sets",
            "field_reps" to "Reps / Targets",
            "field_focus" to "Kaise Karein / Execution Focus",
            "field_routine" to "Routine Type (Morning/Evening)",
            "voice_coach" to "Voice Coach Option",
            "voice_enabled" to "Voice Coach Guidance Enabled",
            "countdown_setting" to "Exercise Period (Seconds)",
            "rest_setting" to "Rest Interval (Seconds)",
            "language_selection" to "UI Translation & Language",
            "dark_mode" to "Dark Visual Theme",
            "diet_hdr" to "FitRoz Diet Plan (Calorie Deficit)",
            "sunday_rec" to "Sunday recovery mobility phase active. Reset, stretch and restore joints.",
            "quit_btn" to "Quit Challenge",
            "custom_exercise_hint" to "Add your own personalized moves into the routine!",
            "warmup_shared" to "Both routines share unified joint preparation warm-ups."
        ),
        "hi" to mapOf(
            "dashboard" to "डैशबोर्ड",
            "workouts" to "वर्कआउट",
            "habits" to "आदतें",
            "nutrition" to "आहार",
            "settings" to "सेटिंग्स",
            "app_title" to "फिटरोज़",
            "app_tagline" to "रोजाना फिटनेस और बेहतर जीवन",
            "streak" to "लगातार दिन (स्ट्रिक)",
            "days" to "दिन",
            "streak_cheer" to "रोजाना मेहनत करें! निरंतरता ही सफलता की कुंजी है। 🔥",
            "hydration" to "पानी का नियम (हाइड्रेशन)",
            "water_glasses" to "पिए गए गिलास",
            "water_tip" to "सलाह: रोज 3.5 - 4 लीटर पानी जुरूरी है। व्यायाम के बीच सिर्फ 1-2 घूंट पिएं, एक साथ ज्यादा नहीं।",
            "target" to "दैनिक लक्ष्य: 8 गिलास (2 से 3 लीटर)",
            "challenges" to "चुनौतियां",
            "start_7d" to "7-दिन की चुनौती शुरू करें",
            "start_30d" to "30-दिन की चुनौती शुरू करें",
            "start_60d" to "60-दिन की चुनौती शुरू करें",
            "active_challenge" to "सक्रिय चुनौती",
            "no_active_challenge" to "कोई सक्रिय चुनौती नहीं! चुनौती चुनें और खुद को प्रेरित करें।",
            "custom_challenge" to "कस्टम दिनों की चुनौती",
            "start_custom" to "कस्टम चुनौती में शामिल हों",
            "progress" to "निरंतरता का ग्राफ",
            "habits_title" to "दैनिक आदतों की सूची",
            "habits_subtitle" to "शुद्ध शाकाहारी भोजन और शरीर गठन नियमों का पालन करें",
            "view_daily" to "दैनिक सूची",
            "view_weekly" to "साप्ताहिक प्रगति",
            "morning_title" to "सुबह का वर्कआउट (बॉडीवेट)",
            "morning_subtitle" to "ताकत बढ़ाएं, सही पोस्चर और लंबाई बढ़ाने की कसरत",
            "evening_title" to "शाम का वर्कआउट (डंबल)",
            "evening_subtitle" to "ताकत और सुडौल हिप्स के लिए डंबल ट्रेनिंग",
            "start_button" to "वर्कआउट शुरू करें",
            "rest_time" to "आराम का समय शेष:",
            "back_to_overview" to "पीछे जाएं",
            "exercises_count" to "कसरत की संख्या",
            "custom_ex_title" to "कस्टम व्यायाम जोड़ें",
            "add_button" to "कसरत जोड़ें",
            "field_name" to "कसरत का नाम",
            "field_sets" to "सेट्स (Sets)",
            "field_reps" to "रेप्स / वजन",
            "field_focus" to "कैसे करें / ध्यान केंद्रित करें",
            "field_routine" to "रूटीन प्रकार (Morning/Evening)",
            "voice_coach" to "आवाज गाइड विकल्प",
            "voice_enabled" to "ऑडियो वॉइस कोच सक्षम करें",
            "countdown_setting" to "कसरत करने का समय (सेकंड)",
            "rest_setting" to "आराम का समय (सेकंड)",
            "language_selection" to "अनुवाद और भाषा",
            "dark_mode" to "डार्क वेब थीम",
            "diet_hdr" to "फिटरोज़ आहार तालिका (कम कैलोरी)",
            "sunday_rec" to "रविवार रिकवरी दिन: रीढ़ और जोड़ों के लचीलेपन के लिए हल्का योग करें।",
            "quit_btn" to "चुनौती छोड़ें",
            "custom_exercise_hint" to "अपने पसंदीदा व्यायाम सूची में शामिल करें!",
            "warmup_shared" to "दोनों रूटीन में जोड़ों को लचीला बनाने के वार्म-अप शामिल हैं।"
        ),
        "hinglish" to mapOf(
            "dashboard" to "Dashboard",
            "workouts" to "Workouts",
            "habits" to "Habits",
            "nutrition" to "Diet Plan",
            "settings" to "Settings",
            "app_title" to "FitRoz",
            "app_tagline" to "Roz Workout & Healthy Lifestyle",
            "streak" to "Workouts Streak",
            "days" to "Days",
            "streak_cheer" to "Dil se mehnat karo! Consistency hi streaks banayegi. 🔥",
            "hydration" to "Water Tracking (Paani)",
            "water_glasses" to "Gilas piye",
            "water_tip" to "Rule: Din bhar me 3.5 se 4 Liter paani zaroor piyein. Sets ke beech sirf small sips gatakna hai.",
            "target" to "Daily Target: 8 Glasses (2-3 Liters)",
            "challenges" to "Challenge Center",
            "start_7d" to "7-Day Challenge Shuru karein",
            "start_30d" to "30-Day Challenge Join karein",
            "start_60d" to "60-Day Challenge Shuru karein",
            "active_challenge" to "Active Challenge Shuru Hai",
            "no_active_challenge" to "Koi challenge active nahi hai. Join karke self-build kariye!",
            "custom_challenge" to "Custom Days Challenge",
            "start_custom" to "Custom Join karein",
            "progress" to "Aapki consistency progress",
            "habits_title" to "Daily Habits Checklist",
            "habits_subtitle" to "North-Indian Vegetarian healthy diet aur rules check karein",
            "view_daily" to "Daily Habits",
            "view_weekly" to "Weekly Sheet",
            "morning_title" to "Morning Routine (Bodyweight)",
            "morning_subtitle" to "Uthak-baithak, stretches aur core strength exercises",
            "evening_title" to "Evening Routine (Dumbbells)",
            "evening_subtitle" to "Hypertrophy, dynamic shoulder press & postures",
            "start_button" to "Ab Shuru Karein (Start)",
            "rest_time" to "Rest ka time bacha:",
            "back_to_overview" to "Routines List par swith karein",
            "exercises_count" to "Exercises scheduled hain",
            "custom_ex_title" to "Apna Custom Exercise Dalein",
            "add_button" to "Add kijiye",
            "field_name" to "Exercise Name",
            "field_sets" to "Sets",
            "field_reps" to "Reps ya Target seconds",
            "field_focus" to "Kaise karein / Target zone",
            "field_routine" to "Routine zone (Morning/Evening)",
            "voice_coach" to "Audio Coach Settings",
            "voice_enabled" to "Interactive Voice Coach chalu rakhein",
            "countdown_setting" to "Exercise Target (Seconds)",
            "rest_setting" to "Rest Interval (Seconds)",
            "language_selection" to "UI Language badlein",
            "dark_mode" to "Dark theme chalu karein",
            "diet_hdr" to "Diet Plan Details (Calorie Deficit)",
            "sunday_rec" to "Sunday is Recovery day. Joint flexibility aur breathing exercises karein.",
            "quit_btn" to "Challenge Quit karein",
            "custom_exercise_hint" to "Routines ke end me automatic add ho jaayengi!",
            "warmup_shared" to "Dono sessions me initial Joint warms same rahenge."
        )
    )

    fun get(lang: String, key: String): String {
        return translations[lang]?.get(key) ?: key
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun FitAppContent(viewModel: FitViewModel) {
    var showSplash by remember { mutableStateOf(true) }

    // Multi-Language localization selection shorthand
    val lang = viewModel.selectedLanguage

    // Active bottom navigation tab: "dashboard", "workouts", "habits", "nutrition", "settings"
    var activeTab by remember { mutableStateOf("dashboard") }

    // Splash Screen Transition Loop
    LaunchedEffect(Unit) {
        delay(2500) // Beautiful cinematic intro timing
        showSplash = false
    }

    MaterialTheme(
        colorScheme = if (viewModel.isDarkMode) {
            darkColorScheme(
                primary = Color(0xFF3B82F6),      // Electric Slate Blue
                secondary = Color(0xFF10B981),    // Energy Emerald
                tertiary = Color(0xFFF97316),     // Amber Orange
                background = Color(0xFF0F172A),   // Deep Dark Navy Slate
                surface = Color(0xFF1E293B),      // Slate Grey Surface
                surfaceVariant = Color(0xFF334155),
                outlineVariant = Color(0xFF334155),
                primaryContainer = Color(0xFF1E3A8A),
                onPrimaryContainer = Color(0xFFEFF6FF)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFF2563EB),      // Bright Electric Blue
                secondary = Color(0xFF059669),    // Jade Emerald
                tertiary = Color(0xFFD97706),     // Golden Amber
                background = Color(0xFFF3F4F9),   // Ice Slate Gray
                surface = Color(0xFFFFFFFF),
                surfaceVariant = Color(0xFFF1F5F9),
                outlineVariant = Color(0xFFE2E8F0),
                primaryContainer = Color(0xFFDBEAFE),
                onPrimaryContainer = Color(0xFF1E40AF)
            )
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (showSplash) {
                // Splash screen with spinning vector orb & brand title
                SplashTransition()
            } else {
                Scaffold(
                    bottomBar = {
                        val shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                        NavigationBar(
                            modifier = Modifier
                                .testTag("fitroz_bottom_nav")
                                .clip(shape)
                                .border(BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), shape),
                            tonalElevation = 8.dp,
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            val items = listOf(
                                Triple("dashboard", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
                                Triple("workouts", Icons.Filled.FitnessCenter, Icons.Outlined.FitnessCenter),
                                Triple("habits", Icons.Filled.Checklist, Icons.Outlined.Checklist),
                                Triple("nutrition", Icons.Filled.Restaurant, Icons.Outlined.Restaurant),
                                Triple("settings", Icons.Filled.Settings, Icons.Outlined.Settings)
                            )
                            items.forEach { (tabId, filledIcon, emptyIcon) ->
                                NavigationBarItem(
                                    selected = activeTab == tabId,
                                    onClick = { activeTab = tabId },
                                    icon = {
                                        Icon(
                                            imageVector = if (activeTab == tabId) filledIcon else emptyIcon,
                                            contentDescription = tabId
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = Loc.get(lang, tabId),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    },
                                    modifier = Modifier.testTag("nav_${tabId}")
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        AnimatedContent(
                            targetState = activeTab,
                            transitionSpec = {
                                slideInHorizontally { width -> width } + fadeIn() with
                                        slideOutHorizontally { width -> -width } + fadeOut()
                            },
                            label = "tab_switch"
                        ) { targetTab ->
                            when (targetTab) {
                                "dashboard" -> DashboardScreen(viewModel, onNavigateToTab = { activeTab = it })
                                "workouts" -> WorkoutsScreen(viewModel)
                                "habits" -> HabitsScreen(viewModel)
                                "nutrition" -> NutritionScreen(viewModel)
                                "settings" -> SettingsScreen(viewModel)
                            }
                        }

                        // Full Screen Overlay Sheet when Active workout is playing
                        if (viewModel.isWorkoutActive) {
                            ActiveWorkoutOverlay(viewModel)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SplashTransition() {
    val infiniteTransition = rememberInfiniteTransition(label = "SplashOrb")
    val orbitAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbit"
    )
    val scalePulse by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF2C2C2C), Color(0xFF030303)),
                    center = Offset.Unspecified
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.scale(scalePulse)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(140.dp)
            ) {
                // Outer rotating neon tracking frame
                Canvas(modifier = Modifier.fillMaxSize().rotate(orbitAngle)) {
                    drawCircle(
                        color = Color(0xFFFF5722),
                        radius = 160f,
                        style = Stroke(width = 4f, cap = StrokeCap.Round)
                    )
                    // Core satellite charging node represented
                    drawCircle(
                        color = Color(0xFF00E5FF),
                        radius = 12f,
                        center = Offset(160f + 160f * cos(0f), 160f + 160f * sin(0f))
                    )
                }
                
                // Static high contrast core sports shield
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .background(Color(0xFFFF5722), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.OfflineBolt,
                        contentDescription = "Logo Bolt",
                        tint = Color.White,
                        modifier = Modifier.size(54.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
            Text(
                text = "FitRoz",
                color = Color.White,
                fontSize = 42.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.SansSerif,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "EVERYDAY STRENGTH & LIFESTYLE",
                color = Color(0xFF00E5FF),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }
    }
}

@Composable
fun DashboardScreen(viewModel: FitViewModel, onNavigateToTab: (String) -> Unit) {
    val lang = viewModel.selectedLanguage
    val streak by viewModel.streakCount.collectAsStateWithLifecycle()
    val longestStreak by viewModel.longestStreakCount.collectAsStateWithLifecycle()
    val waterCount by viewModel.todayWaterGlasses.collectAsStateWithLifecycle()
    val habitsList by viewModel.todayHabits.collectAsStateWithLifecycle()
    val activeChallengeOpt by viewModel.activeChallenge.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App header mimicking modern Bento page title
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .border(2.dp, Color.White, RoundedCornerShape(2.dp))
                                .rotate(45f)
                        )
                    }
                    Column {
                        Text(
                            text = "FitRoz",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = (-0.5).sp,
                            color = if (viewModel.isDarkMode) Color.White else Color(0xFF1E3A8A)
                        )
                        Text(
                            text = Loc.get(lang, "app_tagline"),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    }
                }
                
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(MaterialTheme.colorScheme.surface, CircleShape)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                            .clickable { onNavigateToTab("settings") },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = lang.uppercase(Locale.getDefault()),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(MaterialTheme.colorScheme.surface, CircleShape)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
                            .clickable { viewModel.toggleTheme() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (viewModel.isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Theme",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Large Hero: Active Session Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("welcome_jumbotron"),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(100.dp))
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "Morning Routine",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Text(
                            text = "8:30 AM",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Bodyweight Flow",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 28.sp
                    )
                    Text(
                        text = "Warm-up + 12 Exercises • 25m",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = { onNavigateToTab("workouts") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text("Start Workout", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }

        // Row of two bento columns: Streak & Habits
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Streak / Challenge (col-span-1)
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.85f),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(Color(0xFFF97316), CircleShape)
                            )
                            Text(
                                text = "FITROZ STREAK",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                letterSpacing = 0.5.sp
                            )
                        }
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = streak.toString(),
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.primary,
                                    lineHeight = 32.sp
                                )
                                Text(
                                    text = "Current",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = longestStreak.toString(),
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFF97316),
                                    lineHeight = 32.sp
                                )
                                Text(
                                    text = "Longest Record",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                        }

                        val currentChal = activeChallengeOpt
                        val duration = currentChal?.durationDays ?: 30
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    if (viewModel.isDarkMode) Color(0xFF45220A) else Color(0xFFFFF7ED),
                                    RoundedCornerShape(16.dp)
                                )
                                .border(1.dp, Color(0xFFFED7AA).copy(alpha = 0.4f), RoundedCornerShape(16.dp))
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (currentChal != null) "${currentChal.challengeType} Active" else "Challenge Mode",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC2410C)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = (streak.toFloat() / duration.toFloat()).coerceIn(0f, 1f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(CircleShape),
                                color = Color(0xFFF97316),
                                trackColor = Color(0xFFFFEDD5)
                            )
                        }
                    }
                }

                // Daily Habits Checklist (col-span-1)
                val emBg = if (viewModel.isDarkMode) Color(0xFF064E3B) else Color(0xFFECFDF5)
                val emText = if (viewModel.isDarkMode) Color(0xFFECFDF5) else Color(0xFF065F46)
                val emAccent = if (viewModel.isDarkMode) Color(0xFF34D399) else Color(0xFF10B981)
                val habitsTodayCount = habitsList.filter { it.completed }.size
                val habitsTotalCount = habitsList.size

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.85f),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = emBg),
                    border = BorderStroke(1.dp, emAccent.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable { onNavigateToTab("habits") }
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "DAILY HABITS",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = emAccent,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = "$habitsTodayCount/$habitsTotalCount",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = emText
                            )
                        }

                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.weight(1f).padding(vertical = 8.dp)
                        ) {
                            habitsList.take(2).forEach { hab ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(14.dp)
                                            .background(
                                                if (hab.completed) emAccent else Color.Transparent,
                                                RoundedCornerShape(4.dp)
                                            )
                                            .border(1.5.dp, emAccent, RoundedCornerShape(4.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (hab.completed) {
                                            Text("✓", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                    Text(
                                        text = hab.habitName,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = emText.copy(alpha = 0.85f),
                                        maxLines = 1
                                    )
                                }
                            }
                        }

                        Text(
                            text = "+ View Weekly Log",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = emText
                        )
                    }
                }
            }
        }

        // Row of two bento columns: Hydration & Weekly Effort
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Hydration Tracker (col-span-1)
                val hydroBg = if (viewModel.isDarkMode) Color(0xFF1E1B4B) else Color(0xFFEEF2FF)
                val hydroText = if (viewModel.isDarkMode) Color(0xFFEFF6FF) else Color(0xFF312E81)
                val hydroAccent = if (viewModel.isDarkMode) Color(0xFF6366F1) else Color(0xFF4F46E5)

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.85f)
                        .testTag("hydration_card"),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = hydroBg),
                    border = BorderStroke(1.dp, hydroAccent.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "HYDRATION",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = hydroAccent,
                                letterSpacing = 0.5.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = waterCount.toString(),
                                    fontSize = 38.sp,
                                    fontWeight = FontWeight.Black,
                                    color = hydroText,
                                    lineHeight = 38.sp
                                )
                                Text(
                                    text = "/8",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = hydroText.copy(alpha = 0.4f),
                                    modifier = Modifier.padding(bottom = 4.dp, start = 2.dp)
                                )
                            }
                            Text(
                                text = "Glasses logged",
                                fontSize = 11.sp,
                                color = hydroText.copy(alpha = 0.7f)
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { viewModel.decrementWater() },
                                modifier = Modifier
                                    .background(hydroText.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                    .size(36.dp)
                            ) {
                                Text("-", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = hydroText)
                            }

                            IconButton(
                                onClick = { viewModel.incrementWater() },
                                modifier = Modifier
                                    .background(hydroAccent, RoundedCornerShape(12.dp))
                                    .size(36.dp)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = "Add Water", tint = Color.White, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }

                // Weekly Effort Progress Mini Graph (col-span-1)
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.85f),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "WEEKLY EFFORT",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            letterSpacing = 0.5.sp
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(vertical = 12.dp, horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            val barHeights = listOf(0.4f, 0.6f, 0.3f, 0.9f, 0.5f, 0.45f)
                            barHeights.forEachIndexed { i, factor ->
                                val barColor = if (i == 3) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight(factor)
                                        .padding(horizontal = 2.dp)
                                        .background(barColor, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                )
                            }
                        }

                        Text(
                            text = "+14% from last week",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // Challenge Engine expandable detail card at the bottom
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = Loc.get(lang, "challenges"),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    if (activeChallengeOpt != null) {
                        val chal = activeChallengeOpt!!
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    MaterialTheme.colorScheme.surfaceVariant,
                                    RoundedCornerShape(16.dp)
                                )
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "🏆 Mode: ${chal.challengeType} Challenge",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Text(
                                text = "Started: ${chal.startDate} | Period: ${chal.durationDays} Days",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            
                            // Gamified streak dots
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                for (i in 1..chal.durationDays) {
                                    val isTagged = i <= streak
                                    Box(
                                        modifier = Modifier
                                            .size(24.dp)
                                            .background(
                                                color = if (isTagged) Color(0xFF4CAF50) else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                                                shape = CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = i.toString(),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isTagged) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { viewModel.quitChallenge() },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(Loc.get(lang, "quit_btn"), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    } else {
                        // Show Tier Options
                        Text(
                            text = Loc.get(lang, "no_active_challenge"),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.startChallenge(7, "7-Day") },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                modifier = Modifier.weight(1f).height(40.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("7 Days", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = { viewModel.startChallenge(30, "30-Day") },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                modifier = Modifier.weight(1f).height(40.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("30 Days", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = { viewModel.startChallenge(60, "60-Day") },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                modifier = Modifier.weight(1f).height(40.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("60 Days", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        // Joint custom days
                        var customCountInput by remember { mutableStateOf("90") }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedTextField(
                                value = customCountInput,
                                onValueChange = { customCountInput = it },
                                label = { Text(Loc.get(lang, "custom_challenge"), fontSize = 10.sp) },
                                modifier = Modifier.weight(1f).height(50.dp),
                                singleLine = true,
                                shape = RoundedCornerShape(12.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    val count = customCountInput.toIntOrNull() ?: 15
                                    viewModel.startChallenge(count, "${count}-Day")
                                },
                                modifier = Modifier.height(48.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(Loc.get(lang, "start_custom"), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WorkoutsScreen(viewModel: FitViewModel) {
    val lang = viewModel.selectedLanguage
    var activeSessionTypeInput by remember { mutableStateOf("Morning") } // "Morning" or "Evening"
    
    // Merge custom workout list
    val currentSessionExercises by viewModel.getMergedWorkoutList(activeSessionTypeInput).collectAsStateWithLifecycle(emptyList())

    // State to show custom exercises dialog
    var showCustomExDialog by remember { mutableStateOf(false) }

    // Sub state to display exercise overview list
    var selectedPresetRoutineOverview by remember { mutableStateOf<List<ExercisePreset>?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Toggle buttons to split by time of day
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { activeSessionTypeInput = "Morning" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (activeSessionTypeInput == "Morning") MaterialTheme.colorScheme.primary else Color.Transparent,
                    contentColor = if (activeSessionTypeInput == "Morning") Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.weight(1f).height(44.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Bodyweight (Morning)", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(4.dp))
            Button(
                onClick = { activeSessionTypeInput = "Evening" },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (activeSessionTypeInput == "Evening") MaterialTheme.colorScheme.primary else Color.Transparent,
                    contentColor = if (activeSessionTypeInput == "Evening") Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                ),
                modifier = Modifier.weight(1f).height(44.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Dumbbell (Evening)", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Main overview list or starting trigger
        if (selectedPresetRoutineOverview == null) {
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (activeSessionTypeInput == "Morning") Loc.get(lang, "morning_title") else Loc.get(lang, "evening_title"),
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        IconButton(
                            onClick = { showCustomExDialog = true },
                            modifier = Modifier.background(MaterialTheme.colorScheme.primaryContainer, CircleShape).size(40.dp)
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = "Add custom move", tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                    Text(
                        text = if (activeSessionTypeInput == "Morning") Loc.get(lang, "morning_subtitle") else Loc.get(lang, "evening_subtitle"),
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = Loc.get(lang, "warmup_shared"),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(currentSessionExercises) { ex ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                        RoundedCornerShape(16.dp)
                                    )
                                    .padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(if (ex.isWarmUp) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (lang == "hi") ex.nameHi else if (lang == "hinglish") ex.nameHinglish else ex.nameEn,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = "${ex.sets} Sets | " + if (lang == "hi") ex.repsHi else if (lang == "hinglish") ex.repsHinglish else ex.repsEn,
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { selectedPresetRoutineOverview = currentSessionExercises },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("start_workout_preview_btn"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Text(Loc.get(lang, "start_button").uppercase(), fontWeight = FontWeight.Black)
                    }
                }
            }
        } else {
            // Display COMPREHENSIVE OVERVIEW LIST before actual countdown begins!
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
            ) {
                Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Workout Overview Guide",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        IconButton(onClick = { selectedPresetRoutineOverview = null }) {
                            Icon(Icons.Filled.Close, contentDescription = "close")
                        }
                    }
                    Text(
                        text = "Warmup + Core sets are fully configured. Review the lists, keep your weights nearby and tap Start.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    val overviewList = selectedPresetRoutineOverview ?: emptyList()
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(overviewList) { ex ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (lang == "hi") ex.nameHi else if (lang == "hinglish") ex.nameHinglish else ex.nameEn,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                        Text(
                                            text = "Kaise karein: " + if (lang == "hi") ex.focusHi else if (lang == "hinglish") ex.focusHinglish else ex.focusEn,
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (lang == "hi") ex.repsHi else if (lang == "hinglish") ex.repsHinglish else ex.repsEn,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = {
                            val activeOverview = selectedPresetRoutineOverview
                            if (activeOverview != null) {
                                viewModel.initiateWorkout(activeOverview, activeSessionTypeInput)
                            }
                            selectedPresetRoutineOverview = null // Reset
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("compt_workout_action_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("START SESSION 🔥", fontWeight = FontWeight.Black, fontSize = 16.sp)
                    }
                }
            }
        }
    }

    // Custom Exercise Builder Dialog
    if (showCustomExDialog) {
        var newExName by remember { mutableStateOf("") }
        var newExSets by remember { mutableStateOf("3") }
        var newExReps by remember { mutableStateOf("12 Reps") }
        var newExFocus by remember { mutableStateOf("") }

        Dialog(onDismissRequest = { showCustomExDialog = false }) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.padding(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
                    Text(
                        text = Loc.get(lang, "custom_ex_title"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = newExName,
                        onValueChange = { newExName = it },
                        label = { Text(Loc.get(lang, "field_name")) },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = newExSets,
                            onValueChange = { newExSets = it },
                            label = { Text(Loc.get(lang, "field_sets")) },
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        OutlinedTextField(
                            value = newExReps,
                            onValueChange = { newExReps = it },
                            label = { Text(Loc.get(lang, "field_reps")) },
                            modifier = Modifier.weight(2f)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = newExFocus,
                        onValueChange = { newExFocus = it },
                        label = { Text(Loc.get(lang, "field_focus")) },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { showCustomExDialog = false }) {
                            Text("Cancel")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                if (newExName.isNotBlank()) {
                                    viewModel.addCustomExercise(
                                        name = newExName,
                                        sets = newExSets.toIntOrNull() ?: 3,
                                        reps = newExReps,
                                        focus = newExFocus,
                                        routineType = activeSessionTypeInput
                                    )
                                    showCustomExDialog = false
                                }
                            }
                        ) {
                            Text(Loc.get(lang, "add_button"))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HabitsScreen(viewModel: FitViewModel) {
    val lang = viewModel.selectedLanguage
    val habitsList by viewModel.todayHabits.collectAsStateWithLifecycle(emptyList())
    var viewModeToggle by remember { mutableStateOf("daily") } // "daily" or "weekly"

    // Fetch previous completion state for the weekly statistics dashboard
    val allCompletions by viewModel.allHabitCompletions.collectAsStateWithLifecycle(emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = Loc.get(lang, "habits_title"),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = Loc.get(lang, "habits_subtitle"),
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Daily / Weekly Switch Tab
        TabRow(
            selectedTabIndex = if (viewModeToggle == "daily") 0 else 1,
            modifier = Modifier.clip(RoundedCornerShape(10.dp))
        ) {
            Tab(
                selected = viewModeToggle == "daily",
                onClick = { viewModeToggle = "daily" },
                text = { Text(Loc.get(lang, "view_daily"), fontWeight = FontWeight.Bold, fontSize = 12.sp) }
            )
            Tab(
                selected = viewModeToggle == "weekly",
                onClick = { viewModeToggle = "weekly" },
                text = { Text(Loc.get(lang, "view_weekly"), fontWeight = FontWeight.Bold, fontSize = 12.sp) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModeToggle == "daily") {
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                LazyColumn(
                    modifier = Modifier.padding(12.dp).fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(habitsList) { habit ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    if (habit.completed) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                    RoundedCornerShape(16.dp)
                                )
                                .clickable {
                                    viewModel.toggleHabit(habit.habitName, !habit.completed)
                                }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = habit.completed,
                                onCheckedChange = { done ->
                                    viewModel.toggleHabit(habit.habitName, done ?: false)
                                },
                                modifier = Modifier.testTag("habit_check_${habit.habitName.take(5)}")
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = habit.habitName,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (habit.completed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        } else {
            // Weekly grid summary overview representing historical habit checkpoints
            Card(
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp).fillMaxSize()) {
                    Text(
                        text = "Historical Completion Log (Past 7 Days)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                    val cal = Calendar.getInstance()
                    
                    val pastDates = (0..6).map { offset ->
                        val tempCal = cal.clone() as Calendar
                        tempCal.add(Calendar.DAY_OF_YEAR, -offset)
                        sdf.format(tempCal.time)
                    }

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(pastDates) { dateString ->
                            val completionsForDay = allCompletions.filter { it.date == dateString && it.completed }
                            
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = dateString,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        text = "${completionsForDay.size} of 6 Habits Completed",
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                                    )
                                }
                                
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    for (i in 1..6) {
                                        val isDone = i <= completionsForDay.size
                                        Box(
                                            modifier = Modifier
                                                .size(16.dp)
                                                .background(
                                                    if (isDone) Color(0xFF4CAF50) else Color.LightGray.copy(alpha = 0.5f),
                                                    CircleShape
                                                )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NutritionScreen(viewModel: FitViewModel) {
    val lang = viewModel.selectedLanguage
    val calorieLogs by viewModel.todayCalorieLogs.collectAsStateWithLifecycle(initialValue = emptyList())
    val totalCalories = calorieLogs.sumOf { it.calories }
    val totalProtein = calorieLogs.sumOf { it.proteinGrams }
    val dailyCalorieLimit = viewModel.dailyCalorieLimit

    // Dialog state
    var showLimitDialog by remember { mutableStateOf(false) }
    var limitInput by remember { mutableStateOf(dailyCalorieLimit.toString()) }

    var showManualLogDialog by remember { mutableStateOf(false) }
    var manualFoodName by remember { mutableStateOf("") }
    var manualCalories by remember { mutableStateOf("") }
    var manualProtein by remember { mutableStateOf("") }

    // AI Scanner simulation state
    var showAiScanner by remember { mutableStateOf(false) }
    var selectedFoodSim by remember { mutableStateOf("Mix Veg Paneer chilla") }
    val foodSimulations = listOf(
        "Mix Veg Paneer chilla" toPair (280 to 18),
        "Oats Almond Daliya Bowl" toPair (320 to 12),
        "Paneer stuffed Roti" toPair (350 to 22),
        "Plain Roti, Moong Dal & Salad" toPair (410 to 16),
        "150g Pan-seared Herbs Paneer" toPair (295 to 24),
        "Boiled Kala Chana Chaat" toPair (240 to 14)
    )

    var isScanningMode by remember { mutableStateOf(false) }
    var scanningStatusText by remember { mutableStateOf("Preparing Camera...") }
    var showResultPane by remember { mutableStateOf(false) }
    var resultFoodName by remember { mutableStateOf("") }
    var resultCal by remember { mutableStateOf(0) }
    var resultProt by remember { mutableStateOf(0) }
    var resultExp by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- BENTO ROW 1: CALORIE GOAL & PROGRESS DISPLAY ---
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("calorie_dashboard_card"),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "TODAY'S CALORIE RADAR",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 0.8.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = "$totalCalories",
                                    fontSize = 42.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = " / $dailyCalorieLimit kcal",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                                    modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
                                )
                            }
                            Text(
                                text = "Calories Logged",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }

                        // Circular indicator or simple status box
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(64.dp)
                                .background(
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                                    CircleShape
                                )
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = "Flame",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Progress indicators
                    val progressRatio = if (dailyCalorieLimit > 0) totalCalories.toFloat() / dailyCalorieLimit else 0f
                    val progressColor = if (progressRatio > 1.0f) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
                    
                    LinearProgressIndicator(
                        progress = progressRatio.coerceAtMost(1f),
                        color = progressColor,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "PROTEIN TARGET",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                            Text(
                                text = "$totalProtein / 120 g",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        Text(
                            text = if (totalCalories <= dailyCalorieLimit) {
                                "${dailyCalorieLimit - totalCalories} kcal left"
                            } else {
                                "Over by ${totalCalories - dailyCalorieLimit} kcal! ⚠️"
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (totalCalories <= dailyCalorieLimit) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }

        // --- BENTO ROW 2: ACTION PILLS ---
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // AI CAMERA SCANNER pill
                Card(
                    modifier = Modifier
                        .weight(1.3f)
                        .testTag("ai_camera_trigger_card")
                        .clickable { showAiScanner = true },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF673AB7) // Indigo-Purple accent
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CameraEnhance,
                            contentDescription = "Camera Icon",
                            tint = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "AI CAMERA SCAN 📸",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = "Click to scan food logs",
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }

                // MANUAL AND TARGET SETTINGS stacked vertically
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showManualLogDialog = true },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = "Manual Log",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "Log Meal ✍",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                limitInput = dailyCalorieLimit.toString()
                                showLimitDialog = true
                            },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Set Target",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "Set Target 🎯",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // --- BENTO ROW 3: RECENT INTAKE LOGS ---
        if (calorieLogs.isNotEmpty()) {
            item {
                Text(
                    text = "TODAY'S DIET LOGBOOK",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    letterSpacing = 0.5.sp
                )
            }

            items(calorieLogs) { log ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = log.foodName,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Protein: ${log.proteinGrams}g | Time: " +
                                        SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date(log.timestamp)),
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${log.calories} kcal",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            IconButton(
                                onClick = { viewModel.deleteCalorieLog(log.id) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = "Delete meal log",
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        } else {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No calorie logs submitted today.",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                        Text(
                            text = "Log meals or trigger the AI camera scan to stay accountable!",
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = "DIET ROUTINES & TIPS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                letterSpacing = 0.5.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Daily Meal Window Details from Diet PDF
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Daily Meal Schedule",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    val planItems = listOf(
                        "5:00 AM (Pre-Workout)" to "1 Glass Garm Paani + 5-6 Bheege Badam OR 1 Cup Black Coffee/Tea (Bina chini ke).",
                        "Morning Routine (5:15 - 6:15 AM)" to "MORNING RUNNING & WALKING CARDIO ROUTINE.",
                        "6:45 AM (Post-Workout Breakfast)" to "Option A: 2 Moong dal chilla + 100g low-fat dahi.\nOption B: 1 Paneer Bhurji stuffed roti.\nOption C: Oats/Daliya.",
                        "1:00 PM (Lunch)" to "2 Plain Roti + 1 bowl Dal (Moong/Masoor) + 1 bowl allowed Sabji (Bhindi, Palak, Paneer) + 1 full plate Salad.",
                        "5:00 PM (Pre-Workout)" to "1 Kela (Banana) OR 1 Seb (Apple) OR 1 slice Brown Bread + 1 spoon Peanut Butter.",
                        "6:45 PM (Post-Workout)" to "150g Pan-seared Raw Paneer (with Kali mirch) OR 1 bowl boiled Kale chane.",
                        "8:30 PM (Dinner)" to "1 Plain Roti + 1 bowl Soya chunks sabji/Mix-veg + salad."
                    )

                    planItems.forEach { (time, menu) ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Text(text = time, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                            Text(text = menu, fontSize = 12.sp, modifier = Modifier.padding(top = 2.dp))
                            Divider(modifier = Modifier.padding(top = 8.dp), color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }
        }

        // Skinny-Fat Diet Master Rules (2 Mahine Challenge)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Skinny-Fat Master Rules (2-Month Challenge)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    val rules = listOf(
                        "High Vegetarian Protein" to "Increase Paneer (100g), Milk, Dahi, Daal, Soya chunks daily so we fill thin hands and build major muscle.",
                        "Sugar & Fast Food Total Ban" to "Cold drinks, packaged juice, chips, meetha and deep fried items must be strictly banned. This kills lower belly fat.",
                        "Deep Sleep Priority" to "Sleep 7-8 hours deep nightly. Growth Hormone (HGH) produces maximally while sleeping!"
                    )

                    rules.forEach { (title, detail) ->
                        BulletRule(title = title, detail = detail)
                    }
                }
            }
        }

        // Craving Management Tips
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Craving Management (Bhookh lagne par)",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    val cravingTips = listOf(
                        "Roasted Makhana (Foxnuts)" to "1 small bowl dry-roasted without ghee. You can add a pinch of salt and haldi.",
                        "Bhuna Chana (Roasted Gram)" to "1 handful. High complex fiber triggers brain satiety rapidly.",
                        "Kheera / Kakdi slices" to "Virtually zero calories. Eat plenty with lemon juice and chaat masala."
                    )

                    cravingTips.forEach { (item, advice) ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Text(text = "✓ $item", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text(text = advice, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                        }
                    }
                }
            }
        }
    }

    // --- DIALOGS FOR COMFORTABLE DIET ACTIONS ---
    if (showLimitDialog) {
        AlertDialog(
            onDismissRequest = { showLimitDialog = false },
            title = { Text("Set Daily Calorie Target 🎯") },
            text = {
                Column {
                    Text("Customize your daily calorie intake limit (kcal):", fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = limitInput,
                        onValueChange = { limitInput = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        placeholder = { Text("e.g. 2000") }
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val targetNum = limitInput.toIntOrNull() ?: 2000
                    viewModel.updateCalorieLimit(targetNum)
                    showLimitDialog = false
                }) {
                    Text("Save Limit")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLimitDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showManualLogDialog) {
        AlertDialog(
            onDismissRequest = { showManualLogDialog = false },
            title = { Text("Log Food Intake manually ✍") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = manualFoodName,
                        onValueChange = { manualFoodName = it },
                        label = { Text("Food Item Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = manualCalories,
                        onValueChange = { manualCalories = it },
                        label = { Text("Calories (kcal)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = manualProtein,
                        onValueChange = { manualProtein = it },
                        label = { Text("Protein (grams)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val cal = manualCalories.toIntOrNull() ?: 250
                    val prot = manualProtein.toIntOrNull() ?: 10
                    if (manualFoodName.isNotBlank()) {
                        viewModel.addCalorieLog(manualFoodName, cal, prot)
                    }
                    manualFoodName = ""
                    manualCalories = ""
                    manualProtein = ""
                    showManualLogDialog = false
                }) {
                    Text("Save Intake")
                }
            },
            dismissButton = {
                TextButton(onClick = { showManualLogDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // --- FULL SCREEN AI SCANNER VIEWFINDER OVERLAY ---
    if (showAiScanner) {
        Dialog(onDismissRequest = { showAiScanner = false }) {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 16.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color(30, 30, 40) // Dark Slate visual scanner background
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "FitRoz AI Scanner 📸",
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 16.sp
                            )
                            IconButton(onClick = { showAiScanner = false }) {
                                Icon(Icons.Filled.Close, contentDescription = "Close Viewfinder", tint = Color.LightGray)
                            }
                        }

                        Text(
                            text = "Position your food plate in focus box to calculate and analyze nutrition instantly.",
                            color = Color.LightGray.copy(alpha = 0.7f),
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                        )
                    }

                    if (isScanningMode) {
                        // SCANNING ACTIVE LOADER
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            CircularProgressIndicator(
                                color = Color(0xFFE040FB),
                                strokeWidth = 5.dp,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(
                                text = scanningStatusText,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "Reading ingredients through Gemini REST AI...",
                                color = Color.LightGray.copy(alpha = 0.6f),
                                fontSize = 11.sp,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    } else if (showResultPane) {
                        // SUCCESSFUL ANALYSIS PANE
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Detected",
                                tint = Color(0xFF4CAF50),
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "ANALYSIS COMPLETE ✨",
                                color = Color(0xFF4CAF50),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                text = resultFoodName,
                                color = Color.White,
                                fontWeight = FontWeight.Black,
                                fontSize = 22.sp,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Card(
                                    modifier = Modifier.weight(1f),
                                    colors = CardDefaults.cardColors(containerColor = Color(255, 255, 255, 10)),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text("ENERGY", fontSize = 9.sp, color = Color.LightGray)
                                        Text("$resultCal kcal", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color(0xFFE040FB))
                                    }
                                }

                                Card(
                                    modifier = Modifier.weight(1f),
                                    colors = CardDefaults.cardColors(containerColor = Color(255, 255, 255, 10)),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text("PROTEIN", fontSize = 9.sp, color = Color.LightGray)
                                        Text("$resultProt grams", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color(0xFF03A9F4))
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = resultExp,
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp)
                            )
                        }

                        Button(
                            onClick = {
                                viewModel.addCalorieLog(resultFoodName, resultCal, resultProt)
                                showAiScanner = false
                                showResultPane = false
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                        ) {
                            Text("ADD TO DIET LOGBOOK", fontWeight = FontWeight.ExtraBold, color = Color.White)
                        }
                    } else {
                        // VIEW FINDER VIEWMINIPULATOR
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            // High Contrast simulated focusing square
                            Box(
                                modifier = Modifier
                                    .size(200.dp)
                                    .border(BorderStroke(3.dp, Color(0xFFE100FF)), RoundedCornerShape(16.dp))
                                    .padding(4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Filled.Fastfood,
                                        contentDescription = "Food simulation",
                                        tint = Color(0xFF03A9F4),
                                        modifier = Modifier.size(64.dp)
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = "AIM BOX",
                                        color = Color(0xFFE100FF),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            Text(
                                text = "SELECT DELICIOUS FOOD TO SENSE:",
                                color = Color.LightGray,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            // Interactive selection of simulated items
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp)
                                    .background(Color(255, 255, 255, 10), RoundedCornerShape(14.dp))
                                    .clickable {
                                        // Simple cyclic toggle for mock plate aiming
                                        val cIndex = foodSimulations.indexOfFirst { it.first == selectedFoodSim }
                                        val nIndex = (cIndex + 1) % foodSimulations.size
                                        selectedFoodSim = foodSimulations[nIndex].first
                                    }
                                    .padding(vertical = 12.dp, horizontal = 16.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = selectedFoodSim,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = "Tap to toggle 🔄",
                                        color = Color(0xFFE040FB),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = {
                                isScanningMode = true
                                scanningStatusText = "Opening Lens & Snapping..."
                                val activeTarget = selectedFoodSim

                                // Generate a genuine physical bitmap dynamically to feed into the API
                                val width = 120
                                val height = 120
                                val conf = android.graphics.Bitmap.Config.ARGB_8888
                                val mockBitmapByDraw = android.graphics.Bitmap.createBitmap(width, height, conf)
                                val canvas = android.graphics.Canvas(mockBitmapByDraw)
                                val paint = android.graphics.Paint()
                                paint.color = android.graphics.Color.GREEN
                                canvas.drawCircle(60f, 60f, 40f, paint)

                                viewModel.analyzeFoodImage(mockBitmapByDraw) { valName, valCals, valProt, valExplain ->
                                    resultFoodName = valName
                                    resultCal = valCals
                                    resultProt = valProt
                                    resultExp = valExplain
                                    isScanningMode = false
                                    showResultPane = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE040FB))
                        ) {
                            Text("SNAP PHOTO & RUN AI 📸", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

// Simple custom pair infix helper for easy mapping in code
infix fun <A, B> A.toPair(that: B): Pair<A, B> = Pair(this, that)

@Composable
fun BulletRule(title: String, detail: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Row(verticalAlignment = Alignment.Top) {
            Text(text = "• ", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
        Text(
            text = detail,
            fontSize = 11.sp,
            modifier = Modifier.padding(start = 12.dp),
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
        )
    }
}

@Composable
fun SettingsScreen(viewModel: FitViewModel) {
    val lang = viewModel.selectedLanguage

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = Loc.get(lang, "settings"),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        // Custom Visual theme toggle
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = Loc.get(lang, "dark_mode"), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(text = "Toggle active visual theme preference.", fontSize = 11.sp, color = Color.Gray)
                }
                Switch(
                    checked = viewModel.isDarkMode,
                    onCheckedChange = { viewModel.toggleTheme() },
                    modifier = Modifier.testTag("theme_switch")
                )
            }
        }

        // Multi-Language selection dashboard
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = Loc.get(lang, "language_selection"), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val langsList = listOf("en" to "English", "hi" to "हिन्दी", "hinglish" to "Hinglish")
                    langsList.forEach { (code, label) ->
                        Button(
                            onClick = { viewModel.changeLanguage(code) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (viewModel.selectedLanguage == code) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = if (viewModel.selectedLanguage == code) Color.White else MaterialTheme.colorScheme.onSurface
                            ),
                            modifier = Modifier.weight(1f).height(42.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Workout Settings adjustments (Voice ON/OFF, duration targets)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Workout Configs", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = Loc.get(lang, "voice_enabled"), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(text = "Speak targets and countdown signals.", fontSize = 11.sp, color = Color.Gray)
                    }
                    Checkbox(
                        checked = viewModel.isVoiceCoachEnabled,
                        onCheckedChange = { done ->
                            viewModel.updateWorkoutSettings(viewModel.workoutCountdownDuration, viewModel.workoutRestDuration, done ?: true)
                        }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                var localCountdown by remember { mutableStateOf(viewModel.workoutCountdownDuration.toString()) }
                var localRest by remember { mutableStateOf(viewModel.workoutRestDuration.toString()) }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = localCountdown,
                        onValueChange = { localCountdown = it },
                        label = { Text("Exercise (Secs)", fontSize = 10.sp) },
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = localRest,
                        onValueChange = { localRest = it },
                        label = { Text("Rest (Secs)", fontSize = 10.sp) },
                        modifier = Modifier.weight(1f)
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        val count = localCountdown.toIntOrNull() ?: 30
                        val rest = localRest.toIntOrNull() ?: 15
                        viewModel.updateWorkoutSettings(count, rest, viewModel.isVoiceCoachEnabled)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Apply Workout Configs", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun ActiveWorkoutOverlay(viewModel: FitViewModel) {
    val lang = viewModel.selectedLanguage
    val currentEx = viewModel.currentWorkout.getOrNull(viewModel.currentExerciseIndex)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .clickable(enabled = false) {} // block under clicks
    ) {
        if (currentEx != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header progress
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { viewModel.quitWorkout() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "quit", tint = MaterialTheme.colorScheme.onBackground)
                    }
                    Text(
                        text = "FitRoz Workout session in progress",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "${viewModel.currentExerciseIndex + 1} / ${viewModel.currentWorkout.size}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // High fidelity interactive 3D cartoon simulator container
                WorkoutAnimation(animationType = if (viewModel.isRestPeriod) "BREATHING" else currentEx.animationType)

                Spacer(modifier = Modifier.height(14.dp))

                // Exercise specs card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (viewModel.isRestPeriod) "TAKE REST" else (if (lang == "hi") currentEx.nameHi else if (lang == "hinglish") currentEx.nameHinglish else currentEx.nameEn),
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp,
                            color = if (viewModel.isRestPeriod) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (viewModel.isRestPeriod) "Prepare for: " + if(lang == "hi") viewModel.currentWorkout.getOrNull(viewModel.currentExerciseIndex+1)?.nameHi ?: "" else viewModel.currentWorkout.getOrNull(viewModel.currentExerciseIndex+1)?.nameEn ?: ""
                                   else ("Sets: ${currentEx.sets} | Target: " + if(lang == "hi") currentEx.repsHi else if(lang == "hinglish") currentEx.repsHinglish else currentEx.repsEn),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Large digital Countdown Timer
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (viewModel.isRestPeriod) Loc.get(lang, "rest_time") else "SEC REMAINING",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = viewModel.timerRemainingSeconds.toString(),
                        fontSize = 62.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Rest Tips or Coach feedback message
                Text(
                    text = if (viewModel.isRestPeriod) "Inhale deeply, relax and prepare the body."
                           else ("Kaise karein: " + if(lang == "hi") currentEx.focusHi else if(lang == "hinglish") currentEx.focusHinglish else currentEx.focusEn),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    modifier = Modifier.padding(horizontal = 10.dp)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Controller panel
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { viewModel.quitWorkout() },
                        modifier = Modifier.background(MaterialTheme.colorScheme.error.copy(alpha = 0.15f), CircleShape).size(52.dp)
                    ) {
                        Icon(Icons.Filled.Stop, contentDescription = "stop", tint = MaterialTheme.colorScheme.error)
                    }

                    IconButton(
                        onClick = { viewModel.toggleTimerPausePlay() },
                        modifier = Modifier.background(MaterialTheme.colorScheme.primary, CircleShape).size(64.dp)
                    ) {
                        Icon(
                            imageVector = if (viewModel.isTimerPaused) Icons.Filled.PlayArrow else Icons.Filled.Pause,
                            contentDescription = "pause play",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    IconButton(
                        onClick = { viewModel.skipExercise() },
                        modifier = Modifier.background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f), CircleShape).size(52.dp)
                    ) {
                        Icon(Icons.Filled.SkipNext, contentDescription = "skip", tint = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
        }
    }
}
