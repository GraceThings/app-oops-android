package io.github.gracethings.appoops.ui.theme

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.gracethings.appoops.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

val LocalFloatingNavBottomPadding = compositionLocalOf { 0.dp }

enum class ThemeAccent(
    val label: String,
    @param:StringRes val labelRes: Int,
    val palette: PresetColorPalette
) {
    DYNAMIC("Dynamic (Monet)", R.string.setting_color_dynamic, JadePalette),
    JADE("Emerald Jade", R.string.setting_color_jade, JadePalette),
    COBALT("Deep Cobalt", R.string.setting_color_cobalt, CobaltPalette),
    AMETHYST("Radiant Purple", R.string.setting_color_amethyst, AmethystPalette),
    AMBER("Sunset Amber", R.string.setting_color_amber, AmberPalette),
    ROSE("Sakura Rose", R.string.setting_color_rose, RosePalette),
    OCEAN("Nordic Teal", R.string.setting_color_ocean, OceanPalette),
    CRIMSON("Vermilion Coral", R.string.setting_color_crimson, CrimsonPalette),
    SLATE("Minimal Slate", R.string.setting_color_slate, SlatePalette);

    val color: Color get() = palette.swatchPrimary
}

object ThemePreferences {
    private const val PREFS_NAME = "app_oops_theme_prefs"
    private const val KEY_MODE = "theme_mode"
    private const val KEY_ACCENT = "theme_accent"
    private const val KEY_FLOATING_NAV_BAR = "floating_nav_bar"

    private val _themeMode = MutableStateFlow(ThemeMode.SYSTEM)
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    private val _themeAccent = MutableStateFlow(ThemeAccent.DYNAMIC)
    val themeAccent: StateFlow<ThemeAccent> = _themeAccent.asStateFlow()

    private val _isFloatingNavBarEnabled = MutableStateFlow(false)
    val isFloatingNavBarEnabled: StateFlow<Boolean> = _isFloatingNavBarEnabled.asStateFlow()

    fun init(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val modeStr = prefs.getString(KEY_MODE, ThemeMode.SYSTEM.name) ?: ThemeMode.SYSTEM.name
        val accentStr = prefs.getString(KEY_ACCENT, ThemeAccent.DYNAMIC.name) ?: ThemeAccent.DYNAMIC.name

        _themeMode.value = runCatching { ThemeMode.valueOf(modeStr) }.getOrDefault(ThemeMode.SYSTEM)
        _themeAccent.value = runCatching { ThemeAccent.valueOf(accentStr) }.getOrDefault(ThemeAccent.DYNAMIC)
        _isFloatingNavBarEnabled.value = prefs.getBoolean(KEY_FLOATING_NAV_BAR, false)
    }

    fun setThemeMode(context: Context, mode: ThemeMode) {
        _themeMode.value = mode
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_MODE, mode.name).apply()
    }

    fun setThemeAccent(context: Context, accent: ThemeAccent) {
        _themeAccent.value = accent
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(KEY_ACCENT, accent.name).apply()
    }

    fun setFloatingNavBarEnabled(context: Context, enabled: Boolean) {
        _isFloatingNavBarEnabled.value = enabled
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putBoolean(KEY_FLOATING_NAV_BAR, enabled).apply()
    }
}
