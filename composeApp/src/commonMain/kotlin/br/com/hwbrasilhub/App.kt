package br.com.hwbrasilhub

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.LiveData
import br.com.hwbrasilhub.theme.Amber
import br.com.hwbrasilhub.theme.HubTheme
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.PanelHigh
import br.com.hwbrasilhub.theme.Snow
import br.com.hwbrasilhub.ui.CommunityScreen
import br.com.hwbrasilhub.ui.DetailScreen
import br.com.hwbrasilhub.ui.GamesScreen
import br.com.hwbrasilhub.ui.HomeScreen
import br.com.hwbrasilhub.ui.PlayerScreen
import br.com.hwbrasilhub.ui.QuizScreen
import br.com.hwbrasilhub.ui.ShotsScreen
import br.com.hwbrasilhub.ui.VideosScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun App(store: Store) {
    val state = remember { HubState(store) }

    LaunchedEffect(Unit) {
        val live = LiveData()
        try {
            val videos = launch { state.newVideos = live.newVideos() }
            state.updatePrices(live.prices())
            videos.join()
        } finally {
            live.close()
        }
    }

    HubTheme {
        BackHandler(enabled = state.canGoBack) { state.back() }
        CompositionLocalProvider(LocalContentColor provides Snow) {
            Box(Modifier.fillMaxSize().background(Ink), contentAlignment = Alignment.TopCenter) {
                val saved = rememberSaveableStateHolder()
                // De volta às abas, esquece a rolagem dos jogos: cada visita nova começa do topo.
                LaunchedEffect(state.depth == 0) {
                    if (state.depth == 0) Catalog.games.forEach { saved.removeState("detail-${it.id}") }
                }
                AnimatedContent(
                    targetState = Screen(state.route, state.depth),
                    modifier = Modifier.widthIn(max = 640.dp).fillMaxSize(),
                    transitionSpec = {
                        val forward = targetState.depth >= initialState.depth
                        (fadeIn() + slideInHorizontally { if (forward) it / 5 else -it / 5 }) togetherWith
                            (fadeOut() + slideOutHorizontally { if (forward) -it / 5 else it / 5 })
                    },
                ) { screen ->
                    when (val route = screen.route) {
                        null -> saved.SaveableStateProvider("tabs") { Tabs(state) }
                        // A chave guarda a rolagem do jogo quando se volta de uma imagem ou vídeo.
                        is Route.Detail -> saved.SaveableStateProvider("detail-${route.gameId}") {
                            DetailScreen(state, Catalog.game(route.gameId))
                        }
                        is Route.Player -> PlayerScreen(state, route.video)
                        is Route.Shots -> ShotsScreen(state, Catalog.game(route.gameId), route.index)
                        Route.Quiz -> QuizScreen(state)
                    }
                }
            }
        }
    }
}

private data class Screen(val route: Route?, val depth: Int)

@Composable
private fun Tabs(state: HubState) {
    Box(Modifier.fillMaxSize()) {
        val saved = rememberSaveableStateHolder()
        AnimatedContent(state.tab, transitionSpec = { fadeIn() togetherWith fadeOut() }) { tab ->
            saved.SaveableStateProvider(tab.name) {
                when (tab) {
                    Tab.HOME -> HomeScreen(state)
                    Tab.GAMES -> GamesScreen(state)
                    Tab.VIDEOS -> VideosScreen(state)
                    Tab.COMMUNITY -> CommunityScreen(state)
                }
            }
        }
        Box(
            Modifier.align(Alignment.BottomCenter).fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Ink)))
                .navigationBarsPadding().padding(start = 16.dp, end = 16.dp, top = 28.dp, bottom = 12.dp),
        ) { BottomBar(state) }
    }
}

@Composable
private fun BottomBar(state: HubState) {
    Row(
        Modifier.fillMaxWidth().shadow(18.dp, RoundedCornerShape(26.dp)).clip(RoundedCornerShape(26.dp))
            .background(PanelHigh).padding(8.dp).selectableGroup(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        TabItem(state, Tab.HOME, "Início", Icons.Rounded.Home)
        TabItem(state, Tab.GAMES, "Jogos", Icons.Rounded.SportsEsports)
        TabItem(state, Tab.VIDEOS, "Vídeos", Icons.Rounded.PlayCircle)
        TabItem(state, Tab.COMMUNITY, "Comunidade BR", Icons.Rounded.Groups)
    }
}

@Composable
private fun TabItem(state: HubState, tab: Tab, label: String, icon: ImageVector) {
    val selected = state.tab == tab
    Row(
        Modifier.height(48.dp).clip(RoundedCornerShape(18.dp))
            .background(if (selected) Amber else Color.Transparent)
            .selectable(selected, role = Role.Tab) { state.selectTab(tab) }
            .animateContentSize()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(icon, contentDescription = if (selected) null else label, Modifier.size(24.dp), tint = if (selected) Ink else Muted)
        if (selected) {
            Spacer(Modifier.width(8.dp))
            Text(label, style = MaterialTheme.typography.labelLarge, color = Ink, maxLines = 1)
        }
    }
}
