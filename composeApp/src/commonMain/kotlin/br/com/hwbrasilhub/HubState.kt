package br.com.hwbrasilhub

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.Game
import br.com.hwbrasilhub.data.Genre
import br.com.hwbrasilhub.data.Price
import br.com.hwbrasilhub.data.Video

enum class Tab { HOME, GAMES, VIDEOS, COMMUNITY }

sealed interface Route {
    data class Detail(val gameId: Int) : Route
    data class Player(val video: Video) : Route
    data class Shots(val gameId: Int, val index: Int) : Route
    data object Quiz : Route
}

/** Estado do app: navegação, favoritos e dados ao vivo. */
class HubState(private val store: Store) {
    var tab by mutableStateOf(Tab.HOME)
        private set
    private val stack = mutableStateListOf<Route>()
    val route: Route? get() = stack.lastOrNull()
    val depth: Int get() = stack.size
    val canGoBack get() = stack.isNotEmpty() || tab != Tab.HOME

    var query by mutableStateOf("")
    var genre by mutableStateOf<Genre?>(null)
    var onlyFavorites by mutableStateOf(false)

    private var favorites by mutableStateOf(loadIds("favorites"))
    private var wantsPtBr by mutableStateOf(loadIds("ptbr"))

    private val livePrices = mutableStateMapOf<Int, Price>()
    val pricesAreLive get() = livePrices.isNotEmpty()
    var newVideos by mutableStateOf<List<Video>>(emptyList())

    fun selectTab(target: Tab) {
        stack.clear()
        tab = target
    }

    fun open(route: Route) {
        if (this.route != route) stack.add(route)
    }

    fun back() {
        if (stack.isNotEmpty()) stack.removeAt(stack.lastIndex) else tab = Tab.HOME
    }

    fun openFavorites() {
        query = ""
        genre = null
        onlyFavorites = true
        selectTab(Tab.GAMES)
    }

    fun openGenre(target: Genre) {
        query = ""
        genre = target
        onlyFavorites = false
        selectTab(Tab.GAMES)
    }

    fun visibleGames(): List<Game> = Catalog.search(query, genre).filter { !onlyFavorites || isFavorite(it.id) }

    val favoriteCount get() = favorites.size
    fun isFavorite(id: Int) = id in favorites
    fun toggleFavorite(id: Int) {
        favorites = favorites.toggle(id).also { saveIds("favorites", it) }
    }

    val ptBrCount get() = wantsPtBr.size
    fun wantsPtBr(id: Int) = id in wantsPtBr
    fun togglePtBr(id: Int) {
        wantsPtBr = wantsPtBr.toggle(id).also { saveIds("ptbr", it) }
    }

    fun price(id: Int, fallback: Price?): Price? = livePrices[id] ?: fallback
    fun updatePrices(prices: Map<Int, Price>) = livePrices.putAll(prices)

    private fun Set<Int>.toggle(id: Int) = if (id in this) this - id else this + id
    private fun loadIds(key: String) = store.get(key).orEmpty().split(',').mapNotNull { it.toIntOrNull() }.toSet()
    private fun saveIds(key: String, ids: Set<Int>) = store.put(key, ids.joinToString(","))
}
