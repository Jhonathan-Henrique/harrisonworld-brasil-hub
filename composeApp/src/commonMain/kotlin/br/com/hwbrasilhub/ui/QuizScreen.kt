package br.com.hwbrasilhub.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import br.com.hwbrasilhub.HubState
import br.com.hwbrasilhub.Route
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.quizQuestions
import br.com.hwbrasilhub.data.quizResult
import br.com.hwbrasilhub.theme.Amber
import br.com.hwbrasilhub.theme.Ink
import br.com.hwbrasilhub.theme.Panel
import br.com.hwbrasilhub.theme.PanelHigh
import br.com.hwbrasilhub.theme.SlantBottom

@Composable
fun QuizScreen(state: HubState) {
    var picks by rememberSaveable { mutableStateOf(emptyList<Int>()) }
    val progress by animateFloatAsState(picks.size / quizQuestions.size.toFloat())

    Box(Modifier.fillMaxSize().background(Ink)) {
        AnimatedContent(
            picks,
            transitionSpec = { (fadeIn() + slideInHorizontally { it / 4 }) togetherWith (fadeOut() + slideOutHorizontally { -it / 4 }) },
        ) { current ->
            val question = quizQuestions.getOrNull(current.size)
            if (question == null) {
                Result(state, quizResult(current.mapIndexed { index, pick -> quizQuestions[index].answers[pick] })) { picks = emptyList() }
            } else {
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                        .padding(start = Gutter, end = Gutter, top = statusBarHeight() + 104.dp, bottom = 24.dp + navigationBarHeight()),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(question.text, Modifier.padding(bottom = 16.dp), style = MaterialTheme.typography.displayMedium)
                    question.answers.forEachIndexed { index, answer ->
                        Box(
                            Modifier.fillMaxWidth().heightIn(min = 72.dp).clip(RoundedCornerShape(20.dp)).background(Panel)
                                // Só aceita o toque da pergunta atual, mesmo durante a animação.
                                .clickable(role = Role.Button) { if (picks.size == current.size) picks = current + index }
                                .padding(horizontal = 20.dp, vertical = 16.dp),
                            contentAlignment = Alignment.CenterStart,
                        ) { Text(answer.text, style = MaterialTheme.typography.bodyLarge) }
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(start = 16.dp, end = Gutter, top = statusBarHeight() + 8.dp), verticalAlignment = Alignment.CenterVertically) {
            BackButton(state)
            if (picks.size < quizQuestions.size) {
                Box(Modifier.padding(start = 16.dp).weight(1f).height(8.dp).clip(CircleShape).background(PanelHigh)) {
                    Box(Modifier.fillMaxWidth(progress).height(8.dp).clip(CircleShape).background(Amber))
                }
            }
        }
    }
}

@Composable
private fun Result(state: HubState, game: Game, restart: () -> Unit) {
    val top = statusBarHeight()
    Box(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxWidth().height(top + 330.dp).clip(SlantBottom(0.22f)).background(game.panelBrush())) {
            RemoteImage(game.art.hero, null, Modifier.fillMaxSize().graphicsLayer { alpha = 0.4f }, game.panelBrush())
        }
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(start = Gutter, end = Gutter, top = top + 76.dp, bottom = 24.dp + navigationBarHeight()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            RemoteImage(
                game.art.cover, "Capa de ${game.title}",
                Modifier.graphicsLayer { rotationZ = -3f }.size(208.dp, 312.dp).shadow(28.dp, RoundedCornerShape(22.dp)).clip(RoundedCornerShape(22.dp)),
                game.panelBrush(),
            )
            Text("Seu jogo é", Modifier.padding(top = 26.dp), style = MaterialTheme.typography.bodyLarge)
            Text(game.title, textAlign = TextAlign.Center, style = MaterialTheme.typography.headlineMedium)
            Text(game.hook, Modifier.padding(top = 8.dp, bottom = 24.dp), textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge)
            PrimaryButton("Conhecer o jogo", modifier = Modifier.fillMaxWidth()) { state.open(Route.Detail(game.id)) }
            SecondaryButton("Responder de novo", modifier = Modifier.padding(top = 10.dp).fillMaxWidth(), onClick = restart)
        }
    }
}
