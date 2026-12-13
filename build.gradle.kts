// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // AGP 9.x поставляется со встроенной поддержкой Kotlin (built-in Kotlin),
    // поэтому отдельный плагин kotlin.android не применяется — только компилятор Compose.
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
