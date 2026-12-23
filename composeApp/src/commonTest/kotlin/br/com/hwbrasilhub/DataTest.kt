package br.com.hwbrasilhub

import br.com.hwbrasilhub.data.Catalog
import br.com.hwbrasilhub.data.Genre
import br.com.hwbrasilhub.data.Price
import br.com.hwbrasilhub.data.formatBrl
import br.com.hwbrasilhub.data.parseFeed
import br.com.hwbrasilhub.data.parsePrices
import br.com.hwbrasilhub.data.quizQuestions
import br.com.hwbrasilhub.data.quizResult
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DataTest {
    @Test
    fun formataReais() {
        assertEquals("R$ 45,23", formatBrl(4523))
        assertEquals("R$ 6,89", formatBrl(689))
        assertEquals("R$ 1.234,05", formatBrl(123405))
    }

    @Test
    fun lePrecosEIgnoraGratis() {
        val json = """{"1":{"success":true,"data":{"price_overview":{"currency":"BRL","initial":11309,"final":4523,"discount_percent":60}}},
            "2":{"success":true,"data":[]},"3":{"success":false}}"""
        assertEquals(mapOf(1 to Price(11309, 4523, 60)), parsePrices(json))
    }

    @Test
    fun feedSoTrazVideosNovos() {
        fun entry(id: String, date: String, kind: String) =
            "<entry><yt:videoId>$id</yt:videoId><title>A &amp; B</title><link href=\"https://www.youtube.com/$kind$id\"/><published>$date</published></entry>"
        val videos = parseFeed(
            entry("velho", "2026-12-03T12:00:06+00:00", "watch?v=") +
                "\n" + entry("novo", "2027-01-05T12:00:00+00:00", "watch?v=") + entry("curto", "2027-01-06T12:00:00+00:00", "shorts/"),
        )
        assertEquals(listOf("novo", "curto"), videos.map { it.id })
        assertEquals("A & B", videos[0].title)
        assertEquals(listOf(false, true), videos.map { it.vertical })
    }

    @Test
    fun filtraPorGeneroEBusca() {
        assertEquals(listOf(3070450), Catalog.search("", Genre.ACTION).map { it.id })
        assertEquals(listOf(3926160), Catalog.search(" skewer ", null).map { it.id })
        assertTrue(Catalog.search("skewer", Genre.COZY).isEmpty())
        Genre.entries.forEach { assertTrue(Catalog.search("", it).isNotEmpty(), it.label) }
    }

    @Test
    fun referenciasDoCatalogoExistem() {
        val ids = Catalog.news.mapNotNull { it.gameId } + (Catalog.trailers + Catalog.shorts).mapNotNull { it.gameId } + Catalog.clipIdeas.map { it.gameId }
        ids.forEach { Catalog.game(it).art }
        Catalog.games.flatMap { it.dlcs }.forEach { assertTrue(it.image != null, it.title) }
        assertEquals("8 DLCs, 3 grátis", Catalog.game(3148160).facts[1])
        assertEquals(8 to 3, Catalog.game(3148160).dlcs.let { list -> list.size to list.count { it.isFree } })
    }

    @Test
    fun todoCaminhoDoQuizTemResultado() {
        val results = mutableSetOf<Int>()
        for (a in quizQuestions[0].answers) for (b in quizQuestions[1].answers) for (c in quizQuestions[2].answers) {
            results += quizResult(listOf(a, b, c)).id
        }
        // Os 7 jogos lançados precisam ser alcançáveis.
        assertEquals(Catalog.games.filterNot { it.upcoming }.map { it.id }.toSet(), results)
    }
}
