package com.example.data.local

/**
 * Contract defining access rights for app features.
 * Phase 1 policy: every core and traditionally-paid fitness capability is 100% free and unlocked.
 * Future phases can extend this provider for brand-new premium experiences without locking Phase 1 features.
 */
enum class AppFeature {
    FULL_WORKOUT_LIBRARY,
    YOGA_AND_MOBILITY,
    ADVANCED_ANALYTICS,
    WEIGHT_AND_BMI_TRACKING,
    FULL_WORKOUT_HISTORY,
    VOICE_GUIDANCE,
    CUSTOM_REST_CONTROLS,
    ALL_DIFFICULTY_LEVELS,
}

interface FeatureEntitlementProvider {
    fun isUnlocked(feature: AppFeature): Boolean
}

object Phase1FreeEntitlements : FeatureEntitlementProvider {
    override fun isUnlocked(feature: AppFeature): Boolean = true
}
