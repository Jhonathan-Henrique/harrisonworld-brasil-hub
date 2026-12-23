package br.com.hwbrasilhub.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import br.com.hwbrasilhub.res.Res
import br.com.hwbrasilhub.res.roboto_flex
import org.jetbrains.compose.resources.Font

val Ink = Color(0xFF0E1015)
val Panel = Color(0xFF1A1D26)
val PanelHigh = Color(0xFF262B38)
val Line = Color(0xFF333A4A)
val Snow = Color(0xFFF3F4F7)
val Muted = Color(0xFFA3ABBD)
val Amber = Color(0xFFFFB800)
val Cyan = Color(0xFF00E5FF)

@OptIn(ExperimentalTextApi::class)
@Composable
private fun flex(weight: Int, width: Float) = Font(
    Res.font.roboto_flex,
    weight = FontWeight(weight),
    variationSettings = FontVariation.Settings(FontVariation.weight(weight), FontVariation.width(width)),
)

@Composable
fun HubTheme(content: @Composable () -> Unit) {
    // Uma só fonte variável: larga e pesada nos títulos, normal no texto.
    val display = FontFamily(flex(850, 135f))
    val body = FontFamily(flex(400, 100f), flex(600, 100f), flex(700, 104f))
    val heavy = FontWeight(850)
    val semi = FontWeight(600)

    fun title(size: Int, line: Int) = TextStyle(fontFamily = display, fontWeight = heavy, fontSize = size.sp, lineHeight = line.sp, letterSpacing = (-0.3).sp)
    fun text(size: Int, line: Int, weight: FontWeight = FontWeight.Normal) =
        TextStyle(fontFamily = body, fontWeight = weight, fontSize = size.sp, lineHeight = line.sp)

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Amber, onPrimary = Ink, secondary = Cyan, onSecondary = Ink,
            background = Ink, onBackground = Snow, surface = Panel, onSurface = Snow,
            surfaceVariant = PanelHigh, onSurfaceVariant = Muted, outline = Line,
        ),
        typography = Typography(
            displayMedium = title(32, 35),
            headlineMedium = title(25, 29),
            headlineSmall = title(20, 25),
            titleMedium = title(15, 19),
            bodyLarge = text(16, 24),
            bodyMedium = text(14, 21),
            bodySmall = text(13, 18),
            labelLarge = text(15, 20, FontWeight.Bold),
            labelMedium = text(13, 17, semi),
            labelSmall = text(12, 15, semi),
        ),
        content = content,
    )
}

/** Corte diagonal que se repete no app inteiro. [lean] é quanto a borda esquerda se inclina (fração da largura). */
class SlantStart(private val lean: Float) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density) = Outline.Generic(
        Path().apply {
            moveTo(size.width * lean, 0f)
            lineTo(size.width, 0f)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        },
    )
}

/** Espelho do [SlantStart]: a borda inclinada fica à direita. */
class SlantEnd(private val lean: Float) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density) = Outline.Generic(
        Path().apply {
            lineTo(size.width, 0f)
            lineTo(size.width * (1 - lean), size.height)
            lineTo(0f, size.height)
            close()
        },
    )
}

/** Painel com a borda de baixo inclinada, usado no topo da tela de detalhes. */
class SlantBottom(private val lean: Float) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density) = Outline.Generic(
        Path().apply {
            lineTo(size.width, 0f)
            lineTo(size.width, size.height * (1 - lean))
            lineTo(0f, size.height)
            close()
        },
    )
}
