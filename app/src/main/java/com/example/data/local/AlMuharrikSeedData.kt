package com.example.data.local

import com.example.data.local.entities.ExerciseEntity
import com.example.data.local.entities.WorkoutPlanEntity

/**
 * Rich, 100% free Arabic seed dataset covering all 7 body focus areas plus Yoga & Mindfulness
 * across Beginner, Intermediate, and Advanced levels.
 */
object AlMuharrikSeedData {

    val plans: List<WorkoutPlanEntity> = listOf(
        WorkoutPlanEntity(
            id = "full_body_hiit",
            titleAr = "حرق دهون الجسم الكامل HIIT",
            subtitleAr = "جلسة عالية الكثافة لتنشيط القلب وحرق السعرات وتقوية كامل عضلات الجسم بدون معدات.",
            category = FocusArea.FULL_BODY.name,
            difficulty = DifficultyLevel.INTERMEDIATE.name,
            durationMinutes = 18,
            estimatedCalories = 210,
            exerciseCount = 6,
            isFeatured = true,
            isDailyPick = true,
            accentKey = "blue",
        ),
        WorkoutPlanEntity(
            id = "daily_energy_flow",
            titleAr = "تنشيط يومي سريع",
            subtitleAr = "روتين منزلي متوازن لرفع الطاقة الصباحية وتنشيط الدورة الدموية في دقائق.",
            category = FocusArea.FULL_BODY.name,
            difficulty = DifficultyLevel.BEGINNER.name,
            durationMinutes = 10,
            estimatedCalories = 95,
            exerciseCount = 5,
            isFeatured = false,
            isDailyPick = true,
            accentKey = "cyan",
        ),
        WorkoutPlanEntity(
            id = "shoulders_sculpt",
            titleAr = "نحت وتقوية الأكتاف",
            subtitleAr = "تمارين موجهة لتوسيع الأكتاف وتعزيز ثبات المفصل بوزن الجسم.",
            category = FocusArea.SHOULDERS.name,
            difficulty = DifficultyLevel.INTERMEDIATE.name,
            durationMinutes = 14,
            estimatedCalories = 135,
            exerciseCount = 5,
            isFeatured = false,
            isDailyPick = false,
            accentKey = "amber",
        ),
        WorkoutPlanEntity(
            id = "chest_power",
            titleAr = "قوة وتضخيم الصدر",
            subtitleAr = "تنويعات احترافية لتمارين الضغط لبناء قوة الجزء العلوي وشد عضلات الصدر.",
            category = FocusArea.CHEST.name,
            difficulty = DifficultyLevel.ADVANCED.name,
            durationMinutes = 16,
            estimatedCalories = 185,
            exerciseCount = 5,
            isFeatured = true,
            isDailyPick = false,
            accentKey = "coral",
        ),
        WorkoutPlanEntity(
            id = "arms_toning",
            titleAr = "شد وتقوية الذراعين",
            subtitleAr = "تركيز متوازن على البايسبس والترايسبس والساعدين بحركات دقيقة ومتدرجة.",
            category = FocusArea.ARMS.name,
            difficulty = DifficultyLevel.BEGINNER.name,
            durationMinutes = 12,
            estimatedCalories = 110,
            exerciseCount = 5,
            isFeatured = false,
            isDailyPick = false,
            accentKey = "purple",
        ),
        WorkoutPlanEntity(
            id = "back_posture",
            titleAr = "تقوية الظهر وتصحيح القوام",
            subtitleAr = "حركات فعالة لدعم العمود الفقري وتخفيف شد الرقبة وأسفل الظهر.",
            category = FocusArea.BACK.name,
            difficulty = DifficultyLevel.BEGINNER.name,
            durationMinutes = 13,
            estimatedCalories = 105,
            exerciseCount = 5,
            isFeatured = false,
            isDailyPick = false,
            accentKey = "green",
        ),
        WorkoutPlanEntity(
            id = "core_burner",
            titleAr = "نحت عضلات البطن والجذع",
            subtitleAr = "سلسلة متتابعة لتقوية البطن العلوي والسفلي والخواصر وثبات الجذع.",
            category = FocusArea.CORE.name,
            difficulty = DifficultyLevel.INTERMEDIATE.name,
            durationMinutes = 15,
            estimatedCalories = 165,
            exerciseCount = 6,
            isFeatured = true,
            isDailyPick = false,
            accentKey = "blue",
        ),
        WorkoutPlanEntity(
            id = "legs_endurance",
            titleAr = "قوة وتحمل الأرجل",
            subtitleAr = "تمارين سكوات ولانجز متدرجة لرفع قوة الفخذين والأرداف واللياقة العامة.",
            category = FocusArea.LEGS.name,
            difficulty = DifficultyLevel.ADVANCED.name,
            durationMinutes = 20,
            estimatedCalories = 230,
            exerciseCount = 6,
            isFeatured = false,
            isDailyPick = false,
            accentKey = "coral",
        ),
        WorkoutPlanEntity(
            id = "yoga_mindfulness",
            titleAr = "اليوغا والسكينة الذهنية",
            subtitleAr = "تدفق هادئ من الوضعيات لتحسين المرونة وتهدئة التنفس وتقليل التوتر.",
            category = FocusArea.YOGA.name,
            difficulty = DifficultyLevel.BEGINNER.name,
            durationMinutes = 16,
            estimatedCalories = 80,
            exerciseCount = 6,
            isFeatured = true,
            isDailyPick = true,
            accentKey = "cyan",
        ),
        WorkoutPlanEntity(
            id = "athletic_mobility",
            titleAr = "مرونة واستشفاء الرياضيين",
            subtitleAr = "جلسة شاملة لإطالة المفاصل واستعادة المدى الحركي بعد التمارين القوية.",
            category = FocusArea.YOGA.name,
            difficulty = DifficultyLevel.INTERMEDIATE.name,
            durationMinutes = 14,
            estimatedCalories = 70,
            exerciseCount = 5,
            isFeatured = false,
            isDailyPick = false,
            accentKey = "green",
        ),
    )

    val exercises: List<ExerciseEntity> = listOf(
        // Full-Body HIIT (6)
        ex("fb_1", "full_body_hiit", 0, "القفز مع فتح الذراعين", "اقفز بخفة مع مباعدة القدمين ورفع الذراعين أعلى الرأس بإيقاع منتظم.", FocusArea.FULL_BODY, ExerciseType.TIMER, 40, 20, 32, "jumping_jacks"),
        ex("fb_2", "full_body_hiit", 1, "تمرين الضغط", "حافظ على استقامة الظهر واخفض صدرك نحو الأرض ثم ادفع للأعلى بثبات.", FocusArea.CHEST, ExerciseType.REPS, 12, 25, 34, "push_up"),
        ex("fb_3", "full_body_hiit", 2, "البلانك الثابت", "ارتكز على الساعدين وأصابع القدمين مع شد البطن وتنفس هادئ.", FocusArea.CORE, ExerciseType.TIMER, 40, 20, 26, "plank"),
        ex("fb_4", "full_body_hiit", 3, "متسلق الجبال", "اسحب الركبتين بالتبادل نحو الصدر بسرعة متزنة مع تثبيت الكتفين.", FocusArea.CORE, ExerciseType.TIMER, 35, 25, 42, "mountain_climber"),
        ex("fb_5", "full_body_hiit", 4, "سكوات بوزن الجسم", "انزل بالوركين للخلف كأنك تجلس على كرسي مع بقاء الركبتين بمحاذاة القدمين.", FocusArea.LEGS, ExerciseType.REPS, 16, 20, 38, "squat"),
        ex("fb_6", "full_body_hiit", 5, "بوربي مبسط", "انزل بيديك للأرض ثم أعد القدمين للخلف وانهض بقفزة خفيفة.", FocusArea.FULL_BODY, ExerciseType.REPS, 10, 30, 38, "burpee"),

        // Daily Energy Flow (5)
        ex("de_1", "daily_energy_flow", 0, "الركض في المكان", "ارفع ركبتيك بخفة مع تحريك الذراعين لتدفئة العضلات.", FocusArea.FULL_BODY, ExerciseType.TIMER, 45, 15, 24, "high_knees"),
        ex("de_2", "daily_energy_flow", 1, "دوران الذراعين", "حرك ذراعيك في دوائر واسعة للأمام ثم للخلف لفتح الكتفين.", FocusArea.SHOULDERS, ExerciseType.TIMER, 30, 10, 12, "arm_circles"),
        ex("de_3", "daily_energy_flow", 2, "سكوات خفيف", "نزول مريح ومتوازن مع الحفاظ على استقامة الصدر.", FocusArea.LEGS, ExerciseType.REPS, 12, 15, 22, "squat"),
        ex("de_4", "daily_energy_flow", 3, "تمرين الضغط على الركبتين", "مناسب لبناء القوة التدريجية مع ثبات الجذع.", FocusArea.CHEST, ExerciseType.REPS, 10, 15, 19, "push_up"),
        ex("de_5", "daily_energy_flow", 4, "تمدد القطة والبقرة", "بدّل بين تقويس الظهر وإرخائه ببطء مع التنفس العميق.", FocusArea.BACK, ExerciseType.TIMER, 45, 10, 18, "cat_cow"),

        // Shoulders Sculpt (5)
        ex("sh_1", "shoulders_sculpt", 0, "ضغط الأكتاف المائل (Pike)", "ارفع الورك عاليًا وأدِ الضغط باتجاه الرأس لتفعيل الأكتاف.", FocusArea.SHOULDERS, ExerciseType.REPS, 10, 25, 30, "pike_push_up"),
        ex("sh_2", "shoulders_sculpt", 1, "تثبيت الذراعين جانبيًا", "مد ذراعيك على مستوى الكتف وحافظ على الشد مع دوائر صغيرة.", FocusArea.SHOULDERS, ExerciseType.TIMER, 40, 15, 20, "arm_circles"),
        ex("sh_3", "shoulders_sculpt", 2, "لمس الكتف بوضعية البلانك", "في وضعية الضغط المس الكتف المقابل بالتبادل دون تأرجح الورك.", FocusArea.SHOULDERS, ExerciseType.REPS, 16, 20, 32, "shoulder_tap"),
        ex("sh_4", "shoulders_sculpt", 3, "زحف الذراعين للأمام", "انحنِ للأمام وامشِ بيديك حتى وضعية البلانك ثم عد للوقوف.", FocusArea.SHOULDERS, ExerciseType.REPS, 8, 25, 28, "inchworm"),
        ex("sh_5", "shoulders_sculpt", 4, "وضعية الكلب المتجه للأسفل", "ادفع الورك للأعلى والكتفين للخلف لإطالة الأكتاف والظهر.", FocusArea.SHOULDERS, ExerciseType.TIMER, 40, 15, 25, "downward_dog"),

        // Chest Power (5)
        ex("ch_1", "chest_power", 0, "ضغط واسع", "ضع اليدين أعرض من مستوى الكتفين لزيادة التركيز على الصدر.", FocusArea.CHEST, ExerciseType.REPS, 15, 25, 38, "push_up"),
        ex("ch_2", "chest_power", 1, "ضغط بطيء الإيقاع", "انزل خلال 3 ثوانٍ وتوقف ثانية بالأسفل ثم ادفع بقوة.", FocusArea.CHEST, ExerciseType.REPS, 10, 30, 36, "push_up"),
        ex("ch_3", "chest_power", 2, "ضغط مائل للأسفل", "ادفع مع إبقاء حركة اليدين مائلة لتقوية الصدر السفلي.", FocusArea.CHEST, ExerciseType.REPS, 12, 25, 36, "push_up"),
        ex("ch_4", "chest_power", 3, "ضغط الماسة", "قرّب الإبهامين والسبابتين تحت الصدر لتحدي الصدر والترايسبس.", FocusArea.ARMS, ExerciseType.REPS, 10, 30, 40, "diamond_push_up"),
        ex("ch_5", "chest_power", 4, "ثبات في منتصف الضغط", "توقف بمنتصف المسافة مع شد كامل عضلات الصدر والجذع.", FocusArea.CHEST, ExerciseType.TIMER, 30, 20, 35, "plank"),

        // Arms Toning (5)
        ex("ar_1", "arms_toning", 0, "دفع الترايسبس على كرسي", "اثنِ المرفقين للخلف وأخفض جسمك برفق قرب الحافة ثم ادفع.", FocusArea.ARMS, ExerciseType.REPS, 12, 20, 24, "tricep_dip"),
        ex("ar_2", "arms_toning", 1, "دوائر الذراع العكسية", "أبقِ الكتفين منخفضين وارسم دوائر محكمة للخلف لشد الذراعين.", FocusArea.ARMS, ExerciseType.TIMER, 40, 15, 18, "arm_circles"),
        ex("ar_3", "arms_toning", 2, "بلانك مع انتقال للساعدين", "انتقل بسلاسة من وضعية الساعدين إلى الكفين بالتبادل.", FocusArea.ARMS, ExerciseType.REPS, 10, 25, 28, "plank"),
        ex("ar_4", "arms_toning", 3, "ضغط قريب اليدين", "قرّب المرفقين إلى جانبي الجسم لتركيز الجهد على الترايسبس.", FocusArea.ARMS, ExerciseType.REPS, 10, 20, 22, "diamond_push_up"),
        ex("ar_5", "arms_toning", 4, "نبضات الذراع للأعلى", "ارفع الذراعين فوق الكتفين وأدِ نبضات صغيرة سريعة ومتزنة.", FocusArea.ARMS, ExerciseType.TIMER, 35, 15, 18, "arm_circles"),

        // Back Posture (5)
        ex("bk_1", "back_posture", 0, "تمرين السوبرمان", "استلقِ على بطنك وارفع الصدر والذراعين والساقين بلطف لثانيتين.", FocusArea.BACK, ExerciseType.REPS, 12, 20, 24, "superman"),
        ex("bk_2", "back_posture", 1, "سحب الملائكة على الأرض", "حرك ذراعيك بمحاذاة الأرض بحركة بطيئة لتفعيل أعلى الظهر.", FocusArea.BACK, ExerciseType.TIMER, 40, 15, 20, "superman"),
        ex("bk_3", "back_posture", 2, "الطائر والكلب (Bird-Dog)", "من وضعية الارتكاز مد الذراع اليمنى مع الساق اليسرى بالتبادل.", FocusArea.BACK, ExerciseType.REPS, 14, 15, 22, "bird_dog"),
        ex("bk_4", "back_posture", 3, "تمدد أسفل الظهر", "اسحب الركبتين نحو الصدر وأرخِ عضلات أسفل الظهر مع تنفس عميق.", FocusArea.BACK, ExerciseType.TIMER, 45, 15, 19, "child_pose"),
        ex("bk_5", "back_posture", 4, "تمدد القطة والبقرة", "ليونة متواصلة للعمود الفقري وتحرير شد الكتفين.", FocusArea.BACK, ExerciseType.TIMER, 45, 10, 20, "cat_cow"),

        // Core Burner (6)
        ex("cr_1", "core_burner", 0, "الطحن البطني (Crunches)", "ارفع الكتفين فقط عن الأرض مع تركيز الانقباض على أعلى البطن.", FocusArea.CORE, ExerciseType.REPS, 16, 20, 26, "crunches"),
        ex("cr_2", "core_burner", 1, "رفع الساقين", "أبقِ أسفل الظهر ملاصقًا للأرض وارفع ساقيك ببطء ثم اخفضهما.", FocusArea.CORE, ExerciseType.REPS, 14, 20, 30, "leg_raises"),
        ex("cr_3", "core_burner", 2, "بلانك جانبي أيمن", "حافظ على الجسم بخط مستقيم من الرأس إلى القدمين.", FocusArea.CORE, ExerciseType.TIMER, 30, 15, 24, "side_plank"),
        ex("cr_4", "core_burner", 3, "بلانك جانبي أيسر", "كرر الثبات على الجانب الأيسر مع تنفس مستقر.", FocusArea.CORE, ExerciseType.TIMER, 30, 20, 24, "side_plank"),
        ex("cr_5", "core_burner", 4, "دراجة البطن الهوائية", "قرّب المرفق للركبة المقابلة بالتبادل بإيقاع متحكم.", FocusArea.CORE, ExerciseType.REPS, 20, 20, 33, "bicycle_crunch"),
        ex("cr_6", "core_burner", 5, "بلانك أمامي ختامي", "أنهِ الجلسة بثبات كامل لتقوية الجذع العميق.", FocusArea.CORE, ExerciseType.TIMER, 45, 20, 28, "plank"),

        // Legs Endurance (6)
        ex("lg_1", "legs_endurance", 0, "سكوات عميق", "نزول عميق بتحكم كامل مع وزن متوازن على كامل القدم.", FocusArea.LEGS, ExerciseType.REPS, 18, 25, 40, "squat"),
        ex("lg_2", "legs_endurance", 1, "الطعن للأمام (Lunges)", "اتخذ خطوة ثابتة للأمام حتى زاوية 90 للركبتين بالتبادل.", FocusArea.LEGS, ExerciseType.REPS, 16, 25, 42, "lunges"),
        ex("lg_3", "legs_endurance", 2, "جسر الأرداف", "ارفع الورك عاليًا واضغط على عضلات الأرداف وأوتار الركبة.", FocusArea.LEGS, ExerciseType.REPS, 16, 20, 32, "glute_bridge"),
        ex("lg_4", "legs_endurance", 3, "الجلوس على الجدار", "ثبّت ظهرك على الجدار مع ثني الركبتين بزاوية قائمة.", FocusArea.LEGS, ExerciseType.TIMER, 45, 25, 38, "wall_sit"),
        ex("lg_5", "legs_endurance", 4, "سكوات مع قفزة", "اقفز عموديًا بقوة من أسفل السكوات واهبط بنعومة.", FocusArea.LEGS, ExerciseType.REPS, 12, 30, 48, "squat"),
        ex("lg_6", "legs_endurance", 5, "رفع الكعبين للسمانة", "اصعد على أطراف الأصابع بثبات ثم انزل ببطء.", FocusArea.LEGS, ExerciseType.REPS, 20, 15, 30, "calf_raise"),

        // Yoga & Mindfulness (6)
        ex("yg_1", "yoga_mindfulness", 0, "وضعية المحارب الأول", "اثنِ الركبة الأمامية وارفع الذراعين للأعلى مع تنفس عميق.", FocusArea.YOGA, ExerciseType.TIMER, 45, 10, 14, "warrior_pose"),
        ex("yg_2", "yoga_mindfulness", 1, "الكلب المتجه للأسفل", "ادفع الكتفين للخلف وأرخِ الرقبة لإطالة الساقين والظهر.", FocusArea.YOGA, ExerciseType.TIMER, 45, 10, 15, "downward_dog"),
        ex("yg_3", "yoga_mindfulness", 2, "وضعية الراقصة", "ثبّت نظرك أمامك وامسك بالكاحل مع ميل خفيف للأمام لتعزيز التوازن.", FocusArea.YOGA, ExerciseType.TIMER, 40, 15, 13, "dancer_pose"),
        ex("yg_4", "yoga_mindfulness", 3, "وضعية الحمامة", "افتح عضلات الورك وأرخِ أسفل الظهر بتنفس هادئ ومنتظم.", FocusArea.YOGA, ExerciseType.TIMER, 45, 10, 12, "pigeon_pose"),
        ex("yg_5", "yoga_mindfulness", 4, "وضعية الطفل", "اجلس للخلف على الكعبين ومد ذراعيك للأمام للراحة والاسترخاء.", FocusArea.YOGA, ExerciseType.TIMER, 45, 10, 12, "child_pose"),
        ex("yg_6", "yoga_mindfulness", 5, "تنفس ختامي عميق", "شهيق 4 ثوانٍ ثم زفير 6 ثوانٍ لتهدئة النبض وتصفية الذهن.", FocusArea.YOGA, ExerciseType.TIMER, 45, 5, 14, "breathing"),

        // Athletic Mobility (5)
        ex("mb_1", "athletic_mobility", 0, "تدوير الورك الديناميكي", "حركات دائرية واسعة لزيادة مرونة مفصل الورك.", FocusArea.LEGS, ExerciseType.TIMER, 40, 10, 14, "hip_opener"),
        ex("mb_2", "athletic_mobility", 1, "فتح الصدر والكتفين", "شبّك اليدين خلف الظهر وافتح الصدر للأمام بتنفس منتظم.", FocusArea.CHEST, ExerciseType.TIMER, 40, 10, 12, "chest_stretch"),
        ex("mb_3", "athletic_mobility", 2, "تمدد أوتار الركبة", "أبقِ الظهر مفرودًا ومِل قليلًا نحو الأمام لإطالة مريحة.", FocusArea.LEGS, ExerciseType.TIMER, 45, 10, 14, "hamstring_stretch"),
        ex("mb_4", "athletic_mobility", 3, "التواء العمود الفقري", "التواء لطيف للجانبين لتحرير توتر أسفل الظهر.", FocusArea.BACK, ExerciseType.TIMER, 45, 10, 15, "spinal_twist"),
        ex("mb_5", "athletic_mobility", 4, "وضعية الطفل للاسترخاء", "إرخاء كامل للكتفين والرقبة مع تنفس بطيء.", FocusArea.YOGA, ExerciseType.TIMER, 45, 5, 15, "child_pose"),
    )

    private fun ex(
        id: String,
        planId: String,
        orderIndex: Int,
        titleAr: String,
        instructionsAr: String,
        muscleGroup: FocusArea,
        type: ExerciseType,
        targetValue: Int,
        restSeconds: Int,
        caloriesEstimate: Int,
        poseKey: String,
    ): ExerciseEntity = ExerciseEntity(
        id = id,
        planId = planId,
        orderIndex = orderIndex,
        titleAr = titleAr,
        instructionsAr = instructionsAr,
        muscleGroup = muscleGroup.name,
        type = type.name,
        targetValue = targetValue,
        restSeconds = restSeconds,
        caloriesEstimate = caloriesEstimate,
        poseKey = poseKey,
    )
}
