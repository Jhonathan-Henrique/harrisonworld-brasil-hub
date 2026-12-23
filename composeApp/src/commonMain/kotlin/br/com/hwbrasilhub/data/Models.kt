package br.com.hwbrasilhub.data

import androidx.compose.ui.graphics.Color

enum class Genre(val label: String) {
    ROGUELIKE("Roguelike"),
    COZY("Cozy/Sim"),
    ACTION("Ação"),
    STRATEGY("Estratégia"),
}

/** Preço em centavos de real, como a API da Steam devolve. */
data class Price(val initial: Int, val final: Int, val discount: Int)

fun formatBrl(cents: Int): String {
    val reais = (cents / 100).toString().reversed().chunked(3).joinToString(".").reversed()
    return "R$ $reais,${(cents % 100).toString().padStart(2, '0')}"
}

data class Dlc(val id: Int, val title: String, val release: String, val price: Price?) {
    val isFree get() = price == null
    val image get() = dlcArt[id]
}

data class Game(
    val id: Int,
    val title: String,
    /** Primeira parte do nome, desenhada cheia no destaque; a segunda sai só no contorno. */
    val headline: Pair<String, String>,
    val hook: String,
    val description: String,
    val genres: Set<Genre>,
    val genreLabel: String,
    val release: String,
    val studio: String,
    val languages: List<String>,
    val facts: List<String>,
    val accent: Color,
    val price: Price?,
    val reviewPercent: Int?,
    val reviewCount: Int,
    val dlcs: List<Dlc> = emptyList(),
    val trailerId: String? = null,
    val demoId: Int? = null,
    val earlyAccess: Boolean = false,
    val upcoming: Boolean = false,
) {
    val art get() = steamArt.getValue(id)
    val storeUrl get() = storeUrl(id)
}

fun storeUrl(appId: Int) = "https://store.steampowered.com/app/$appId/?l=brazilian"

data class Video(
    val id: String,
    val title: String,
    val gameId: Int? = null,
    val duration: String? = null,
    val vertical: Boolean = false,
) {
    val url get() = if (vertical) "https://www.youtube.com/shorts/$id" else "https://www.youtube.com/watch?v=$id"
    val thumb get() = if (vertical) "https://i.ytimg.com/vi/$id/oar2.jpg" else "https://i.ytimg.com/vi/$id/hqdefault.jpg"
}

data class News(val date: String, val title: String, val summary: String, val url: String, val gameId: Int? = null)

/** Ideia de roteiro para criadores brasileiros. São sugestões, não vídeos publicados. */
data class ClipIdea(val gameId: Int, val hook: String, val format: String, val script: String)

data class LanguageShare(val name: String, val percent: Double, val inCatalog: Boolean)
