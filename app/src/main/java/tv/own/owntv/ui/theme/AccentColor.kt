package tv.own.owntv.ui.theme

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import tv.own.owntv.R
import tv.own.owntv.core.theme.AccentColor
import tv.own.owntv.core.theme.roles

/**
 * The display label each [AccentColor] carries, and its tonal palette as Compose colours.
 *
 * The tonal values live in core (`AccentColor.roles(isDark)`) so the mobile app seeds its scheme
 * from the same table; only the label — a resource, and therefore per-app — is here. Neutrals
 * (background, surface containers, text, outline) are theme-only and live in [OwnTVColors].
 */
val AccentColor.labelRes: Int
    @StringRes get() = when (this) {
        AccentColor.TEAL -> R.string.settings_accent_teal
        AccentColor.BLUE -> R.string.settings_accent_blue
        AccentColor.VIOLET -> R.string.settings_accent_violet
        AccentColor.GREEN -> R.string.settings_accent_green
        AccentColor.AMBER -> R.string.settings_accent_amber
    }

// IPTV Player : le préréglage par défaut (TEAL) devient le rouge framboise du style « Cinéma ».
// Les autres préréglages et la couleur personnalisée restent ceux d'OwnTV.
fun AccentColor.primary(isDark: Boolean) =
    if (this == AccentColor.TEAL) Color(if (isDark) 0xFFE11D48 else 0xFFBE123C) else Color(roles(isDark).primary)
fun AccentColor.onPrimary(isDark: Boolean) =
    if (this == AccentColor.TEAL) Color(0xFFFFFFFF) else Color(roles(isDark).onPrimary)
fun AccentColor.primaryContainer(isDark: Boolean) =
    if (this == AccentColor.TEAL) Color(if (isDark) 0xFF881337 else 0xFFFFE4E6) else Color(roles(isDark).primaryContainer)
fun AccentColor.onPrimaryContainer(isDark: Boolean) =
    if (this == AccentColor.TEAL) Color(if (isDark) 0xFFFFE4E6 else 0xFF4C0519) else Color(roles(isDark).onPrimaryContainer)
