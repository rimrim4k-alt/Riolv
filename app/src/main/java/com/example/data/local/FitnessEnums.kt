package com.example.data.local

enum class Gender(val labelAr: String) {
    MALE("ذكر"),
    FEMALE("أنثى"),
}

enum class FocusArea(val labelAr: String) {
    FULL_BODY("جسم كامل"),
    SHOULDERS("أكتاف"),
    CHEST("صدر"),
    ARMS("ذراعان"),
    BACK("ظهر"),
    CORE("بطن"),
    LEGS("أرجل"),
    YOGA("يوغا ومرونة"),
}

enum class DifficultyLevel(val labelAr: String) {
    BEGINNER("مبتدئ"),
    INTERMEDIATE("متوسط"),
    ADVANCED("متقدم"),
}

enum class ActivityLevel(val labelAr: String, val subtitleAr: String, val multiplier: Double) {
    SEDENTARY("خامل", "عمل مكتبي وحركة محدودة", 1.2),
    LIGHT("نشاط خفيف", "تمرين خفيف يوم إلى يومين أسبوعيًا", 1.375),
    MODERATE("نشاط متوسط", "تمرين منتظم 3 إلى 4 أيام أسبوعيًا", 1.55),
    VERY_ACTIVE("نشاط عالٍ", "تمرين مكثف 5 إلى 6 أيام أسبوعيًا", 1.725),
    ATHLETE("رياضي", "تدريب يومي عالي الكثافة", 1.9),
}

enum class WorkoutGoal(val labelAr: String) {
    LOSE_WEIGHT("خسارة الوزن"),
    BUILD_MUSCLE("بناء العضلات"),
    STAY_FIT("الحفاظ على اللياقة"),
    ENDURANCE("رفع التحمل"),
    FLEXIBILITY("تحسين المرونة"),
}

enum class ExerciseType(val labelAr: String) {
    REPS("عدّات"),
    TIMER("مؤقت"),
}

enum class ThemeMode(val labelAr: String) {
    DARK("داكن"),
    LIGHT("فاتح"),
    SYSTEM("حسب النظام"),
}
