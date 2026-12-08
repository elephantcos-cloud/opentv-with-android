package com.opentv.app

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.opentv.app.ui.ChannelListScreen
import com.opentv.app.ui.HomeScreen
import com.opentv.app.ui.NowPlayingBar
import com.opentv.app.ui.PlayerScreen
import com.opentv.app.ui.theme.Bg

@Composable
fun OpenTvApp(vm: MainViewModel, inPip: Boolean, onEnterPip: () -> Unit) {
    val screen = vm.current
    val playback = vm.playback

    BackHandler(enabled = vm.stack.size > 1) { vm.back() }

    // Playback was stopped while the player was showing: leave it.
    LaunchedEffect(screen, playback.hasSession) {
        if (screen is Screen.Player && !playback.hasSession) vm.back()
    }

    if (screen is Screen.Player) {
        PlayerScreen(vm, inPip = inPip, onBack = { vm.back() }, onEnterPip = onEnterPip)
    } else {
        Column(Modifier.fillMaxSize().background(Bg).systemBarsPadding()) {
            Box(Modifier.weight(1f)) {
                when (screen) {
                    Screen.Home -> HomeScreen(vm)
                    else -> ChannelListScreen(vm, screen)
                }
            }
            if (playback.hasSession) {
                NowPlayingBar(
                    title = playback.channel?.name ?: "Loading…",
                    onOpen = { vm.navigate(Screen.Player) },
                    onClose = { playback.stop() },
                )
            }
        }
    }
}
