package br.com.hwbrasilhub.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.ThumbUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.data.Dlc
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.Price
import br.com.hwbrasilhub.data.Video
import br.com.hwbrasilhub.data.formatBrl
import br.com.hwbrasilhub.theme.Amber
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Line
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.Panel
import br.com.hwbrasilhub.theme.PanelHigh
import br.com.hwbrasilhub.theme.Snow
import coil3.compose.AsyncImage

val Gutter = 20.dp

/** Espaço para a barra flutuante não cobrir o fim das listas. */
val BottomBarSpace = 124.dp

@Composable
fun statusBarHeight(): Dp = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

@Composable
fun navigationBarHeight(): Dp = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

/** Abre um link fora do app. Se o aparelho não tiver navegador, não faz nada em vez de travar. */
@Composable
fun rememberOpenUrl(): (String) -> Unit {
    val handler = LocalUriHandler.current
    return remember(handler) { { url -> runCatching { handler.openUri(url) }.getOrDefault(Unit) } }
}

fun Game.panelBrush() = Brush.verticalGradient(listOf(lerp(accent, Ink, 0.08f), lerp(accent, Ink, 0.62f)))

/** Imagem da internet com o degradê do jogo por baixo: sem conexão, o card continua bonito. */
@Composable
fun RemoteImage(
    url: String?,
    description: String?,
    modifier: Modifier = Modifier,
    background: Brush = Brush.verticalGradient(listOf(PanelHigh, Panel)),
    contentScale: ContentScale = ContentScale.Crop,
    alignment: Alignment = Alignment.Center,
) {
    AsyncImage(url, description, modifier.background(background), contentScale = contentScale, alignment = alignment)
}

@Composable
fun OutlineText(text: String, style: TextStyle, modifier: Modifier = Modifier, color: Color = Snow) {
    val width = with(LocalDensity.current) { 2.6.dp.toPx() }
    // O preenchimento por cima esconde os cruzamentos internos das letras da fonte variável.
    Box(modifier) {
        Text(text, color = color, style = style.copy(drawStyle = Stroke(width, join = StrokeJoin.Round)))
        Text(text, Modifier.clearAndSetSemantics {}, color = Ink, style = style)
    }
}

/** Faixa que impede o conteúdo rolado de se misturar com o relógio e a bateria. */
@Composable
fun StatusBarScrim(visible: Boolean, toolbar: Dp = 0.dp) {
    val alpha by animateFloatAsState(if (visible) 0.94f else 0f)
    Box(Modifier.fillMaxWidth().height(statusBarHeight() + toolbar).background(Ink.copy(alpha = alpha)))
}

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier, note: String? = null) {
    Column(modifier.padding(horizontal = Gutter)) {
        Text(text, Modifier.semantics { heading() }, style = MaterialTheme.typography.headlineSmall)
        if (note != null) Text(note, Modifier.padding(top = 4.dp), color = Muted, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun PrimaryButton(text: String, icon: ImageVector? = null, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) =
    HubButton(text, icon, modifier, if (enabled) Amber else PanelHigh, if (enabled) Ink else Muted, enabled, onClick)

@Composable
fun SecondaryButton(text: String, icon: ImageVector? = null, modifier: Modifier = Modifier, onClick: () -> Unit) =
    HubButton(text, icon, modifier, PanelHigh, Snow, true, onClick)

@Composable
private fun HubButton(text: String, icon: ImageVector?, modifier: Modifier, background: Color, content: Color, enabled: Boolean, onClick: () -> Unit) {
    Row(
        modifier.heightIn(min = 52.dp).clip(RoundedCornerShape(16.dp)).background(background)
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick).padding(horizontal = 18.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Icon(icon, null, Modifier.size(20.dp), tint = content)
            Spacer(Modifier.width(8.dp))
        }
        Text(text, color = content, style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
fun RoundButton(icon: ImageVector, description: String, modifier: Modifier = Modifier, tint: Color = Snow, onClick: () -> Unit) {
    Box(
        modifier.size(48.dp).clip(CircleShape).background(Ink.copy(alpha = 0.72f)).clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { Icon(icon, description, tint = tint) }
}

@Composable
fun BackButton(state: HubState, modifier: Modifier = Modifier) =
    RoundButton(Icons.AutoMirrored.Rounded.ArrowBack, "Voltar", modifier) { state.back() }

@Composable
fun FavoriteButton(state: HubState, game: Game, modifier: Modifier = Modifier) {
    val on = state.isFavorite(game.id)
    Box(
        modifier.size(48.dp).clip(CircleShape).background(Ink.copy(alpha = 0.72f))
            .toggleable(on, role = Role.Switch) { state.toggleFavorite(game.id) },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            if (on) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
            "Favoritar ${game.title}", tint = if (on) Amber else Snow,
        )
    }
}

@Composable
fun ChoiceChip(text: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.heightIn(min = 44.dp).clip(RoundedCornerShape(14.dp)).background(if (selected) Amber else Panel)
            .selectable(selected, role = Role.RadioButton, onClick = onClick).padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, color = if (selected) Ink else Snow, style = MaterialTheme.typography.labelMedium, maxLines = 1) }
}

@Composable
fun Tag(text: String, background: Color = PanelHigh, color: Color = Snow, modifier: Modifier = Modifier) {
    Text(
        text,
        modifier.clip(RoundedCornerShape(8.dp)).background(background).padding(horizontal = 9.dp, vertical = 5.dp),
        color = color, style = MaterialTheme.typography.labelSmall, maxLines = 1,
    )
}

@Composable
fun PriceLine(price: Price?, freeLabel: String, modifier: Modifier = Modifier, large: Boolean = false) {
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        val style = if (large) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleMedium
        if (price == null) {
            Text(freeLabel, style = style, maxLines = 1)
        } else {
            if (price.discount > 0) Tag("-${price.discount}%", Amber, Ink)
            Column {
                if (price.discount > 0) {
                    Text(
                        formatBrl(price.initial), color = Muted, maxLines = 1,
                        style = MaterialTheme.typography.labelSmall.copy(textDecoration = TextDecoration.LineThrough),
                    )
                }
                Text(formatBrl(price.final), style = style, maxLines = 1)
            }
        }
    }
}

@Composable
fun Reviews(game: Game, modifier: Modifier = Modifier) {
    val percent = game.reviewPercent
    val text = when {
        percent != null -> "$percent% de ${game.reviewCount} análises positivas"
        game.upcoming -> "Lançamento em ${game.release}"
        else -> "Recém-lançado, ainda com poucas análises"
    }
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        if (percent != null) {
            Icon(Icons.Rounded.ThumbUp, null, Modifier.size(16.dp), tint = Amber)
            Spacer(Modifier.width(7.dp))
        }
        Text(text, color = Snow, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun VideoThumb(video: Video, modifier: Modifier = Modifier, shape: Shape = RoundedCornerShape(18.dp), playSize: Dp = 44.dp, onClick: () -> Unit) {
    Box(
        modifier.clip(shape).clickable(onClickLabel = "Assistir", role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        RemoteImage(video.thumb, null, Modifier.matchParentSize())
        Box(Modifier.size(playSize).clip(CircleShape).background(Ink.copy(alpha = 0.78f)), contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.PlayArrow, "Assistir ${video.title}", Modifier.size(playSize * 0.62f), tint = Amber)
        }
        if (video.duration != null) Tag(video.duration, Ink.copy(alpha = 0.85f), modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp))
    }
}

@Composable
fun DlcRow(dlc: Dlc, price: Price?, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Panel).clickable(onClick = onClick).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        RemoteImage(dlc.image, null, Modifier.size(108.dp, 51.dp).clip(RoundedCornerShape(10.dp)))
        Column(Modifier.weight(1f)) {
            Text(dlc.title, style = MaterialTheme.typography.labelLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(dlc.release, color = Muted, style = MaterialTheme.typography.bodySmall)
        }
        if (dlc.isFree) Tag("Grátis", Amber, Ink) else if (price != null) Text(formatBrl(price.final), style = MaterialTheme.typography.labelLarge)
    }
}

fun Modifier.card() = clip(RoundedCornerShape(22.dp)).background(Panel)

fun Modifier.outlined(color: Color = Line, shape: Shape = RoundedCornerShape(16.dp)) = border(1.dp, color, shape)

@Composable
fun CardRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) =
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, content = content)
