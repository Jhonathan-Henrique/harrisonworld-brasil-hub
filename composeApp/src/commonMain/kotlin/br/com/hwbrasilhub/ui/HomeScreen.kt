package br.com.hwbrasilhub.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.Route
import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.News
import br.com.hwbrasilhub.data.SNAPSHOT_DATE
import br.com.hwbrasilhub.data.storeUrl
import br.com.hwbrasilhub.theme.Amber
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.Panel
import br.com.hwbrasilhub.theme.PanelHigh
import br.com.hwbrasilhub.theme.SlantEnd
import br.com.hwbrasilhub.theme.SlantStart
import br.com.hwbrasilhub.theme.Snow

@Composable
fun HomeScreen(state: HubState) {
    val openUrl = rememberOpenUrl()
    var allNews by rememberSaveable { mutableStateOf(false) }

    val list = rememberLazyListState()
    val scrolled by remember { derivedStateOf { list.firstVisibleItemIndex > 0 || list.firstVisibleItemScrollOffset > 60 } }

    LazyColumn(Modifier.fillMaxSize(), list, contentPadding = PaddingValues(bottom = BottomBarSpace + navigationBarHeight())) {
        item { Hero(state) }
        item {
            SectionTitle(
                "Lançamentos e destaques",
                note = if (state.pricesAreLive) "Preços da Steam Brasil, atualizados agora" else "Preços da Steam Brasil em $SNAPSHOT_DATE",
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = Gutter, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) { items(Catalog.launches, key = { it.id }) { CoverCard(state, it) } }
        }
        item { QuizBanner { state.open(Route.Quiz) } }
        item { DemoBanner(state, Catalog.upcoming, openUrl) }
        item { SectionTitle("Notícias HarrisonWorld", Modifier.padding(top = 32.dp, bottom = 14.dp)) }
        items(if (allNews) Catalog.news else Catalog.news.take(4), key = { it.url }) { NewsRow(it) { openUrl(it.url) } }
        if (!allNews) {
            item { SecondaryButton("Ver todas as notícias", modifier = Modifier.padding(horizontal = Gutter, vertical = 6.dp).fillMaxWidth()) { allNews = true } }
        }
    }
    StatusBarScrim(scrolled)
}

@Composable
private fun Hero(state: HubState) {
    val pager = rememberPagerState { Catalog.featured.size }
    Box {
        HorizontalPager(pager) { page -> HeroPage(state, Catalog.featured[page], pager, page) }
        Row(
            Modifier.fillMaxWidth().padding(start = Gutter, end = Gutter, top = statusBarHeight() + 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text("HarrisonWorld", style = MaterialTheme.typography.titleMedium)
                Text("Brasil Hub", color = Amber, style = MaterialTheme.typography.titleMedium)
            }
            Row(
                Modifier.height(48.dp).clip(CircleShape).background(Ink.copy(alpha = 0.72f))
                    .clickable(role = Role.Button) { state.openFavorites() }
                    .padding(horizontal = 16.dp).semantics { contentDescription = "Meus favoritos: ${state.favoriteCount}" },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Rounded.Favorite, null, Modifier.size(20.dp), tint = Amber)
                Spacer(Modifier.width(8.dp))
                Text("${state.favoriteCount}", style = MaterialTheme.typography.labelLarge)
            }
        }
        Row(Modifier.align(Alignment.BottomStart).padding(start = Gutter, bottom = 26.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Catalog.featured.indices.forEach { index ->
                val current = pager.currentPage == index
                Box(Modifier.size(if (current) 24.dp else 8.dp, 8.dp).clip(CircleShape).background(if (current) Amber else PanelHigh))
            }
        }
    }
}

@Composable
private fun HeroPage(state: HubState, game: Game, pager: PagerState, page: Int) {
    val openUrl = rememberOpenUrl()
    val top = statusBarHeight()
    Box(Modifier.fillMaxWidth().height(top + 552.dp)) {
        // Painel diagonal na cor do jogo, com a arte oficial por baixo da cor.
        Box(
            Modifier.align(Alignment.TopEnd).fillMaxWidth(0.68f).height(top + 364.dp)
                .clip(SlantStart(0.34f)).background(game.panelBrush()),
        ) {
            RemoteImage(game.art.hero, null, Modifier.fillMaxSize().graphicsLayer { alpha = 0.42f }, game.panelBrush())
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Ink.copy(alpha = 0.35f), Color.Transparent, Ink.copy(alpha = 0.55f)))))
        }
        RemoteImage(
            game.art.cover, "Capa de ${game.title}",
            Modifier.align(Alignment.TopEnd).padding(top = top + 76.dp, end = Gutter + 4.dp)
                .graphicsLayer {
                    // A capa se inclina e atrasa um pouco enquanto o dedo desliza.
                    val offset = (pager.currentPage - page) + pager.currentPageOffsetFraction
                    rotationZ = 4f + offset * 14f
                    translationX = offset * 90.dp.toPx()
                }
                .size(176.dp, 264.dp).shadow(24.dp, RoundedCornerShape(20.dp)).clip(RoundedCornerShape(20.dp))
                .clickable(onClickLabel = "Ver detalhes") { state.open(Route.Detail(game.id)) },
            game.panelBrush(),
        )
        Column(Modifier.padding(start = Gutter, top = top + 100.dp).width(176.dp)) {
            Text(game.headline.first, style = MaterialTheme.typography.displayMedium)
            OutlineText(game.headline.second, MaterialTheme.typography.displayMedium)
            Text(game.hook, Modifier.padding(top = 12.dp).width(140.dp), style = MaterialTheme.typography.bodyMedium)
        }
        Column(Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(start = Gutter, end = Gutter, bottom = 54.dp)) {
            Reviews(game)
            PriceLine(state.price(game.id, game.price), "Demo grátis", Modifier.padding(top = 8.dp, bottom = 14.dp), large = true)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PrimaryButton("Ver na Steam", Icons.AutoMirrored.Rounded.OpenInNew, Modifier.weight(1f)) { openUrl(game.storeUrl) }
                SecondaryButton("Detalhes") { state.open(Route.Detail(game.id)) }
            }
        }
    }
}

@Composable
private fun CoverCard(state: HubState, game: Game) {
    Column(Modifier.width(148.dp).clip(RoundedCornerShape(18.dp)).clickable { state.open(Route.Detail(game.id)) }) {
        RemoteImage(game.art.cover, null, Modifier.fillMaxWidth().height(222.dp).clip(RoundedCornerShape(18.dp)), game.panelBrush())
        Text(
            game.title.substringBefore(':').ifBlank { game.title }.let { if (it == "Re") game.title else it },
            Modifier.padding(top = 10.dp), style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis,
        )
        PriceLine(state.price(game.id, game.price), "Em breve", Modifier.padding(top = 4.dp, bottom = 4.dp))
    }
}

@Composable
private fun QuizBanner(onClick: () -> Unit) {
    Box(
        Modifier.padding(horizontal = Gutter, vertical = 8.dp).fillMaxWidth().height(132.dp)
            .clip(RoundedCornerShape(24.dp)).background(PanelHigh).clickable(role = Role.Button, onClick = onClick),
    ) {
        Box(Modifier.fillMaxHeight().fillMaxWidth(0.8f).clip(SlantEnd(0.18f)).background(Amber))
        Icon(Icons.Rounded.SportsEsports, null, Modifier.align(Alignment.CenterEnd).padding(end = 24.dp).size(54.dp), tint = Amber)
        Column(Modifier.fillMaxWidth(0.68f).fillMaxHeight().padding(start = 20.dp), verticalArrangement = Arrangement.Center) {
            Text("Qual jogo é a sua cara?", color = Ink, style = MaterialTheme.typography.headlineSmall)
            Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("3 perguntas rápidas", color = Ink, style = MaterialTheme.typography.labelLarge)
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, Modifier.padding(start = 6.dp).size(18.dp), tint = Ink)
            }
        }
    }
}

@Composable
private fun DemoBanner(state: HubState, game: Game, openUrl: (String) -> Unit) {
    Box(
        Modifier.padding(horizontal = Gutter, vertical = 8.dp).fillMaxWidth().height(228.dp)
            .clip(RoundedCornerShape(24.dp)).clickable { state.open(Route.Detail(game.id)) },
    ) {
        RemoteImage(game.art.hero, null, Modifier.fillMaxSize(), game.panelBrush(), alignment = Alignment.CenterEnd)
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0.1f to Color.Transparent, 0.85f to Ink.copy(alpha = 0.94f))))
        Column(Modifier.align(Alignment.BottomStart).padding(18.dp)) {
            Text(game.title, style = MaterialTheme.typography.titleMedium)
            Text("Chega em ${game.release}, mas a demo já está liberada.", Modifier.padding(top = 4.dp, bottom = 12.dp), style = MaterialTheme.typography.bodyMedium)
            PrimaryButton("Jogar a demo grátis", Icons.AutoMirrored.Rounded.OpenInNew) { openUrl(storeUrl(game.demoId ?: game.id)) }
        }
    }
}

@Composable
private fun NewsRow(news: News, onClick: () -> Unit) {
    val game = news.gameId?.let(Catalog::game)
    CardRow(Modifier.padding(horizontal = Gutter, vertical = 5.dp).card().clickable(onClickLabel = "Abrir notícia", onClick = onClick).padding(10.dp)) {
        if (game != null) {
            RemoteImage(game.art.wide, null, Modifier.size(92.dp).clip(RoundedCornerShape(16.dp)), game.panelBrush())
        } else {
            Box(Modifier.size(92.dp).clip(RoundedCornerShape(16.dp)).background(PanelHigh), contentAlignment = Alignment.Center) {
                Text("HW", color = Amber, style = MaterialTheme.typography.headlineSmall)
            }
        }
        Column(Modifier.weight(1f).padding(start = 14.dp, end = 6.dp)) {
            Text(news.date, color = Muted, style = MaterialTheme.typography.labelSmall)
            Text(news.title, Modifier.padding(vertical = 3.dp), style = MaterialTheme.typography.labelLarge)
            Text(news.summary, color = Muted, style = MaterialTheme.typography.bodySmall)
        }
    }
}
