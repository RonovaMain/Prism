package dev.ronova.prism.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.ronova.prism.ui.glass.LocalGlassMode
import dev.ronova.prism.ui.glass.LocalGlassShadows
import dev.ronova.prism.ui.screens.HomeScreen
import dev.ronova.prism.ui.screens.PlayerScreen
import dev.ronova.prism.ui.theme.LocalGlass
import dev.ronova.prism.ui.theme.PrismTheme
import dev.ronova.prism.ui.theme.playerTokens

@Composable
fun PrismRoot(vm: PrismViewModel, onFinish: () -> Unit) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    PrismTheme(settings.theme) {
        val app = LocalGlass.current
        val player = remember(app) { playerTokens(app) }
        Box(Modifier.fillMaxSize()) {
            // Библиотека остаётся под плеером (чтобы не терять положение списка), но фон при этом не анимируется
            CompositionLocalProvider(
                LocalGlassMode provides settings.glassMode,
                LocalGlassShadows provides settings.uiShadows,
            ) {
                HomeScreen(vm, animate = vm.playRequest == null)
            }
            vm.playRequest?.let { request ->
                key(request) {
                    // В плеере всегда тёмное стекло с акцентом темы; тени — отдельная настройка (по умолчанию выключены)
                    CompositionLocalProvider(
                        LocalGlass provides player,
                        LocalGlassMode provides settings.glassMode,
                        LocalGlassShadows provides settings.playerShadows,
                    ) {
                        PlayerScreen(vm, request) {
                            vm.closePlayer()
                            if (vm.finishOnExit) onFinish()
                        }
                    }
                }
            }
        }
    }
}
