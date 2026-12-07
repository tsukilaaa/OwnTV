package tv.own.owntv.ui.theme

import androidx.compose.ui.graphics.Color
import tv.own.owntv.core.theme.AccentColor
import tv.own.owntv.core.theme.OwnTVPalette

/**
 * Material 3 tonal palette for OwnTV (teal-seeded). NEUTRAL + secondary/tertiary roles are
 * theme-only; the `primary` roles are seeded per [AccentColor] (default teal == these values).
 *
 * Dark uses a near-black background (#040e0b) so the panel colours pop against
 * the deep dark surface while keeping a subtle green undertone.
 *
 * **The values themselves live in core**, in [OwnTVPalette], because the mobile app renders the
 * same product and a second copy of the hex codes would drift. This file only wraps them in
 * Compose's [Color], which core cannot do — it carries the Compose runtime, not `compose-ui`.
 */

// Brand mark color (the OwnTV play logo) — constant.
val AccentCyan = Color(0xFFE11D48) // IPTV Player (style Cinéma)

// ---------------- DARK (M3 dark over near-black #040e0b) ----------------
val DarkBackground = Color(0xFF0B0B0D) // IPTV Player (style Cinéma) // Option A — nav + inter-panel gap surface
val DarkSurface = Color(0xFF111113) // IPTV Player (style Cinéma)
val DarkSurfaceContainerLowest = Color(0xFF09090B) // IPTV Player (style Cinéma)
val DarkSurfaceContainerLow = Color(0xFF18181B) // IPTV Player (style Cinéma)
val DarkSurfaceContainer = Color(0xFF1F1F23) // IPTV Player (style Cinéma)
val DarkSurfaceContainerHigh = Color(0xFF27272A) // IPTV Player (style Cinéma)
val DarkSurfaceContainerHighest = Color(0xFF323238) // IPTV Player (style Cinéma)
val DarkOnSurface = Color(0xFFF4F4F5) // IPTV Player (style Cinéma)
val DarkOnSurfaceVariant = Color(0xFFC4C4CC) // IPTV Player (style Cinéma)
val DarkOutline = Color(0xFF8B8B94) // IPTV Player (style Cinéma)
val DarkOutlineVariant = Color(0xFF3F3F46) // IPTV Player (style Cinéma)
val DarkSecondary = Color(0xFFD4D4D8) // IPTV Player (style Cinéma)
val DarkOnSecondary = Color(0xFF27272A) // IPTV Player (style Cinéma)
val DarkSecondaryContainer = Color(0xFF3F3F46) // IPTV Player (style Cinéma)
val DarkOnSecondaryContainer = Color(0xFFF4F4F5) // IPTV Player (style Cinéma)
val DarkTertiary = Color(0xFFFDA4AF) // IPTV Player (style Cinéma)
val DarkOnTertiary = Color(0xFF4C0519) // IPTV Player (style Cinéma)
val DarkTertiaryContainer = Color(0xFF881337) // IPTV Player (style Cinéma)
val DarkOnTertiaryContainer = Color(0xFFFFE4E6) // IPTV Player (style Cinéma)
val DarkError = Color(0xFFFFB4AB) // IPTV Player (style Cinéma)

// ---------------- LIGHT (M3 light) ----------------
val LightBackground = Color(OwnTVPalette.LightBackground)
val LightSurface = Color(OwnTVPalette.LightSurface)
val LightSurfaceContainerLowest = Color(OwnTVPalette.LightSurfaceContainerLowest)
val LightSurfaceContainerLow = Color(OwnTVPalette.LightSurfaceContainerLow)
val LightSurfaceContainer = Color(OwnTVPalette.LightSurfaceContainer)
val LightSurfaceContainerHigh = Color(OwnTVPalette.LightSurfaceContainerHigh)
val LightSurfaceContainerHighest = Color(OwnTVPalette.LightSurfaceContainerHighest)
val LightOnSurface = Color(OwnTVPalette.LightOnSurface)
val LightOnSurfaceVariant = Color(OwnTVPalette.LightOnSurfaceVariant)
val LightOutline = Color(OwnTVPalette.LightOutline)
val LightOutlineVariant = Color(OwnTVPalette.LightOutlineVariant)
val LightSecondary = Color(OwnTVPalette.LightSecondary)
val LightOnSecondary = Color(OwnTVPalette.LightOnSecondary)
val LightSecondaryContainer = Color(OwnTVPalette.LightSecondaryContainer)
val LightOnSecondaryContainer = Color(OwnTVPalette.LightOnSecondaryContainer)
val LightTertiary = Color(OwnTVPalette.LightTertiary)
val LightOnTertiary = Color(OwnTVPalette.LightOnTertiary)
val LightTertiaryContainer = Color(OwnTVPalette.LightTertiaryContainer)
val LightOnTertiaryContainer = Color(OwnTVPalette.LightOnTertiaryContainer)
val LightError = Color(OwnTVPalette.LightError)
