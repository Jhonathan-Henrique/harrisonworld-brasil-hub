package br.com.hwbrasilhub.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.Route
import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.storeUrl
import br.com.hwbrasilhub.theme.Cyan
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.Panel
import br.com.hwbrasilhub.theme.PanelHigh
import br.com.hwbrasilhub.theme.SlantBottom
import br.com.hwbrasilhub.theme.Snow

@Composable
fun DetailScreen(state: HubState, game: Game) {
    val openUrl = rememberOpenUrl()
    val scroll = rememberScrollState()
    val scrolled by remember { derivedStateOf { scroll.value > 200 } }
    Box(Modifier.fillMaxSize().background(Ink)) {
        Column(Modifier.fillMaxSize().verticalScroll(scroll)) {
            Header(state, game)
            Column(Modifier.padding(horizontal = Gutter)) {
                Text(game.title, style = MaterialTheme.typography.headlineMedium)
                Reviews(game, Modifier.padding(top = 10.dp))
                Text(game.description, Modifier.padding(top = 14.dp), style = MaterialTheme.typography.bodyLarge)
                Facts(game)
            }
            val trailer = Catalog.trailers.find { it.id == game.trailerId }
            if (trailer != null) {
                VideoThumb(trailer, Modifier.padding(start = Gutter, end = Gutter, top = 22.dp).fillMaxWidth().aspectRatio(16f / 9f), RoundedCornerShape(22.dp), 64.dp) {
                    state.open(Route.Player(trailer))
                }
            }
            SectionTitle("Imagens do jogo", Modifier.padding(top = 28.dp))
            LazyRow(contentPadding = PaddingValues(horizontal = Gutter, vertical = 14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                itemsIndexed(game.art.shots) { index, shot ->
                    RemoteImage(
                        shot.thumb, "Imagem ${index + 1} de ${game.title}",
                        Modifier.width(248.dp).aspectRatio(16f / 9f).clip(RoundedCornerShape(18.dp))
                            .clickable(onClickLabel = "Ampliar") { state.open(Route.Shots(game.id, index)) },
                        game.panelBrush(),
                    )
                }
            }
            Languages(state, game)
            if (game.dlcs.isNotEmpty()) {
                val free = game.dlcs.count { it.isFree }
                SectionTitle(
                    if (game.dlcs.size == 1) "Conteúdo extra" else "${game.dlcs.size} conteúdos extras",
                    Modifier.padding(top = 28.dp, bottom = 14.dp),
                    note = if (free == 1) "1 deles é grátis".takeIf { game.dlcs.size > 1 } else "$free deles são grátis",
                )
                Column(Modifier.padding(horizontal = Gutter), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    game.dlcs.forEach { dlc -> DlcRow(dlc, state.price(dlc.id, dlc.price)) { openUrl(storeUrl(dlc.id)) } }
                }
            }
            Box(Modifier.height(130.dp + navigationBarHeight()))
        }
        StatusBarScrim(scrolled, toolbar = 64.dp)
        Row(
            Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = statusBarHeight() + 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            BackButton(state)
            FavoriteButton(state, game)
        }
        BuyBar(state, game, openUrl, Modifier.align(Alignment.BottomCenter))
    }
}

@Composable
private fun Header(state: HubState, game: Game) {
    val top = statusBarHeight()
    Box(Modifier.fillMaxWidth().height(top + 396.dp)) {
        Box(Modifier.fillMaxWidth().height(top + 336.dp).clip(SlantBottom(0.2f)).background(game.panelBrush())) {
            RemoteImage(game.art.hero, null, Modifier.fillMaxSize().graphicsLayer { alpha = 0.38f }, game.panelBrush())
            Box(Modifier.fillMaxSize().background(Brush.horizontalGradient(listOf(Ink.copy(alpha = 0.62f), Color.Transparent))))
        }
        Column(Modifier.padding(start = Gutter, top = top + 76.dp).width(150.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Info("Lançamento", game.release)
            Info("Gênero", game.genreLabel)
            Info("Estúdio", game.studio)
        }
        RemoteImage(
            game.art.cover, "Capa de ${game.title}",
            Modifier.align(Alignment.BottomEnd).padding(end = Gutter + 4.dp, bottom = 28.dp).graphicsLayer { rotationZ = 4f }
                .size(192.dp, 288.dp).shadow(28.dp, RoundedCornerShape(22.dp)).clip(RoundedCornerShape(22.dp)),
            game.panelBrush(),
        )
    }
}

@Composable
private fun Info(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = Snow.copy(alpha = 0.85f))
        Text(value, style = MaterialTheme.typography.titleMedium)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Facts(game: Game) {
    FlowRow(Modifier.padding(top = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        game.facts.forEach { Tag(it) }
    }
}

/** O coração do projeto: mostra que falta o português e deixa o jogador pedir. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Languages(state: HubState, game: Game) {
    val wants = state.wantsPtBr(game.id)
    val background by animateColorAsState(if (wants) Cyan else PanelHigh)
    Column(Modifier.padding(start = Gutter, end = Gutter, top = 16.dp).fillMaxWidth().card().padding(18.dp)) {
        Text("Idiomas", style = MaterialTheme.typography.headlineSmall)
        FlowRow(Modifier.padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            game.languages.forEach { Tag(it) }
        }
        Text(
            if (wants) "Pedido anotado neste aparelho. Sua lista tem ${state.ptBrCount} ${if (state.ptBrCount == 1) "jogo" else "jogos"}."
            else "Ainda sem português. Você jogaria em PT-BR?",
            Modifier.padding(top = 16.dp, bottom = 12.dp), style = MaterialTheme.typography.bodyMedium,
        )
        Row(
            Modifier.fillMaxWidth().height(52.dp).clip(RoundedCornerShape(16.dp)).background(background)
                .toggleable(wants, role = Role.Switch) { state.togglePtBr(game.id) },
            horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically,
        ) {
            val color = if (wants) Ink else Cyan
            Icon(if (wants) Icons.Rounded.Check else Icons.Rounded.Add, null, tint = color)
            Text("Quero em português", Modifier.padding(start = 8.dp), color = color, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun BuyBar(state: HubState, game: Game, openUrl: (String) -> Unit, modifier: Modifier) {
    Box(
        modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color.Transparent, Ink)))
            .padding(start = 16.dp, end = 16.dp, top = 28.dp, bottom = 12.dp + navigationBarHeight()),
    ) {
        Row(
            Modifier.fillMaxWidth().shadow(18.dp, RoundedCornerShape(26.dp)).clip(RoundedCornerShape(26.dp)).background(PanelHigh)
                .padding(start = 18.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PriceLine(state.price(game.id, game.price), "Em ${game.release}", Modifier.weight(1f))
            if (game.upcoming && game.demoId != null) {
                PrimaryButton("Baixar a demo", Icons.AutoMirrored.Rounded.OpenInNew) { openUrl(storeUrl(game.demoId)) }
            } else {
                PrimaryButton("Ver na Steam", Icons.AutoMirrored.Rounded.OpenInNew) { openUrl(game.storeUrl) }
            }
        }
    }
}

@Composable
fun ShotsScreen(state: HubState, game: Game, start: Int) {
    val pager = rememberPagerState(start) { game.art.shots.size }
    Box(Modifier.fillMaxSize().background(Ink)) {
        HorizontalPager(pager, Modifier.fillMaxSize()) { page ->
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                RemoteImage(
                    game.art.shots[page].full, "Imagem ${page + 1} de ${game.title}",
                    Modifier.fillMaxWidth().aspectRatio(16f / 9f), contentScale = ContentScale.Fit,
                )
            }
        }
        BackButton(state, Modifier.padding(start = 16.dp, top = statusBarHeight() + 8.dp))
        Text(
            "${pager.currentPage + 1} de ${game.art.shots.size}",
            Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp + navigationBarHeight()),
            color = Muted, style = MaterialTheme.typography.labelLarge,
        )
    }
}
