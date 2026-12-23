package br.com.hwbrasilhub.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.Route
import br.com.hwbrasilhub.YouTubePlayer
import br.com.hwbrasilhub.data.Author
import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.ClipIdea
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.Links
import br.com.hwbrasilhub.data.Video
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.Snow

@Composable
fun VideosScreen(state: HubState) {
    val openUrl = rememberOpenUrl()
    val trailers = state.newVideos.filter { !it.vertical } + Catalog.trailers
    val shorts = state.newVideos.filter { it.vertical } + Catalog.shorts
    val play = { video: Video -> state.open(Route.Player(video)) }

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = BottomBarSpace + navigationBarHeight())) {
        item {
            Row(Modifier.padding(start = Gutter, end = Gutter, top = statusBarHeight() + 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Dê o", style = MaterialTheme.typography.displayMedium)
                OutlineText("play", MaterialTheme.typography.displayMedium)
            }
        }
        item {
            val latest = trailers.first()
            Column(Modifier.padding(horizontal = Gutter, vertical = 16.dp).fillMaxWidth().card()) {
                VideoThumb(latest, Modifier.fillMaxWidth().aspectRatio(16f / 9f), RoundedCornerShape(22.dp), 64.dp) { play(latest) }
                Text(latest.title, Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium)
            }
        }
        item {
            LazyRow(contentPadding = PaddingValues(horizontal = Gutter), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(trailers.drop(1), key = { it.id }) { video ->
                    Column(Modifier.width(224.dp)) {
                        VideoThumb(video, Modifier.fillMaxWidth().aspectRatio(16f / 9f)) { play(video) }
                        Text(video.title, Modifier.padding(top = 8.dp), style = MaterialTheme.typography.labelMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
        item { SectionTitle("Shorts do canal oficial", Modifier.padding(top = 30.dp, bottom = 14.dp)) }
        item { VerticalRow(shorts, play) }
        if (Author.videos.isNotEmpty()) {
            item { SectionTitle("Vídeos de ${Author.NAME}", Modifier.padding(top = 30.dp, bottom = 14.dp), note = "Conteúdo em português feito para estes jogos") }
            item { VerticalRow(Author.videos, play) }
        }
        item {
            SectionTitle(
                "Criadores BR", Modifier.padding(top = 30.dp, bottom = 14.dp),
                note = "Roteiros prontos para cortes verticais. Escolha um, grave e poste no Shorts, Reels ou TikTok.",
            )
        }
        item {
            LazyRow(contentPadding = PaddingValues(horizontal = Gutter), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(Catalog.clipIdeas) { idea -> IdeaCard(idea, Catalog.game(idea.gameId)) { state.open(Route.Detail(idea.gameId)) } }
            }
        }
        item {
            PrimaryButton("Abrir o canal no YouTube", Icons.AutoMirrored.Rounded.OpenInNew, Modifier.padding(horizontal = Gutter, vertical = 26.dp).fillMaxWidth()) {
                openUrl(Links.YOUTUBE)
            }
        }
    }
    StatusBarScrim(true)
}

@Composable
private fun VerticalRow(videos: List<Video>, play: (Video) -> Unit) {
    LazyRow(contentPadding = PaddingValues(horizontal = Gutter), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(videos, key = { it.id }) { video ->
            Column(Modifier.width(136.dp)) {
                VideoThumb(video, Modifier.fillMaxWidth().aspectRatio(9f / 16f)) { play(video) }
                Text(video.title, Modifier.padding(top = 8.dp), style = MaterialTheme.typography.labelMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun IdeaCard(idea: ClipIdea, game: Game, onClick: () -> Unit) {
    Box(Modifier.width(232.dp).height(380.dp).clip(RoundedCornerShape(24.dp)).background(game.panelBrush()).clickable(onClickLabel = "Ver o jogo", onClick = onClick)) {
        RemoteImage(game.art.cover, null, Modifier.fillMaxSize(), game.panelBrush())
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0f to Ink.copy(alpha = 0.25f), 0.3f to Color.Transparent, 0.62f to Ink.copy(alpha = 0.93f))))
        Tag(idea.format, Ink.copy(alpha = 0.85f), modifier = Modifier.padding(14.dp))
        Column(Modifier.align(Alignment.BottomStart).padding(16.dp)) {
            Text(idea.hook, style = MaterialTheme.typography.titleMedium)
            Text(idea.script, Modifier.padding(top = 8.dp), color = Snow.copy(alpha = 0.88f), style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun PlayerScreen(state: HubState, video: Video) {
    val openUrl = rememberOpenUrl()
    val game = video.gameId?.let(Catalog::game)
    Column(Modifier.fillMaxSize().background(Ink).padding(top = statusBarHeight() + 8.dp)) {
        BackButton(state, Modifier.padding(start = 16.dp, bottom = 12.dp))
        val player = if (video.vertical) {
            Modifier.weight(1f).align(Alignment.CenterHorizontally).aspectRatio(9f / 16f, matchHeightConstraintsFirst = true).clip(RoundedCornerShape(22.dp))
        } else {
            Modifier.fillMaxWidth().aspectRatio(16f / 9f)
        }
        YouTubePlayer(video.id, player)
        Column(
            (if (video.vertical) Modifier else Modifier.weight(1f).verticalScroll(rememberScrollState()))
                .padding(start = Gutter, end = Gutter, top = 16.dp, bottom = 14.dp + navigationBarHeight()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(video.title, style = if (video.vertical) MaterialTheme.typography.titleMedium else MaterialTheme.typography.headlineSmall)
            if (game != null) {
                CardRow(Modifier.card().clickable { state.open(Route.Detail(game.id)) }.padding(10.dp)) {
                    RemoteImage(game.art.cover, null, Modifier.size(48.dp, 72.dp).clip(RoundedCornerShape(10.dp)), game.panelBrush())
                    Column(Modifier.weight(1f).padding(horizontal = 14.dp)) {
                        Text(game.title, style = MaterialTheme.typography.labelLarge, maxLines = 2)
                        Text(game.genreLabel, color = Muted, style = MaterialTheme.typography.bodySmall)
                    }
                    PriceLine(state.price(game.id, game.price), "Em breve")
                }
            }
            SecondaryButton("Abrir no YouTube", Icons.AutoMirrored.Rounded.OpenInNew, Modifier.fillMaxWidth()) { openUrl(video.url) }
        }
    }
}
