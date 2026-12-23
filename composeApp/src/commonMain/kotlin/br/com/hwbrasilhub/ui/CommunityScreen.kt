package br.com.hwbrasilhub.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.data.Author
import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.LanguageShare
import br.com.hwbrasilhub.data.Links
import br.com.hwbrasilhub.theme.Amber
import br.com.hwbrasilhub.theme.Cyan
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Line
import br.com.hwbrasilhub.theme.Muted
import br.com.hwbrasilhub.theme.Panel
import br.com.hwbrasilhub.theme.PanelHigh
import br.com.hwbrasilhub.theme.Snow

@Composable
fun CommunityScreen(state: HubState) {
    val openUrl = rememberOpenUrl()
    LazyColumn(
        Modifier.fillMaxSize().imePadding(),
        contentPadding = PaddingValues(start = Gutter, end = Gutter, top = statusBarHeight() + 16.dp, bottom = BottomBarSpace + navigationBarHeight()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text("Comunidade", style = MaterialTheme.typography.displayMedium)
            OutlineText("Brasil", MaterialTheme.typography.displayMedium)
            Text(
                "A HarrisonWorld é uma publicadora japonesa com sede em Tóquio. Leva bons jogos independentes a mais jogadores no mundo todo.",
                Modifier.padding(top = 12.dp), style = MaterialTheme.typography.bodyLarge,
            )
        }
        item { Opportunity { openUrl(Links.SURVEY) } }
        item { CreatorForm() }
        item { Services() }
        item { OfficialLinks(openUrl) }
        item { About(openUrl) }
    }
    StatusBarScrim(true)
}

@Composable
private fun Opportunity(openSource: () -> Unit) {
    Column(Modifier.fillMaxWidth().card().padding(18.dp)) {
        Text("O Brasil já está na Steam. Falta o jogo falar português.", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Parte dos usuários da Steam por idioma. O catálogo já atende os três de baixo.",
            Modifier.padding(top = 8.dp, bottom = 18.dp), color = Muted, style = MaterialTheme.typography.bodyMedium,
        )
        val max = Catalog.languageShares.maxOf { it.percent }
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) { Catalog.languageShares.forEach { ShareBar(it, max) } }
        Text(
            "Fonte: Pesquisa de Hardware e Software da Steam, nov 2026",
            Modifier.padding(top = 14.dp).clip(RoundedCornerShape(8.dp)).clickable(onClick = openSource).padding(vertical = 8.dp),
            color = Muted, style = MaterialTheme.typography.labelSmall,
        )
    }
}

@Composable
private fun ShareBar(share: LanguageShare, max: Double) {
    val value = share.percent.toString().replace('.', ',') + "%"
    val status = if (share.inCatalog) "já tem" else "nenhum jogo ainda"
    Column(Modifier.fillMaxWidth().clearAndSetSemantics { contentDescription = "${share.name}: $value, $status no catálogo" }) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(share.name, style = MaterialTheme.typography.labelLarge)
                Text(status, color = if (share.inCatalog) Muted else Cyan, style = MaterialTheme.typography.labelMedium)
            }
            Text(value, style = MaterialTheme.typography.labelLarge)
        }
        Box(
            Modifier.padding(top = 6.dp).fillMaxWidth((share.percent / max).toFloat()).height(12.dp)
                .clip(RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp)).background(if (share.inCatalog) Line else Cyan),
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CreatorForm() {
    var open by rememberSaveable { mutableStateOf(false) }
    var sent by rememberSaveable { mutableStateOf(false) }
    var name by rememberSaveable { mutableStateOf("") }
    var channel by rememberSaveable { mutableStateOf("") }
    var platform by rememberSaveable { mutableStateOf("YouTube") }
    var gameId by rememberSaveable { mutableStateOf(Catalog.launches.first().id) }

    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(if (open) Panel else Amber).animateContentSize().padding(18.dp)) {
        if (!open) {
            Text("Você cria conteúdo no Brasil?", color = Ink, style = MaterialTheme.typography.headlineSmall)
            Text(
                "Peça uma chave para review e vire criador parceiro.",
                Modifier.padding(top = 6.dp, bottom = 14.dp), color = Ink, style = MaterialTheme.typography.bodyLarge,
            )
            SecondaryButton("Quero ser criador parceiro", Icons.Rounded.VpnKey, Modifier.fillMaxWidth()) { open = true }
        } else if (sent) {
            Icon(Icons.Rounded.CheckCircle, null, Modifier.size(44.dp), tint = Amber)
            Text("Tudo certo, ${name.trim()}!", Modifier.padding(top = 12.dp), style = MaterialTheme.typography.headlineSmall)
            Text(
                "No app final, seu pedido de ${Catalog.game(gameId).title} no $platform chegaria agora à equipe. Neste protótipo, nada foi enviado.",
                Modifier.padding(top = 8.dp, bottom = 16.dp), style = MaterialTheme.typography.bodyLarge,
            )
            SecondaryButton("Fazer outro pedido", modifier = Modifier.fillMaxWidth()) {
                sent = false
                channel = ""
            }
        } else {
            Text("Pedido de chave", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Demonstração: os dados não saem do seu aparelho.",
                Modifier.padding(top = 6.dp, bottom = 12.dp), color = Muted, style = MaterialTheme.typography.bodyMedium,
            )
            Field("Seu nome", name) { name = it }
            Field("Nome ou link do canal", channel, KeyboardType.Uri) { channel = it }
            Text("Onde você publica", Modifier.padding(top = 14.dp, bottom = 8.dp), style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("YouTube", "TikTok", "Twitch", "Instagram").forEach { DarkChip(it, platform == it) { platform = it } }
            }
            Text("Jogo que quer testar", Modifier.padding(top = 16.dp, bottom = 8.dp), style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Catalog.launches.forEach { game ->
                    DarkChip(game.headline.let { "${it.first} ${it.second}" }.replace("Re: ", "Re:"), gameId == game.id) { gameId = game.id }
                }
            }
            val ready = name.isNotBlank() && channel.isNotBlank()
            PrimaryButton("Pedir chave para review", Icons.Rounded.VpnKey, Modifier.padding(top = 20.dp).fillMaxWidth(), enabled = ready) { sent = true }
            if (!ready) Text("Preencha seu nome e seu canal para continuar.", Modifier.padding(top = 8.dp), color = Muted, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun DarkChip(text: String, selected: Boolean, onClick: () -> Unit) =
    Box(Modifier.outlined(if (selected) Amber else Line, RoundedCornerShape(14.dp))) { ChoiceChip(text, selected, onClick) }

@Composable
private fun Field(label: String, value: String, type: KeyboardType = KeyboardType.Text, onChange: (String) -> Unit) {
    OutlinedTextField(
        value, onChange, Modifier.fillMaxWidth().padding(vertical = 4.dp),
        label = { Text(label) }, singleLine = true, shape = RoundedCornerShape(14.dp),
        textStyle = MaterialTheme.typography.bodyLarge,
        keyboardOptions = KeyboardOptions(keyboardType = type, imeAction = ImeAction.Next),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Snow, unfocusedTextColor = Snow, focusedBorderColor = Amber, unfocusedBorderColor = Line,
            focusedLabelColor = Amber, unfocusedLabelColor = Muted, cursorColor = Amber,
        ),
    )
}

@Composable
private fun Services() {
    Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("O que a HarrisonWorld faz", style = MaterialTheme.typography.headlineSmall)
        Catalog.services.forEach { (title, text) ->
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(text, Modifier.padding(top = 4.dp), color = Muted, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun OfficialLinks(openUrl: (String) -> Unit) {
    Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Links oficiais", Modifier.padding(bottom = 4.dp), style = MaterialTheme.typography.headlineSmall)
        listOf(
            Triple("Site global", "hsworld.co.jp", Links.SITE),
            Triple("Curador na Steam", "Todos os jogos recomendados", Links.CURATOR),
            Triple("YouTube", "@HSWOFFICIAL", Links.YOUTUBE),
        ).forEach { (title, note, url) ->
            CardRow(Modifier.card().clickable { openUrl(url) }.padding(18.dp)) {
                Column(Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.labelLarge)
                    Text(note, color = Muted, style = MaterialTheme.typography.bodySmall)
                }
                Icon(Icons.AutoMirrored.Rounded.OpenInNew, null, tint = Amber)
            }
        }
    }
}

@Composable
private fun About(openUrl: (String) -> Unit) {
    Column(Modifier.padding(top = 12.dp).fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(PanelHigh).padding(18.dp)) {
        Text("Criado por ${Author.NAME}", style = MaterialTheme.typography.titleMedium)
        Text(Author.PITCH, Modifier.padding(top = 6.dp), style = MaterialTheme.typography.bodyMedium)
        if (Author.CONTACT_URL.isNotEmpty()) {
            PrimaryButton("Falar comigo", modifier = Modifier.padding(top = 14.dp).fillMaxWidth()) { openUrl(Author.CONTACT_URL) }
        }
        Text(
            "Protótipo conceitual, não é um app oficial. Nomes, imagens e vídeos dos jogos pertencem à HarrisonWorld e aos estúdios.",
            Modifier.padding(top = 14.dp), color = Muted, style = MaterialTheme.typography.bodySmall,
        )
    }
}
