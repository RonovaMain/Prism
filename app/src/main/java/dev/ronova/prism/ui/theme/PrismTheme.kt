package dev.ronova.prism.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.ronova.prism.data.AppTheme

val PrismCyan = Color(0xFF5CE1FF)
val PrismViolet = Color(0xFF8B7BFF)
val PrismPink = Color(0xFFFF6FD0)
val PrismAmber = Color(0xFFFFC857)

/** Фирменный перелив призмы (только в темах Prism). */
fun prismBrush(): Brush = Brush.linearGradient(listOf(PrismCyan, PrismViolet, PrismPink, PrismAmber))

@Immutable
data class GlassTokens(
    val dark: Boolean,
    val background: Color,
    val text: Color,
    val textDim: Color,
    val fillTop: Color,
    val fillBottom: Color,
    val rimBright: Color,
    val rimDim: Color,
    val highlight: Color,
    val shadow: Color,
    val scrim: Color,
    val accent: Color,
    /** Подложка для меню и панелей, чтобы текст читался поверх любого фона. */
    val menuBase: Color,
    /** Минималистичная тема: без перелива и цветных пятен на фоне; в режиме стекла «Выкл» — сплошные плоские поверхности. */
    val flat: Boolean = false,
    /** Фирменная тема: перелив призмы, дрейфующий фон и Liquid Glass. */
    val brand: Boolean = false,
    /** Карточки и панели (только плоские темы). */
    val surface: Color = Color.Transparent,
    /** Кнопки, чипы, меню: на ступень светлее/темнее карточки (только плоские темы). */
    val surfaceHigh: Color = Color.Transparent,
    /** Тонкая обводка (только плоские темы). */
    val outline: Color = Color.Transparent,
    /** Цвет текста и значков на акцентной заливке. */
    val onAccent: Color = Color.White,
)

/** Радиус скругления: [glass] в фирменных темах, [flat] (меньше и строже) в минималистичных. */
fun GlassTokens.cr(glass: Int, flat: Int): Dp = (if (this.flat) flat else glass).dp

// ------------------------------------------------------------------ фирменные темы (Liquid Glass)

val DarkGlass = GlassTokens(
    dark = true,
    background = Color(0xFF07070D),
    text = Color.White,
    textDim = Color.White.copy(alpha = 0.66f),
    fillTop = Color.White.copy(alpha = 0.17f),
    fillBottom = Color.White.copy(alpha = 0.06f),
    rimBright = Color.White.copy(alpha = 0.85f),
    rimDim = Color.White.copy(alpha = 0.10f),
    highlight = Color.White.copy(alpha = 0.20f),
    shadow = Color.Black.copy(alpha = 0.55f),
    scrim = Color.Black.copy(alpha = 0.55f),
    accent = Color(0xFFA99BFF),
    menuBase = Color(0xFF14121F).copy(alpha = 0.72f),
    brand = true,
    onAccent = Color.Black,
)

val LightGlass = GlassTokens(
    dark = false,
    background = Color(0xFFEEEBF8),
    text = Color(0xFF15121F),
    textDim = Color(0xFF15121F).copy(alpha = 0.60f),
    fillTop = Color.White.copy(alpha = 0.78f),
    fillBottom = Color.White.copy(alpha = 0.46f),
    rimBright = Color.White,
    rimDim = Color.White.copy(alpha = 0.50f),
    highlight = Color.White.copy(alpha = 0.90f),
    shadow = Color(0xFF3B2F7A).copy(alpha = 0.28f),
    scrim = Color(0xFF15121F).copy(alpha = 0.35f),
    accent = Color(0xFF5B49E8),
    menuBase = Color(0xFFFFFFFF).copy(alpha = 0.55f),
    brand = true,
    onAccent = Color.White,
)

// ------------------------------------------------------------------ минималистичные темы

private fun flatTokens(
    dark: Boolean,
    background: Long,
    surface: Long,
    surfaceHigh: Long,
    outline: Long,
    text: Long,
    accent: Long,
    onAccent: Long,
): GlassTokens {
    val textColor = Color(text)
    val surfaceColor = Color(surface)
    val surfaceHighColor = Color(surfaceHigh)
    // Стеклянные цвета (режимы «Лёгкое» и «Полное»): без цветных переливов, только нейтральный блик и тень в тон темы.
    // Плоский вид (режим «Выкл») берёт surface / surfaceHigh / outline.
    return GlassTokens(
        dark = dark,
        background = Color(background),
        text = textColor,
        textDim = textColor.copy(alpha = 0.60f),
        fillTop = Color.White.copy(alpha = if (dark) 0.15f else 0.78f),
        fillBottom = Color.White.copy(alpha = if (dark) 0.05f else 0.46f),
        rimBright = Color.White.copy(alpha = if (dark) 0.70f else 1f),
        rimDim = Color.White.copy(alpha = if (dark) 0.10f else 0.50f),
        highlight = Color.White.copy(alpha = if (dark) 0.18f else 0.90f),
        shadow = if (dark) Color.Black.copy(alpha = 0.50f) else textColor.copy(alpha = 0.22f),
        scrim = Color.Black.copy(alpha = if (dark) 0.60f else 0.35f),
        accent = Color(accent),
        menuBase = surfaceHighColor.copy(alpha = 0.80f),
        flat = true,
        brand = false,
        surface = surfaceColor,
        surfaceHigh = surfaceHighColor,
        outline = Color(outline),
        onAccent = Color(onAccent),
    )
}

/** По умолчанию: тёмный пепельный фон и коралловый акцент. */
val AshTokens = flatTokens(
    dark = true,
    background = 0xFF1B1B1E, surface = 0xFF252529, surfaceHigh = 0xFF303036, outline = 0xFF38383F,
    text = 0xFFF1F1F3, accent = 0xFFFF7A6B, onAccent = 0xFF2B1411,
)

/** Светлая: кремово-жёлтый фон и коралловый акцент. */
val CreamTokens = flatTokens(
    dark = false,
    background = 0xFFF9F1DA, surface = 0xFFFFFAEC, surfaceHigh = 0xFFEFE4C3, outline = 0xFFE3D6AE,
    text = 0xFF2B2519, accent = 0xFFE4533F, onAccent = 0xFFFFFFFF,
)

/** Чёрная для AMOLED-экранов. */
val AmoledTokens = flatTokens(
    dark = true,
    background = 0xFF000000, surface = 0xFF0D0D0F, surfaceHigh = 0xFF1A1A1D, outline = 0xFF242428,
    text = 0xFFF2F2F3, accent = 0xFFFF7A6B, onAccent = 0xFF2B1411,
)

val OceanTokens = flatTokens(
    dark = true,
    background = 0xFF0E151C, surface = 0xFF161F29, surfaceHigh = 0xFF212D3A, outline = 0xFF2A3847,
    text = 0xFFEAF1F8, accent = 0xFF4DA3FF, onAccent = 0xFF04182B,
)

val ForestTokens = flatTokens(
    dark = true,
    background = 0xFF0F1611, surface = 0xFF17211A, surfaceHigh = 0xFF223027, outline = 0xFF2B3B31,
    text = 0xFFEBF5EE, accent = 0xFF56C788, onAccent = 0xFF04210F,
)

val LavenderTokens = flatTokens(
    dark = true,
    background = 0xFF14121A, surface = 0xFF1D1A26, surfaceHigh = 0xFF292536, outline = 0xFF342F44,
    text = 0xFFF0EEF8, accent = 0xFFA68BFF, onAccent = 0xFF150B33,
)

val RoseTokens = flatTokens(
    dark = true,
    background = 0xFF191215, surface = 0xFF231A1E, surfaceHigh = 0xFF30232A, outline = 0xFF3C2C34,
    text = 0xFFF8EEF1, accent = 0xFFFF6B97, onAccent = 0xFF330814,
)

/** Цвета темы; для SYSTEM берётся тёмная или кремовая в зависимости от настройки системы. */
fun tokensFor(theme: AppTheme, systemDark: Boolean): GlassTokens = when (theme) {
    AppTheme.DEFAULT -> AshTokens
    AppTheme.CREAM -> CreamTokens
    AppTheme.AMOLED -> AmoledTokens
    AppTheme.OCEAN -> OceanTokens
    AppTheme.FOREST -> ForestTokens
    AppTheme.LAVENDER -> LavenderTokens
    AppTheme.ROSE -> RoseTokens
    AppTheme.PRISM -> DarkGlass
    AppTheme.PRISM_LIGHT -> LightGlass
    AppTheme.SYSTEM -> if (systemDark) AshTokens else CreamTokens
}

/**
 * Цвета элементов поверх видео: стекло в плеере всегда тёмное. В фирменных темах — как раньше,
 * в остальных — то же стекло, но с акцентом выбранной темы и без перелива.
 */
fun playerTokens(app: GlassTokens): GlassTokens =
    if (app.brand) DarkGlass else DarkGlass.copy(accent = app.accent, onAccent = app.onAccent, brand = false)

val LocalGlass = staticCompositionLocalOf { AshTokens }

private val PrismTypography = Typography(
    displaySmall = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 34.sp, lineHeight = 38.sp, letterSpacing = (-1).sp),
    headlineMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 32.sp, letterSpacing = (-0.5).sp),
    headlineSmall = TextStyle(fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 28.sp, letterSpacing = (-0.4).sp),
    titleLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 24.sp, letterSpacing = (-0.2).sp),
    titleMedium = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 20.sp),
    titleSmall = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp),
    bodyLarge = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp),
    labelMedium = TextStyle(fontWeight = FontWeight.Medium, fontSize = 12.sp, lineHeight = 16.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 14.sp),
)

@Composable
fun resolveTokens(theme: AppTheme): GlassTokens = tokensFor(theme, isSystemInDarkTheme())

@Composable
fun PrismTheme(theme: AppTheme, content: @Composable () -> Unit) {
    val tokens = resolveTokens(theme)
    val scheme = if (tokens.dark) {
        darkColorScheme(
            primary = tokens.accent,
            onPrimary = tokens.onAccent,
            background = tokens.background,
            onBackground = tokens.text,
            surface = tokens.background,
            onSurface = tokens.text,
            onSurfaceVariant = tokens.textDim,
        )
    } else {
        lightColorScheme(
            primary = tokens.accent,
            onPrimary = tokens.onAccent,
            background = tokens.background,
            onBackground = tokens.text,
            surface = tokens.background,
            onSurface = tokens.text,
            onSurfaceVariant = tokens.textDim,
        )
    }
    CompositionLocalProvider(LocalGlass provides tokens) {
        MaterialTheme(colorScheme = scheme, typography = PrismTypography) {
            CompositionLocalProvider(LocalContentColor provides tokens.text) {
                content()
            }
        }
    }
}
