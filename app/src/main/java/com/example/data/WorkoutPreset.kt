package com.example.data

data class ExercisePreset(
    val nameEn: String,
    val nameHi: String,
    val nameHinglish: String,
    val sets: Int,
    val repsEn: String,
    val repsHi: String,
    val repsHinglish: String,
    val focusEn: String,
    val focusHi: String,
    val focusHinglish: String,
    val benefitsEn: String,
    val benefitsHi: String,
    val benefitsHinglish: String,
    val isWarmUp: Boolean = false,
    val animationType: String // "SQUATS", "FIRE_HYDRANTS", "PUSH_UPS", "BRIDGES", "PLANK", "LEG_RAISES", "BICYCLE_CRUNCHES", "STRETCH", "PRESS", "CURLS", "JUMPING_JACKS", "JOGGING", "BREATHING"
)

object WorkoutPreset {
    
    // Shared Warm-up Exercises (from both PDFs)
    val morningWarmUps = listOf(
        ExercisePreset(
            nameEn = "Jumping Jacks",
            nameHi = "जंपिंग जैक",
            nameHinglish = "Jumping Jacks",
            sets = 2,
            repsEn = "45 Seconds",
            repsHi = "45 सेकंड",
            repsHinglish = "45 Seconds",
            focusEn = "Jump while raising hands and spreading feet.",
            focusHi = "एक जगह खड़े होकर जम्प करते हुए हाथ और पैर खोलें।",
            focusHinglish = "Ek jagah khade hokar jump karte hue haath aur pair kholne hain.",
            benefitsEn = "Boosts blood circulation across full body.",
            benefitsHi = "पूरे शरीर में ब्लड सर्कुलेशन को तेज करता है।",
            benefitsHinglish = "Poori body mein blood circulation ko tez karta hai.",
            isWarmUp = true,
            animationType = "JUMPING_JACKS"
        ),
        ExercisePreset(
            nameEn = "Spot Jogging",
            nameHi = "स्पॉट जॉगिंग",
            nameHinglish = "Spot Jogging",
            sets = 1,
            repsEn = "1 to 2 Minutes",
            repsHi = "1 से 2 मिनट",
            repsHinglish = "1 se 2 Minute",
            focusEn = "Jog in one single place comfortably.",
            focusHi = "बिना बाहर जाए घर पर ही एक जगह खड़े होकर जॉगिंग करें।",
            focusHinglish = "Ghar par hi ek jagah khade hokar jogging karein.",
            benefitsEn = "Activates legal muscles and prevents injuries.",
            benefitsHi = "मसल्स को एक्टिवेट करता है और इंजरी से बचाता है।",
            benefitsHinglish = "Muscles ko activate karta hai aur injury se bachata hai.",
            isWarmUp = true,
            animationType = "JOGGING"
        ),
        ExercisePreset(
            nameEn = "High Knees",
            nameHi = "हाई नीस",
            nameHinglish = "High Knees",
            sets = 2,
            repsEn = "30 Seconds",
            repsHi = "30 सेकंड",
            repsHinglish = "30 Seconds",
            focusEn = "Drive knees up towards stomach level.",
            focusHi = "स्पॉट जॉगिंग की तरह घुटनों को पेट के पास तक ऊपर उठाएं।",
            focusHinglish = "Apne ghutno (knees) ko apne pet ke paas tak upar uthana hai.",
            benefitsEn = "Prepares core and legs for main training.",
            benefitsHi = "लोअर एब्स और पैरों को वर्कआउट के लिए तैयार करता है।",
            benefitsHinglish = "Niche ke pet ke area aur legs ko main workout ke liye tayaar karta hai.",
            isWarmUp = true,
            animationType = "LEG_RAISES"
        ),
        ExercisePreset(
            nameEn = "Arm Circles & Torso Twists",
            nameHi = "आर्म सर्कल्स और शोल्डर टैप्स",
            nameHinglish = "Arm Circles & Torso Twists",
            sets = 1,
            repsEn = "Continuous 1 Minute",
            repsHi = "लगातार 1 मिनट",
            repsHinglish = "Lagatar 1 Minute",
            focusEn = "Rotate arms globally, twist torso left to right.",
            focusHi = "दोनों हाथों को गोल-गोल घुमाएं और कमर को लेफ्ट-राइट ट्विस्ट करें।",
            focusHinglish = "Dono haathon ko gol-gol ghumayein aur apni kamar ko left-right twist karein.",
            benefitsEn = "Releases joints stiffness in arms, shoulders & spine.",
            benefitsHi = "कंधों, बाजुओं और रीढ़ की हड्डी की अकड़न दूर करता है।",
            benefitsHinglish = "Shoulders aur spine ki jaddat (stiffness) ko door karta hai.",
            isWarmUp = true,
            animationType = "JUMPING_JACKS"
        )
    )

    val eveningWarmUps = listOf(
        ExercisePreset(
            nameEn = "Running Jacks / Spot Jogging",
            nameHi = "रनिंग जैक्स / स्पॉट जॉगिंग",
            nameHinglish = "Running Jacks / Spot Jogging",
            sets = 1,
            repsEn = "1 Minute",
            repsHi = "1 मिनट",
            repsHinglish = "1 Minute",
            focusEn = "Maintain light, rhythmic pace to elevate heart rate.",
            focusHi = "दिल की धड़कन बढ़ाने के लिए हल्की, लयबद्ध गति बनाए रखें।",
            focusHinglish = "Light, rhythmic pace to raise heart rate.",
            benefitsEn = "Elevates core temperature.",
            benefitsHi = "शरीर का तापमान बढ़ाता है।",
            benefitsHinglish = "Core temperature raise karta hai.",
            isWarmUp = true,
            animationType = "JOGGING"
        ),
        ExercisePreset(
            nameEn = "Arm Circles & Shoulder Taps",
            nameHi = "आर्म सर्कल्स और शोल्डर टैप्स",
            nameHinglish = "Arm Circles & Shoulder Taps",
            sets = 1,
            repsEn = "1 Minute",
            repsHi = "1 मिनट",
            repsHinglish = "1 Minute",
            focusEn = "Rotate arms in circles and tap opposite shoulders.",
            focusHi = "कंधे के जोड़ों को चिकना करने के लिए हाथ घुमाएं और टैप करें।",
            focusHinglish = "Kंधों के joints ko lubricate karne ke liye arms ghumaein.",
            benefitsEn = "Lubricates shoulder joints.",
            benefitsHi = "कंधों के जोड़ों में मोबिलिटी लाता है।",
            benefitsHinglish = "Shoulder joints ko lubricate karta hai.",
            isWarmUp = true,
            animationType = "JUMPING_JACKS"
        ),
        ExercisePreset(
            nameEn = "High Knees",
            nameHi = "हाई नीस",
            nameHinglish = "High Knees",
            sets = 1,
            repsEn = "1 Minute",
            repsHi = "1 मिनट",
            repsHinglish = "1 Minute",
            focusEn = "Bring knees to hip level rapidly to activate hip flexors.",
            focusHi = "हिप फ्लेक्सर्स को एक्टिवेट करने के लिए घुटनों को हिप लेवल तक लाएं।",
            focusHinglish = "Knees ko hip level tak rapidly laayein to activate hip flexors.",
            benefitsEn = "Activates lower body structures.",
            benefitsHi = "कमर और पैरों को मजबूत करता है।",
            benefitsHinglish = "Lower body structural activation.",
            isWarmUp = true,
            animationType = "LEG_RAISES"
        ),
        ExercisePreset(
            nameEn = "Torso Twists & Inchworms",
            nameHi = "टॉर्सो ट्विस्ट और इंचवॉर्म",
            nameHinglish = "Torso Twists & Inchworms",
            sets = 1,
            repsEn = "1 Minute",
            repsHi = "1 मिनट",
            repsHinglish = "1 Minute",
            focusEn = "Twist side-to-side then walk hands forward into plank and back.",
            focusHi = "कमर घुमाएं फिर हाथों को आगे बढ़ाकर प्लैंक मुद्रा में आएं।",
            focusHinglish = "Torso twist karein aur inchworm walk karein.",
            benefitsEn = "Stretches hamstrings and activates core muscles.",
            benefitsHi = "पीठ के निचले हिस्से और पैरों की मांसपेशियों को खींचता है।",
            benefitsHinglish = "Core active karein aur hamstring stretch karein.",
            isWarmUp = true,
            animationType = "PLANK"
        ),
        ExercisePreset(
            nameEn = "Skipping Without Rope",
            nameHi = "बिना रस्सी के स्किपिंग",
            nameHinglish = "Skipping Without Rope",
            sets = 1,
            repsEn = "1 Minute",
            repsHi = "1 मिनट",
            repsHinglish = "1 Minute",
            focusEn = "Stay light on balls of feet, rotate wrists continuously.",
            focusHi = "पैरों के पंजों पर हल्के रहें, कलाइयों को लगातार घुमाएं।",
            focusHinglish = "Feet pounches par bounce karein aur wrists rotate karein.",
            benefitsEn = "Simulates running mechanics and promotes ankle strength.",
            benefitsHi = "एंकल को मजबूत करता है और रनिंग मैकेनिक्स को सुधरता है।",
            benefitsHinglish = "Ankles strong karta hai aur metabolic rate boost karta hai.",
            isWarmUp = true,
            animationType = "JUMPING_JACKS"
        )
    )

    // Morning Bodyweight Workout Schedule (Monday to Saturday) - Monday-Saturday are same
    val morningBodyweightRoutine = listOf(
        ExercisePreset(
            nameEn = "Normal Squats (Uthak-Baithak)",
            nameHi = "सामान्य स्क्वैट्स (उठक-बैठक)",
            nameHinglish = "Normal Squats (Uthak-Baithak)",
            sets = 3,
            repsEn = "15 Reps (45s Rest)",
            repsHi = "15 रेप्स (45 सेकंड आराम)",
            repsHinglish = "15 Repetitions (45s Rest)",
            focusEn = "Perform standard squats maintaining complete body balance.",
            focusHi = "नॉर्मल उठक-बैठक लगाएं, बॉडी बैलेंस सही रखते हुए।",
            focusHinglish = "Normal uthak-baithak lagani hai properly body balance rakhte hue.",
            benefitsEn = "Builds strong leg muscles and boosts fat metabolism.",
            benefitsHi = "पैरों को मजबूत बनाता है और शरीर का फैट बर्न बढ़ाता है।",
            benefitsHinglish = "Pairon ko majboot banata hai aur body ka fat metabolism badhata hai.",
            animationType = "SQUATS"
        ),
        ExercisePreset(
            nameEn = "Fire Hydrants",
            nameHi = "फायर हाइड्रेंट्स",
            nameHinglish = "Fire Hydrants",
            sets = 3,
            repsEn = "15 Reps (Each Side)",
            repsHi = "15 रेप्स (दोनों तरफ)",
            repsHinglish = "15 Reps (Each Side)",
            focusEn = "Tabletop setup. Raise one leg sideways without rotating pelvis.",
            focusHi = "हाथ-घुटने जमीन पर रखकर, बिना कमर घुमाए एक पैर साइड में उठाएं।",
            focusHinglish = "Tabletop setup me bina peeth ghumaye ek pair side me uthayein.",
            benefitsEn = "Tones lateral glutes and tightens outer hip fat layers.",
            benefitsHi = "हिप्स और जांघों के साइड फैट को कम करने में सबसे बढ़िया है।",
            benefitsHinglish = "Yeh lateral glutes aur outer hip muscles tight karne ke liye best hai.",
            animationType = "FIRE_HYDRANTS"
        ),
        ExercisePreset(
            nameEn = "Push-ups (Knee/Regular)",
            nameHi = "पुश-अप्स (घुटने/सामान्य)",
            nameHinglish = "Knee/Regular Push-ups",
            sets = 3,
            repsEn = "10 Reps",
            repsHi = "10 रेप्स",
            repsHinglish = "10 Reps",
            focusEn = "Keep core tight. Push body up under strict control.",
            focusHi = "अपनी क्षमता अनुसार घुटने टेककर या नॉर्मल पुश-अप्स कंट्रोल के साथ लगाएं।",
            focusHinglish = "Apni capability ke hisab se knee ya normal pushups lagayein.",
            benefitsEn = "Broadens shoulders, arms, and chest, correcting weakness.",
            benefitsHi = "कंधों, बाजुओं और छाती को चौड़ा और मजबूत करता है।",
            benefitsHinglish = "Bazuon, chest aur shoulders ko broad karta hai, weakness door hoti hai.",
            animationType = "PUSH_UPS"
        ),
        ExercisePreset(
            nameEn = "Bodyweight Glute Bridges",
            nameHi = "ग्लूट ब्रिजेस",
            nameHinglish = "Bodyweight Glute Bridges",
            sets = 3,
            repsEn = "15 Reps",
            repsHi = "15 रेप्स",
            repsHinglish = "15 Reps",
            focusEn = "Lie on back. Raise hips until knees, hips and shoulders align.",
            focusHi = "पीठ के बल लेटें, पैर जमीन पर रखें और हिप्स को ऊपर उठाकर ग्लूट स्क्वीज करें।",
            focusHinglish = "Peeth ke bal letkar pair zameen par rakhein aur hips upar uthayein.",
            benefitsEn = "Strengthens posterior chain and improves lower posture.",
            benefitsHi = "पीठ के निचले हिस्से और हिप्स को शेप देता है, पोस्चर सुधरता है।",
            benefitsHinglish = "Hips ke pichle hisse (posterior chain) ko shape aur posture deta hai.",
            animationType = "BRIDGES"
        ),
        ExercisePreset(
            nameEn = "Forearm Plank",
            nameHi = "फोरआर्म प्लैंक",
            nameHinglish = "Forearm Plank",
            sets = 3,
            repsEn = "30 to 45 Seconds Hold",
            repsHi = "30 से 45 सेकंड होल्ड",
            repsHinglish = "30 se 45 Seconds Hold",
            focusEn = "Keep back perfectly straight, hold position without sagging.",
            focusHi = "अपनी पीठ बिल्कुल सीधी रखकर प्लैंक पोजीशन होल्ड करें।",
            focusHinglish = "Apni back bilkul straight rakh kar position ko hold karein.",
            benefitsEn = "Tightens abdominal muscles and shapes abs.",
            benefitsHi = "पेट की लटकी मांसपेशियों को अंदर खींचकर सििक्स पैक शेप देता है।",
            benefitsHinglish = "Pet ki dheeli muscles ko tight karke abs ko solid shape deta hai.",
            animationType = "PLANK"
        ),
        ExercisePreset(
            nameEn = "Leg Raises",
            nameHi = "लेग रेसेस",
            nameHinglish = "Leg Raises",
            sets = 3,
            repsEn = "12 to 15 Reps",
            repsHi = "12 से 15 रेप्स",
            repsHinglish = "12 to 15 Reps",
            focusEn = "Raise legs to 90 degrees, lower slowly under control.",
            focusHi = "पीठ के बल लेटकर पैरों को 90 डिग्री तक उठाएं, धीरे से नीचे लाएं।",
            focusHinglish = "Peeth ke bal letkar pairon ko 90 degree uthein aur dheere se neeche layein.",
            benefitsEn = "Targeting lower belly stubborn fat.",
            benefitsHi = "पेट के निचले हिस्से का मोटापा कम करने में सबसे असरदार।",
            benefitsHinglish = "Niche ke pet ka nikalta motapan kam karne ke liye sabse best hai.",
            animationType = "LEG_RAISES"
        ),
        ExercisePreset(
            nameEn = "Bicycle Crunches",
            nameHi = "बायसिकल क्रंचेस",
            nameHinglish = "Bicycle Crunches",
            sets = 3,
            repsEn = "15 to 20 Reps",
            repsHi = "15 से 20 रेप्स",
            repsHinglish = "15 to 20 Reps",
            focusEn = "Perform cyclic pedaling while raising upper body to touch elbow to knee.",
            focusHi = "पीठ के बल लेटकर साइकिल चलाने के साथ गर्दन और कोहनी को विपरीत घुटने से छुएं।",
            focusHinglish = "Bicycle pedaling motions keep core fully active.",
            benefitsEn = "Carves abdominal aesthetics and obliques.",
            benefitsHi = "पेट के किनारों की फालतू चर्बी को ख़त्म करके सुडौल बनाता है।",
            benefitsHinglish = "Body fat loss and beautiful obliques curvature.",
            animationType = "BICYCLE_CRUNCHES"
        )
    )

    // Evening Dumbbell Workout Schedule split by Day of Week
    val eveningDumbbellRoutines = mapOf(
        "Monday" to listOf(
            ExercisePreset("Dumbbell Floor Press", "डंबल फ्लोर प्रेस", "Dumbbell Floor Press", 3, "10-12 Reps", "10-12 रेप्स", "10-12 Reps", "Tuck elbows slightly, squeeze chest. Use 4kg total.", "कोहनी थोड़ी मोड़ें और छाती पर जोर दें। कुल 4 किलो उपयोग करें।", "Elbows slightly tuck karein, chest squeeze karein. 4kg use karein.", "Chest strengthening and hypertrophy.", "छाती मजबूत और सुगठित करता है।", "Chest strong aur heavy banata hai.", false, "PRESS"),
            ExercisePreset("Dumbbell Chest Flys", "डंबल चेस्ट फ्लाई", "Dumbbell Chest Flys", 3, "12 Reps", "12 रेप्स", "12 Reps", "Lie flat, open arms out in a wide arc, squeeze chest at top.", "सीधे लेटें, हाथों को चौड़े घेरे में खोलें और छाती भींचें।", "Seedhe lay karein, arms open, chest squeeze karein.", "Builds inner chest definition.", "छाती की भीतरी मांसपेशियों को मजबूत करता है और शेप देता है।", "Inner chest strong karke chest definition badhata hai.", false, "PRESS"),
            ExercisePreset("Dumbbell Shoulder Press", "डंबल शोल्डर प्रेस", "Dumbbell Shoulder Press", 3, "10 Reps", "10 रेप्स", "10 Reps", "Press straight up overhead, engage core.", "ऊपर आसमान की तरफ सीधे धकेलें, पेट टाइट रखें।", "Sydhe overhead press karein, core tight rakhein.", "Builds rounded, athletic shoulders.", "कंधों को गोल और आकर्षक बनाता है।", "Shoulders ko solid shape deta hai.", false, "PRESS"),
            ExercisePreset("Bicep Curls", "बाइसेप कर्ल्स", "Bicep Curls", 3, "12 Reps", "12 रेप्स", "12 Reps", "Hold elbows tight, squeeze biceps at top. No swinging.", "कोहनियों को सटाकर रखें, ऊपर की तरफ डम्बल उठाएं, झूलें नहीं।", "No swinging. 2kg dumbbells se biceps ko maximally squeeze karein.", "Builds strong and full upper arm biceps.", "डोलों का आकार और शक्ति बढ़ाता है।", "Biceps muscle badhata hai.", false, "CURLS"),
            ExercisePreset("Overhead Tricep Extension", "ओवरहेड ट्राइसेप एक्सटेंशन", "Overhead Tricep Extension", 3, "12 Reps", "12 रेप्स", "12 Reps", "Keep elbows pointing forward close to head.", "अपनी कोहनियों को सिर के पास सीधे आगे की तरफ रखें।", "Elbows ko heavy swings se bacha kar vertical rakhein.", "Eliminates hanging fat behind arms.", "कंधे के पिछले हिस्से की लटकती चरबी घटाता है।", "Ams ke pichle portion (triceps) ko tight karta hai.", false, "CURLS"),
            ExercisePreset("Dumbbell Wrist Curls", "डंबल रिस्ट कर्ल्स", "Dumbbell Wrist Curls", 3, "15 Reps", "15 रेप्स", "15 Reps", "Rest forearms on thighs, curl wrists up slowly.", "हाथों को जांघों पर टिकाएं और कलाइयों को ऊपर की तरफ मोड़ें।", "Forearms thigh par rest karein, wrist upar curls karein transition control me.", "Strengthens wrist grip and builds forearm size.", "कलाइयों और बाजुओं को मजबूत और सुगठित बनाता है।", "Wrists control badhata hai aur forearms muscles support deta hai.", false, "CURLS"),
            ExercisePreset("Plank Hold", "प्लैंक होल्ड", "Plank Hold", 3, "40 Seconds", "40 सेकंड", "40 Seconds", "Squeeze glutes and keep spine perfectly neutral.", "नितम्बों को भींचें और पीठ बिल्कुल सीधी रखें।", "Glutes tight rakhein, spine perfectly neutral rakhein.", "Tightens core and abdominal belt.", "पेट की अंदरूनी मांसपेशियों को मजबूत करता है।", "Core stability double ho jati hai.", false, "PLANK"),
            ExercisePreset("Bodyweight Fire Hydrants", "फायर हाइड्रेंट्स", "Bodyweight Fire Hydrants", 3, "15 (Each side)", "15 (दोनों तरफ)", "15 (Each side)", "Activate gluteus medius by pushing hips out dynamically.", "घुटनों के बल बिना झुके पैरों को साइड में खोलें।", "Gluteus medius activation; pushes hips dynamic range out.", "Activates hip and glute muscles.", "हिप्स को सुडौल बनाता है।", "Hips ko heavy shape deta hai.", false, "FIRE_HYDRANTS")
        ),
        "Tuesday" to listOf(
            ExercisePreset("Goblet Squats", "गॉब्लेट स्क्वैट्स", "Goblet Squats", 3, "12 Reps", "12 रेप्स", "12 Reps", "Hold dumbbells (4 kg total) tight at chest, sit deep.", "डंबल दोनों हाथों से छाती के पास पकड़ें और नीचे गहरा बैठें।", "Dumbbells ko chest par tightly grip karein aur deep squat karein.", "Strengthens thighs and quadriceps.", "जांघों और पैरों को शक्तिशाली बनाता है।", "Thighs aur legs active heavy squats.", false, "SQUATS"),
            ExercisePreset("Dumbbell Sumo Squats", "डंबल सूमो स्क्वैट्स", "Dumbbell Sumo Squats", 3, "12 Reps", "12 रेप्स", "12 Reps", "Hold dumbbell vertically, wide leg stance, sit deep.", "पैरों को चौड़ा फैलाएं, डंबल बीच में लटकाएं और गहरा बैठें।", "Wide leg setup, dumbbell vertical hold karein aur deep sit karein.", "Shapes glutes and burns inner thigh fat.", "जांघों और हिप्स को सुडौल बनाता है और फैट कम करता है।", "Hips aur inner thighs deep focus fat reduce dynamic range.", false, "SQUATS"),
            ExercisePreset("Romanian Deadlift", "रोमानियन डेडलिफ्ट", "Romanian Deadlift", 3, "10-12 Reps", "10-12 रेप्स", "10-12 Reps", "Hinge at hips, feel stretch in hamstrings and lower glutes.", "कमर से झुकें, हैमस्ट्रिंग और ग्लूट्स में खिंचाव महसूस करें।", "Hips ko peeche hinge karein, hamstrings stretch feel karein.", "Strengthens entire posterior lower body.", "पीठ के निचले हिस्से और पैर के पिछले हिस्से को कसता है।", "Lower body posterior chain tone up.", false, "SQUATS"),
            ExercisePreset("Dumbbell Lunges", "डंबल लंजेस", "Dumbbell Lunges", 3, "10 (Each leg)", "10 (दोनों पैर)", "10 (Each leg)", "Controlled step forward with 2 kg in each hand, balance well.", "कंट्रोल के साथ एक कदम आगे बढ़ें, दोनों तरफ संतुलन बनाएं।", "Controlled step forward with 2 kg in each hand.", "Improves balance and shapes legs.", "जांघों की चर्बी घटाकर पैर सुडौल करता है।", "Balance aur legs muscles growth.", false, "SQUATS"),
            ExercisePreset("Dumbbell Step-Ups", "डंबल स्टेप-अप्स", "Dumbbell Step-Ups", 3, "10 (Each leg)", "10 (दोनों पैर)", "10 (Each leg)", "Step up onto a secure box/chair holding dumbbells in hands.", "हाथों में डंबल लेकर किसी मजबूत बॉक्स या कुर्सी पर पैर रखकर ऊपर चढ़ें।", "Box ya seat par stand karke step-ups karein weight safety ke saath.", "Increases leg coordination and tones gluteal muscles.", "पैरों का संतुलन बेहतर करता है और हिप्स को टोन करता है।", "Legs strength aur hips muscles activation balance up.", false, "SQUATS"),
            ExercisePreset("Dumbbell Glute Bridges", "डंबल ग्लूट ब्रिजेस", "Dumbbell Glute Bridges", 3, "15 Reps", "15 रेप्स", "15 Reps", "Place DBs on hips, squeeze glutes at top heavily.", "डंबल कमर पर रखें और ऊपर जाते समय हिप्स को भरपूर भींचें।", "Dumbbells hips pe place karke hips squeeze karein.", "Sculpts hips and hamstring area.", "हिप्स को सुडौल और आकर्षक बनाता है।", "Hips sculpting and lower glutes work.", false, "BRIDGES"),
            ExercisePreset("Calf Raises (with DBs)", "काफ रेसेस (डंबल के साथ)", "Calf Raises (with DBs)", 3, "15 Reps", "15 रेप्स", "15 Reps", "Hold dumbbells on sides, full extension at top of toes.", "डंबल साइड में पकड़कर पंजों के बल पूरे सीधे ऊपर उठें।", "DBs side par hold karein, toes upar squeeze karein.", "Shapes and strengthens calves.", "पिंडली की मांसपेशियों को सुंदर बनाता है।", "Calves tight and strong.", false, "JUMPING_JACKS"),
            ExercisePreset("Russian Twists", "रशियन ट्विस्ट", "Russian Twists", 3, "20 Reps", "20 रेप्स", "20 Reps", "Twist torso side to side completely, squeeze obliques.", "कमर को दोनों तरफ गहराई से घुमाएं और पेट सिकोड़ें।", "Torso side to side split squeeze.", "Tones love handles.", "पेट के साइड की लटकी चरबी घटाता है।", "Side fat line cutting.", false, "BICYCLE_CRUNCHES")
        ),
        "Wednesday" to listOf(
            ExercisePreset("Bent-Over Rows", "बेंट-ओवर रोज", "Bent-Over Rows", 3, "12 Reps", "12 रेप्स", "12 Reps", "Pull dumbbells towards belly button. Flat back.", "पीठ सीधी रखकर डंबल नाभि की तरफ खींचें।", "Dumbbells ko navel direction me pull karein, flat back.", "Corrects back posture and shapes upper back.", "पीठ को सुगठित करता है और झुके कंधे सही करता है।", "Posterior posture correction.", false, "PRESS"),
            ExercisePreset("Reverse Flys", "रिवर्स फ्लाइज", "Reverse Flys", 3, "12 Reps", "12 रेप्स", "12 Reps", "Target rear delts. Squeeze shoulder blades on top.", "कंधे के पिछले हिस्से को टारगेट करें। पीछे ब्लेड्स भींचें।", "Rear shoulders blades back press.", "Combats slouching shoulders.", "कंधों को चौड़ा और सीधा रखता है।", "Rear delts and straight shoulders.", false, "PRESS"),
            ExercisePreset("Dumbbell Shrugs", "डंबल श्रग्स", "Dumbbell Shrugs", 3, "15 Reps", "15 रेप्स", "15 Reps", "Hold dumbbells at side, lift shoulders high to ears.", "डंबल साइड में पकड़कर कंधों को कानों की तरफ सीधे ऊपर उठाएं।", "Dumbbells side me carry karke shoulders upar shrug karein.", "Relieves upper neck stiffness.", "गर्दन और ऊपरी पीठ के दर्द और अकड़न में आराम दिलाता है।", "Upper back stiffness aur trapezius develop karta hai.", false, "STRETCH"),
            ExercisePreset("Farmer Carry", "फार्मर्स कैरी", "Farmer Carry", 3, "40 Seconds", "40 सेकंड", "40 Seconds", "Walk with dumbbells in hands, keep posture high.", "हाथों में डंबल लेकर सीधे तने हुए पोस्चर में चलें।", "Posturally strong walking with weights.", "Builds overall endurance and posture.", "पूरे शरीर की सहनशक्ति और ग्रिप बढ़ाता है।", "Grip aur physical power structure.", false, "JOGGING"),
            ExercisePreset("Side-Lying Leg Raises", "साइड-लाइंग लेग रेसेस", "Side-Lying Leg Raises", 3, "20 (Each side)", "20 (दोनों तरफ)", "20 (Each side)", "Isolates lateral glutes directly to tighten side saddlebags.", "करवट लेकर लेटें और जांघ को ऊपर उठाकर साइड हिप पर काम करें।", "Side leg raise directly isolating outer hips.", "Reduces thigh side fat deposition.", "जांघों के साइड का फैट कम करता है।", "Saddlebag weight loss.", false, "FIRE_HYDRANTS"),
            ExercisePreset("Superman Hold", "सुपरमैन होल्ड", "Superman Hold", 3, "20 Seconds", "20 सेकंड", "20 Seconds", "Lift limbs off floor, strengthen lower back.", "पेट के बल लेटकर दोनों हाथ और पैर हवा में उठाएं।", "Prone position me limbs floor se raise karein.", "Strengthens spinal support systems.", "कमर के निचले हिस्से को लोहे जैसा मजबूत करता है।", "Lower back muscle guard.", false, "STRETCH"),
            ExercisePreset("Dumbbell Good Mornings", "डंबल गुड मॉर्निंग", "Dumbbell Good Mornings", 3, "12 Reps", "12 रेप्स", "12 Reps", "Hold a single dumbbell at chest, hinge hips backwards with flat back.", "डंबल छाती के पास पकड़ें, पीठ सीधी रखते हुए सिर्फ कमर से आगे झुकें।", "Chest ke paas dumbbell hold karke flat back hip hinge karein.", "Targets lower back and hamstring strength.", "कमर के निचले हिस्से और पैर के पिछले हिस्से को मजबूत करता है।", "Lower back posture correction aur hamstring strength double.", false, "STRETCH"),
            ExercisePreset("Wall Angels", "वॉल एंजेल्स", "Wall Angels", 2, "12 Reps", "12 रेप्स", "12 Reps", "Scapular control against a flat wall surface.", "दीवार से सटकर पीठ और कोहनियों को ऊपर-नीचे ले जाएं।", "Wall support scapular control protocol.", "Improves shoulder mobility.", "कंधों की अकड़न को जड़ से खत्म करता है।", "Shoulder range of motion.", false, "STRETCH")
        ),
        "Thursday" to listOf(
            ExercisePreset("Shoulder Press", "शोल्डर प्रेस", "Shoulder Press", 3, "10-12 Reps", "10-12 रेप्स", "10-12 Reps", "Vertical press path, lock overhead safely.", "डंबल को सीधे सिर के ऊपर सुरक्षित रूप से धकेलें।", "Dumbbells overhead squeeze control.", "Builds strong aesthetic shoulders.", "कंधों को मजबूत बल प्रदान करता है।", "Shoulder round caps build.", false, "PRESS"),
            ExercisePreset("Lateral Raises", "लैटरल रेसेस", "Lateral Raises", 3, "12 Reps", "12 रेप्स", "12 Reps", "Raise weights out to sides smoothly, lead with elbows.", "हाथों को साइड में डंबल के साथ उठाएं बिना झटका दिए।", "Arms sideways up control using shoulder strength.", "Widens upper body frame.", "कंधों को चौड़ा कर कमर को पतला लुक देता है।", "V-taper frame construction.", false, "JUMPING_JACKS"),
            ExercisePreset("Front Raises", "फ्रंट रेसेस", "Front Raises", 3, "12 Reps", "12 रेप्स", "12 Reps", "Raise to eye level smoothly, avoid body swing.", "आंखों के लेवल तक डंबल उठाएं, शरीर को हिलाएं नहीं।", "No momentum. DBs eye-level forward stretch.", "Strengthens anterior deltoids.", "कंधे के अगले हिस्से को तराशता है।", "Front shoulders definition.", false, "JUMPING_JACKS"),
            ExercisePreset("Dumbbell Rear Delt Flys", "डंबल रियर डेल्ट फ्लाई", "Dumbbell Rear Delt Flys", 3, "12 Reps", "12 रेप्स", "12 Reps", "Bend torso forward, raise weights diagonally back, squeeze shoulder blades.", "आगे झुकें, हाथों को पीछे की तरफ ऊपर खोलें और कंधे के पिछले हिस्से को भींचें।", "Torso bend karke back side sideways arms raise karein.", "Balances shoulder capped shape.", "कंधों को सुंदर गोलाकार आकार और मजबूती देता है।", "Rear shoulder caps perfect dynamic tone-up.", false, "PRESS"),
            ExercisePreset("Bicycle Crunches", "बायसिकल क्रंचेस", "Bicycle Crunches", 3, "20 Reps", "20 रेप्स", "20 Reps", "Rotational core work. Elbow to opposite knee.", "पेट सिकोड़कर साइकिल की तरह कोहनी विपरीत घुटने छुएं।", "Obliques bicycle rotation exercises.", "Aesthetic abdominal carving.", "सिक्स पैक पर बढ़िया कट्स लाता है।", "Core abdominal design.", false, "BICYCLE_CRUNCHES"),
            ExercisePreset("Dumbbell Russian Twists", "डंबल रशियन ट्विस्ट", "Dumbbell Russian Twists", 3, "20 Reps", "20 रेप्स", "20 Reps", "Hold a single dumbbell, twist torso side to side completely.", "हाथ में डंबल लेकर कमर को दोनों तरफ घुमाएं, पेट टाइट रखें।", "Single dumbbell tight pakad kar torso twist side to side karein.", "Builds deep internal oblique core strength.", "पेट के किनारों की चर्बी घटाने और कोर मजबूत करने में सहायक।", "Obliques conditioning aur fat burn fast track process.", false, "BICYCLE_CRUNCHES"),
            ExercisePreset("Leg Raises", "लेग रेसेस", "Leg Raises", 3, "12 Reps", "12 रेप्स", "12 Reps", "Slow lowering phase to engage deep lower abs.", "पैरों को ऊपर उठाएं और धीरे-धीरे नीचे लाकर पेट पर बल दें।", "Abs tension lower down controller path.", "Reduces stubborn lower belly fat.", "पेट के निचले भाग की लटकी चरबी घटाता है।", "Lower stomach sculpting.", false, "LEG_RAISES")
        ),
        "Friday" to listOf(
            ExercisePreset("Dumbbell Thrusters", "डंबल थ्रस्टर्स", "Dumbbell Thrusters", 3, "12 Reps", "12 रेप्स", "12 Reps", "Fluid motion: Deep Squat seamlessly into Press. High burn.", "गहरा बैठें और उठते ही डंबल को सिर के ऊपर धकेलें।", "Deep squat seamlessly moving into overhead press.", "Extreme metabolic calorie burner.", "फैट बर्न की रफ़्तार को चार गुना तेज करता है।", "Full body fat blasting.", false, "SQUATS"),
            ExercisePreset("Dumbbell Sumo Squats", "डंबल सूमो स्क्वैट्स", "Dumbbell Sumo Squats", 3, "12 Reps", "12 रेप्स", "12 Reps", "Wide stance, feet out. Hits inner thighs and shapes hips.", "पैरों को चौड़ा फैलाएं और नीचे बैठकर भीतरी जांघों पर काम करें।", "Wide legs setup, sit deep targeting inner thigh lines.", "Sculpts inner thighs, glutes & outer hips.", "जांघों के अंदरूनी फैट को तेज़ी से पिघलाता है।", "Inner thighs gap sculpting.", false, "SQUATS"),
            ExercisePreset("Dumbbell Clean and Press", "डंबल क्लीन एंड प्रेस", "Dumbbell Clean and Press", 3, "10 Reps", "10 रेप्स", "10 Reps", "Explosively pull dumbbells from hips to shoulders, then press overhead.", "झटके के साथ डंबल कंधों तक लाएं, फिर सीधे सिर के ऊपर धकेलें।", "Hips se power lekar dumbbells shoulder pe lakar overhead press karein.", "Promotes immense full body athletic power.", "पूरे शरीर में एथलेटिक शक्ति और फुर्ती बढ़ाता है।", "Full body metabolic calorie blow up, stamina max.", false, "PRESS"),
            ExercisePreset("Renegade Rows", "रेनेगेड रोज", "Renegade Rows", 3, "10 Reps", "10 रेप्स", "10 Reps", "Plank base, alternate row path. Keep hips stiff.", "प्लैंक पोजीशन में डंबल रखकर एक-एक कर ऊपर खींचें।", "Pushup plank position rowing. No hips sway.", "Stabilizes core & strengthens back.", "कंधे, पेट और पीठ को एक साथ फौलादी बनाता है।", "Core stabilizing back rows.", false, "PRESS"),
            ExercisePreset("Dumbbell Woodchoppers", "डंबल वुडचॉपर", "Dumbbell Woodchoppers", 3, "12 Reps", "12 रेप्स", "12 Reps", "Hold single dumbbell, swing diagonally from knees to opposite shoulder.", "डंबल दोनों हाथों से पकड़ें और तिरछे रूप से घुटने से दूसरे कंधे की तरफ ले जाएं।", "Knee se opposite shoulder diagonally dumbbell swinging action.", "Incredible rotational power for core, hips and abs.", "पेट, कमर और हिप्स के लिए बेहतरीन घुमावदार वर्कआउट।", "Rotational body core stability and hip muscle activation.", false, "BICYCLE_CRUNCHES"),
            ExercisePreset("Mountain Climbers", "माउंटेन क्लाइम्बर्स", "Mountain Climbers", 3, "30 Seconds", "30 सेकंड", "30 Seconds", "High metabolic pace, pump knees efficiently.", "प्लैंक पोजीशन में घुटनों को तेजी से छाती की तरफ लाएं।", "High pace knee pump to chest.", "Incredible cardio conditioning.", "पेट की चर्बी घटाने और स्टेमिना बढ़ाने का राजा।", "Stamina and cardio conditioning.", false, "LEG_RAISES"),
            ExercisePreset("Plank Shoulder Taps", "प्लैंक शोल्डर टैप्स", "Plank Shoulder Taps", 3, "20 Reps", "20 रेप्स", "20 Reps", "Anti-rotational stability. Keep hands steady.", "प्लैंक पोजीशन में दाहिना हाथ बाएं कंधे पर और बायां दाएं पर रखें।", "Plank setup alternate shoulders touch.", "Strengthens shoulder girdle and core.", "शरीर का संतुलन मजबूत और वजनी बनाता है।", "Anti-rotational core armor.", false, "PLANK")
        ),
        "Saturday" to listOf(
            ExercisePreset("Bicep Curls", "बाइसेप कर्ल्स", "Bicep Curls", 3, "12 Reps", "12 रेप्स", "12 Reps", "Supinated grip. Peak contraction on top.", "डंबल सीधे घुमावदार पकड़ के साथ उठाएं और ऊपर भींचें।", "Underhand curls squeezing upper biceps.", "Improves sleeve peak definition.", "डोलों का आकार गोल और सुगठित बनाता है।", "Arm sleeves filler peaks.", false, "CURLS"),
            ExercisePreset("Concentration Curls", "डंबल कंसंट्रेशन कर्ल्स", "Concentration Curls", 3, "12 Reps", "12 रेप्स", "12 Reps", "Sit, brace elbow against inner side of thigh, curl dumbbell up.", "बैठकर कोहनी को जांघ के अंदरूनी हिस्से से सटाएं और डंबल धीरे से उठाएं।", "Seated pose, elbow thigh ke andhar lagakar dumbbell peaks contract karein.", "Maximizes biceps peak design and arm definition.", "डोलों की ऊंचाई और आकर्षक कट्स बढ़ाता है।", "Peak isolation biceps muscle peak volume build.", false, "CURLS"),
            ExercisePreset("Hammer Curls", "हैमर कर्ल्स", "Hammer Curls", 3, "12 Reps", "12 रेप्स", "12 Reps", "Neutral grip to emphasize forearms and brachialis.", "हथेलियां आमने-सामने रखकर हथौड़े की तरह डंबल कर्ल करें।", "Neutral hammer grip emphasizing forearm lines.", "Thickens sides of the arms.", "बाजुओं को मोटा और पावरफुल बनाता है।", "Thick forearms look.", false, "CURLS"),
            ExercisePreset("Tricep Extension", "ट्राइसेप एक्सटेंशन", "Tricep Extension", 3, "12 Reps", "12 रेप्स", "12 Reps", "Consistent overhead or kickback path extension.", "डंबल को गर्दन के पीछे ले जाकर सीधा ऊपर उठाएं।", "Overhead elbow lock extensions.", "Tones flabby arms.", "भुजाओं के नीचे की ढीली लटकती चरबी कसता है।", "Arm fat reduction definition.", false, "CURLS"),
            ExercisePreset("Dumbbell Tricep Kickbacks", "डंबल ट्राइसेप किकबैक", "Dumbbell Tricep Kickbacks", 3, "12 Reps", "12 रेप्स", "12 Reps", "Bend forward, keep upper arms pinned to body, extend forearm backward.", "कमर से झुकें, कोहनी लॉक रखें और डंबल पीछे की तरफ सीधे धकेलें।", "Hinge forward, elbow pin rakhein, arm piche full extend karein.", "Highly effective for triceps definition and toning.", "कंधे के पिछले हिस्से की लटकती चरबी पूरी तरह खत्म करता है।", "Tightens flabby fat from back portion of arms.", false, "CURLS"),
            ExercisePreset("Bodyweight Curtsy Lunges", "कर्टसी लंजेस", "Bodyweight Curtsy Lunges", 3, "12 (Each leg)", "12 (दोनों पैर)", "12 (Each leg)", "Step back cross-wise. Targets outer glutes/hips to tighten shape.", "पैर को पीछे आड़ा (क्रॉस) ले जाकर लंजेस करें, हिप्स सुडौल करने को।", "Diagonal cross lunges burning glutes.", "Shapes lower glutes/hips boundary.", "कूल्हों को शानदार सुडौल शेप प्रदान करता है।", "Hips side curves building.", false, "SQUATS"),
            ExercisePreset("Russian Twists", "रशियन ट्विस्ट", "Russian Twists", 3, "20 Reps", "20 रेप्स", "20 Reps", "Engage obliques completely through rotations.", "कमर को दाएं-बाएं गहराई से मरोड़ें, पेट कड़ा रखें।", "Side torso oblique twists.", "Shreds midsection fat.", "कमर के लव हैंडल्स की चर्बी तेज़ी से घटाता है।", "Love handles fat blasting.", false, "BICYCLE_CRUNCHES"),
            ExercisePreset("Hollow Hold", "हॉलो होल्ड", "Hollow Hold", 3, "20-30 Seconds", "20-30 अखंड", "20-30 Seconds", "Static isometric hold. Anchor spine to the floor.", "हाथ और पैर जमीन से थोड़े ऊपर उठाएं, पूरा जोर पीठ पर लगाएं।", "Lying down legs/arms up static squeeze.", "Intense deep abdominal compression.", "पेट को भीतर खींचकर मजबूत कट्स देता है।", "Deep abdominal abs seal.", false, "PLANK")
        ),
        "Sunday" to listOf(
            ExercisePreset("Full Body Stretching", "पूरे शरीर की स्ट्रेचिंग", "Full Body Stretching", 1, "5-10 Minutes", "5-10 मिनट", "5-10 Minutes", "Hold muscle extensions gently without bouncing.", "बिना झटका दिए मांसपेशियों को धीरे-धीरे फैलाएं।", "Slow holding body fibers extensions.", "Promotes muscle fibers recovery.", "मांसपेशियों के तनाव को दूर कर आराम देती है।", "Toned muscle relaxation recovery.", false, "STRETCH"),
            ExercisePreset("Cobra + Child's Pose + Cat-Cow", "भुजंगासन + शशांक आसन + मार्जरी आसन", "Cobra + Child's Pose + Cat-Cow", 3, "30-45 Seconds", "30-45 सेकंड", "30-45 Seconds", "Move systematically through spinal recovery movements.", "रीढ़ की हड्डी के लचीलेपन और शांति के लिए योग करें।", "Spinal recovery yoga sequence flow.", "Improves vertebrae and disk flexibility.", "कमर की अकड़न और दर्द हमेशा के लिए दूर करता है।", "Spine health improvement.", false, "STRETCH"),
            ExercisePreset("Deep Breathing Matrix", "गहरी सांस क्रिया", "Deep Breathing Matrix", 1, "5 Minutes", "5 मिनट", "5 Minutes", "Calms down central nervous system after heavy week.", "आराम से बैठकर लंबी गहरी सांस लें और तनाव दूर भगाएं।", "Lotus pose slow, structured nasal breathing.", "Soothes heart rate and anxiety.", "थकान मिटाकर मानसिक शक्ति बढ़ाता है।", "Nervous health activation.", false, "BREATHING"),
            ExercisePreset("Light Walk & Mobility Drills", "हल्की सैर और जोड़ों की कसरत", "Light Walk & Mobility Drills", 1, "10-15 Minutes", "10-15 मिनट", "10-15 Minutes", "Promotes localized blood circulation and muscle recovery.", "सुबह या शाम हल्की सैर और जोड़ों की कसरत करें।", "Slow joint rotations and walking drills.", "Flushes down accumulated lactic acid.", "थकी हुई मांसपेशियों में ताज़ा रक्त प्रवाह करता है।", "Lactic acid flushing speedup.", false, "JOGGING")
        )
    )
}
