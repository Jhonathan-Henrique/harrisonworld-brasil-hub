package br.com.hwbrasilhub.data

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/** Busca preços em reais na Steam e vídeos novos no YouTube. Sem internet, o app usa os dados do Catalog. */
class LiveData(private val client: HttpClient = HttpClient()) {

    suspend fun prices(): Map<Int, Price> = attempt {
        val ids = Catalog.games.flatMap { game -> listOf(game.id) + game.dlcs.map { it.id } }.joinToString(",")
        parsePrices(client.get("https://store.steampowered.com/api/appdetails?appids=$ids&cc=br&filters=price_overview").bodyAsText())
    }.orEmpty()

    suspend fun newVideos(): List<Video> = attempt {
        parseFeed(client.get("https://www.youtube.com/feeds/videos.xml?channel_id=UC6qOIjwPbyhLVm5BFMaFqSg").bodyAsText())
    }.orEmpty()

    fun close() = client.close()

    private suspend fun <T> attempt(block: suspend () -> T): T? = try {
        block()
    } catch (e: CancellationException) {
        throw e
    } catch (_: Exception) {
        null
    }
}

internal fun parsePrices(json: String): Map<Int, Price> = buildMap {
    Json.parseToJsonElement(json).jsonObject.forEach { (id, entry) ->
        // Itens grátis vêm com "data": [] em vez de um objeto.
        val overview = ((entry as? JsonObject)?.get("data") as? JsonObject)?.get("price_overview") as? JsonObject ?: return@forEach
        if (overview["currency"]?.jsonPrimitive?.content != "BRL") return@forEach
        fun field(name: String) = overview.getValue(name).jsonPrimitive.int
        put(id.toInt(), Price(field("initial"), field("final"), field("discount_percent")))
    }
}

private val entryRegex = Regex("<entry>([\\s\\S]*?)</entry>")

/** Só devolve vídeos publicados depois da data em que o catálogo foi montado. */
internal fun parseFeed(xml: String, after: String = "2026-12-23"): List<Video> =
    entryRegex.findAll(xml).mapNotNull { match ->
        val entry = match.groupValues[1]
        fun tag(name: String) = entry.substringAfter("<$name>", "").substringBefore("</$name>")
        val id = tag("yt:videoId")
        if (id.isEmpty() || tag("published") <= after) return@mapNotNull null
        Video(id, tag("title").unescapeXml(), vertical = "/shorts/$id" in entry)
    }.toList()

private fun String.unescapeXml() = replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&#39;", "'").replace("&amp;", "&")
