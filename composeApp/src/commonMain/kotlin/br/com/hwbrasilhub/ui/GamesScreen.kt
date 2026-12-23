package br.com.hwbrasilhub.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.Route
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.Genre
import br.com.hwbrasilhub.theme.Amber
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.Panel
import br.com.hwbrasilhub.theme.Snow

@Composable
fun GamesScreen(state: HubState) {
    val games = state.visibleGames()
    Column(Modifier.fillMaxSize().imePadding()) {
        Row(Modifier.padding(start = Gutter, end = Gutter, top = statusBarHeight() + 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Todos os", style = MaterialTheme.typography.displayMedium)
            OutlineText("jogos", MaterialTheme.typography.displayMedium)
        }
        SearchField(state, Modifier.padding(horizontal = Gutter, vertical = 14.dp))
        Row(
            Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = Gutter),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ChoiceChip("Todos", state.genre == null && !state.onlyFavorites) {
                state.genre = null
                state.onlyFavorites = false
            }
            Genre.entries.forEach { genre ->
                ChoiceChip(genre.label, state.genre == genre) {
                    state.genre = genre
                    state.onlyFavorites = false
                }
            }
            ChoiceChip("Favoritos", state.onlyFavorites) {
                state.genre = null
                state.onlyFavorites = true
            }
        }
        if (games.isEmpty()) {
            EmptyGames(state)
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = Gutter, end = Gutter, top = 16.dp, bottom = BottomBarSpace + navigationBarHeight()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) { items(games, key = { it.id }) { GameCard(state, it, Modifier.animateItem()) } }
        }
    }
}

@Composable
private fun SearchField(state: HubState, modifier: Modifier) {
    val focus = LocalFocusManager.current
    BasicTextField(
        state.query, { state.query = it },
        modifier.fillMaxWidth().semantics { contentDescription = "Buscar jogos" },
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(color = Snow),
        cursorBrush = SolidColor(Amber),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focus.clearFocus() }),
    ) { field ->
        Row(Modifier.clip(RoundedCornerShape(18.dp)).background(Panel).heightIn(min = 54.dp).padding(start = 16.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Rounded.Search, null, Modifier.size(22.dp), tint = Muted)
            Box(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                if (state.query.isEmpty()) Text("Nome, gênero ou estúdio", color = Muted, style = MaterialTheme.typography.bodyLarge)
                field()
            }
            if (state.query.isNotEmpty()) {
                IconButton(onClick = { state.query = "" }) { Icon(Icons.Rounded.Close, "Limpar busca", tint = Snow) }
            }
        }
    }
}

@Composable
private fun GameCard(state: HubState, game: Game, modifier: Modifier) {
    Column(modifier.fillMaxWidth().card().clickable { state.open(Route.Detail(game.id)) }) {
        Box {
            RemoteImage(game.art.wide, null, Modifier.fillMaxWidth().aspectRatio(616f / 353f), game.panelBrush())
            FavoriteButton(state, game, Modifier.align(Alignment.TopEnd).padding(10.dp))
            val badge = when {
                game.upcoming -> "Em breve"
                game.earlyAccess -> "Acesso antecipado"
                else -> null
            }
            if (badge != null) Tag(badge, Ink.copy(alpha = 0.85f), modifier = Modifier.align(Alignment.TopStart).padding(12.dp))
        }
        Box(Modifier.fillMaxWidth().background(game.accent).padding(top = 4.dp))
        Column(Modifier.padding(16.dp)) {
            Text(game.title, style = MaterialTheme.typography.titleMedium)
            Text(game.hook, Modifier.padding(top = 4.dp, bottom = 12.dp), color = Muted, style = MaterialTheme.typography.bodyMedium)
            Reviews(game)
            CardRow(Modifier.padding(top = 12.dp)) {
                PriceLine(state.price(game.id, game.price), "Demo grátis", Modifier.weight(1f))
                Text(game.genreLabel, color = Muted, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Composable
private fun EmptyGames(state: HubState) {
    val noFavorites = state.onlyFavorites && state.favoriteCount == 0
    Column(Modifier.fillMaxWidth().padding(Gutter, 48.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(if (noFavorites) "Você ainda não tem favoritos" else "Nenhum jogo encontrado", style = MaterialTheme.typography.headlineSmall)
        Text(
            if (noFavorites) "Toque no coração de um jogo para guardar aqui." else "Tente outro nome ou limpe os filtros.",
            Modifier.padding(top = 8.dp, bottom = 20.dp), color = Muted, style = MaterialTheme.typography.bodyLarge,
        )
        PrimaryButton("Ver todos os jogos") {
            state.query = ""
            state.genre = null
            state.onlyFavorites = false
        }
    }
}
