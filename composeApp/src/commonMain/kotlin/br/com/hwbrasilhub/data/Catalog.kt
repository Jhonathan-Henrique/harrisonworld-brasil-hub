package br.com.hwbrasilhub.data

import androidx.compose.ui.graphics.Color

/**
 * Dados conferidos em 23/12/2026 nas páginas oficiais:
 * hsworld.co.jp, Steam (curador 45584179) e YouTube (@HSWOFFICIAL).
 * Preços e vídeos são atualizados pela internet quando o app abre (ver LiveData.kt).
 */
const val SNAPSHOT_DATE = "23/12/2026"

object Links {
    const val SITE = "https://www.hsworld.co.jp/"
    const val CURATOR = "https://store.steampowered.com/curator/45584179/"
    const val YOUTUBE = "https://www.youtube.com/@HSWOFFICIAL"
    const val SURVEY = "https://store.steampowered.com/hwsurvey/Steam-Hardware-Software-Survey-Welcome-to-Steam"
}

/** Edite aqui: seu nome, seu contato e os vídeos que você gravou. */
object Author {
    const val NAME = "Jhonathan"
    const val PITCH = "Criador de conteúdo no Brasil. Fiz este protótipo para mostrar como o catálogo pode chegar aos jogadores daqui."

    /** Link de contato (WhatsApp, LinkedIn, portfólio...). Vazio = o botão não aparece. */
    const val CONTACT_URL = ""

    /**
     * Seus vídeos sobre os jogos. Vazio = a seção não aparece. Exemplo:
     * Video(id = "CODIGO_DO_YOUTUBE", title = "Meu vídeo", gameId = 3926160, vertical = true)
     */
    val videos: List<Video> = emptyList()
}

object Catalog {
    val games: List<Game> = listOf(
        Game(
            id = 3148160,
            title = "Dragon Song Tavern: Cozy & Adventurous",
            headline = "Dragon Song" to "Tavern",
            hook = "Sua taverna, seu dragão, sua ilha",
            description = "Toque uma taverna em uma ilha encantadora ao lado de um dragão companheiro. " +
                "Receba todo tipo de cliente, encontre unicórnios, enfrente Elementais Gigantes e saia em aventura quando a Canção do Dragão chamar.",
            genres = setOf(Genre.COZY),
            genreLabel = "RPG, simulação, cozy",
            release = "24 set 2025",
            studio = "Etherous Games",
            languages = listOf("Inglês", "Japonês", "Chinês", "Espanhol", "Francês", "Alemão"),
            facts = listOf("Windows e Mac", "8 DLCs, 3 grátis", "Dublado em inglês"),
            accent = Color(0xFF2FA8E8),
            price = Price(11309, 4523, 60),
            reviewPercent = 70,
            reviewCount = 283,
            dlcs = listOf(
                Dlc(4010370, "Festival of the Returning Tides", "29 out 2025", null),
                Dlc(4010380, "Southern Miracle Snow", "18 dez 2025", null),
                Dlc(4010730, "Visitor from the East", "12 fev 2026", null),
                Dlc(4010720, "Spring Festival", "12 fev 2026", Price(2350, 1175, 50)),
                Dlc(4010320, "Winter's Carol", "18 dez 2025", Price(2350, 1175, 50)),
                Dlc(4010310, "Pumpkin Masquerade", "29 out 2025", Price(2350, 1175, 50)),
                Dlc(4010300, "Breeze of the Sea", "25 set 2025", Price(2649, 1324, 50)),
                Dlc(4010390, "Detective Outfit", "24 set 2025", Price(1379, 689, 50)),
            ),
        ),
        Game(
            id = 3070450,
            title = "Night Blood W: Cutthroat Wolf",
            headline = "Night" to "Blood W",
            hook = "Gancho, neon e combos letais",
            description = "Ação 2D cyberpunk em pixel art. Monte sua própria build, cruze arranha-céus de neon com o gancho " +
                "e emende combos letais em um combate rápido como um raio.",
            genres = setOf(Genre.ACTION),
            genreLabel = "Ação 2D, cyberpunk",
            release = "16 out 2026",
            studio = "Midnight Fantasy Games",
            languages = listOf("Inglês", "Japonês", "Chinês"),
            facts = listOf("Windows", "Pixel art", "Builds personalizadas"),
            accent = Color(0xFF12B5C4),
            price = Price(4399, 2199, 50),
            reviewPercent = 100,
            reviewCount = 62,
            trailerId = "NVOMthfsnu4",
        ),
        Game(
            id = 2372240,
            title = "Re:Night",
            headline = "Re:" to "Night",
            hook = "Quebre o ciclo da noite sem fim",
            description = "Estratégia que mistura tática por turnos com deckbuilding roguelike. Monte o baralho, teste combinações " +
                "de equipes com 3 personagens e viaje até uma cidade misteriosa para trazer o amanhecer de volta.",
            genres = setOf(Genre.STRATEGY, Genre.ROGUELIKE),
            genreLabel = "Estratégia, deckbuilder",
            release = "4 ago 2026",
            studio = "Seahorse Games",
            languages = listOf("Inglês", "Japonês", "Chinês"),
            facts = listOf("Windows e Mac", "Equipes de 3", "Demo grátis"),
            accent = Color(0xFF7447F0),
            price = Price(6599, 4619, 30),
            reviewPercent = 86,
            reviewCount = 130,
            trailerId = "2yMQ7NA0TGo",
            demoId = 3887780,
        ),
        Game(
            id = 4587610,
            title = "Dice Tavern: Farkle Roguelike",
            headline = "Dice" to "Tavern",
            hook = "Rolar de novo ou garantir a vitória?",
            description = "Deckbuilding roguelike criado em torno das regras clássicas do Farkle. Colecione 35 dados únicos, " +
                "combine 43 sinergias e teste a sorte em uma taverna medieval à luz de velas.",
            genres = setOf(Genre.ROGUELIKE, Genre.STRATEGY),
            genreLabel = "Roguelike de dados",
            release = "7 set 2026",
            studio = "Cavi Studio",
            languages = listOf("Inglês", "Japonês", "Chinês"),
            facts = listOf("Windows", "35 dados", "43 sinergias", "Demo grátis"),
            accent = Color(0xFFE07B1F),
            price = Price(4299, 3009, 30),
            reviewPercent = 88,
            reviewCount = 132,
            dlcs = listOf(Dlc(5287380, "The Trickster", "23 set 2026", null)),
            trailerId = "sGAWDFoE5Cw",
            demoId = 4616220,
        ),
        Game(
            id = 3332060,
            title = "Feng Shui Meowjong",
            headline = "Feng Shui" to "Meowjong",
            hook = "Mahjong com meme de gato",
            description = "Quando memes de gato colidem com mahjong roguelike, nasce o Meowjong. Um puzzle leve que mistura " +
                "a estratégia do mahjong clássico com gatos excêntricos e elementos de feng shui.",
            genres = setOf(Genre.ROGUELIKE, Genre.STRATEGY),
            genreLabel = "Puzzle, roguelike",
            release = "3 fev 2026",
            studio = "Wavebreak Studio",
            languages = listOf("Inglês", "Japonês", "Chinês"),
            facts = listOf("Windows", "Partidas leves", "Memes de gato"),
            accent = Color(0xFF17A67E),
            price = Price(2673, 1603, 40),
            reviewPercent = 95,
            reviewCount = 278,
            trailerId = "J0jPsosMVJA",
        ),
        Game(
            id = 3926160,
            title = "Skewer Squad",
            headline = "Skewer" to "Squad",
            hook = "Defenda o churrasco com espetinhos",
            description = "Tower defense roguelite fofo e caótico. Vista o avental de mestre da grelha, sorteie ingredientes, " +
                "misture temperos malucos e monte um esquadrão de espetinhos para defender sua churrasqueira.",
            genres = setOf(Genre.STRATEGY, Genre.ROGUELIKE),
            genreLabel = "Tower defense, roguelite",
            release = "1 fev 2026",
            studio = "Fake Owls",
            languages = listOf("Inglês", "Japonês", "Chinês", "Coreano"),
            facts = listOf("Windows", "Tower defense", "Temperos malucos"),
            accent = Color(0xFF5FA62E),
            price = Price(3000, 2100, 30),
            reviewPercent = 88,
            reviewCount = 424,
        ),
        Game(
            id = 3573190,
            title = "Revive! Onsen Town!",
            headline = "Revive!" to "Onsen Town!",
            hook = "Um verão para reviver uma cidade",
            description = "Simulador de vida aconchegante no interior do Japão. Jogue como uma garota nas férias de verão ou como quem " +
                "comanda a prefeitura: cace insetos, pesque, cozinhe, faça bicos e devolva a vida a uma cidade de águas termais.",
            genres = setOf(Genre.COZY),
            genreLabel = "Simulador de vida, cozy",
            release = "6 dez 2026",
            studio = "饼饼 Studio",
            languages = listOf("Inglês", "Japonês", "Chinês"),
            facts = listOf("Windows", "Acesso antecipado", "Dublado em japonês"),
            accent = Color(0xFFE8588F),
            price = Price(1799, 1799, 0),
            reviewPercent = null,
            reviewCount = 4,
            trailerId = "Nqb3GSpXodg",
            earlyAccess = true,
        ),
        Game(
            id = 3767420,
            title = "Witch & Dragon: Hope of Elements",
            headline = "Witch &" to "Dragon",
            hook = "Uma bruxa, um dragão e muita reação em cadeia",
            description = "Roguelike de tática por turnos com magia elemental. Encadeie elementos para derrotar inimigos, colete tesouros " +
                "e crie builds únicas na jornada mágica de Elise e do dragão Pipi.",
            genres = setOf(Genre.ROGUELIKE, Genre.STRATEGY),
            genreLabel = "Roguelike tático",
            release = "2027",
            studio = "余烬工作室",
            languages = listOf("Inglês", "Japonês", "Chinês"),
            facts = listOf("Windows", "Em breve", "Demo grátis"),
            accent = Color(0xFF7E6BE6),
            price = null,
            reviewPercent = null,
            reviewCount = 0,
            trailerId = "zAy9hC4jNz4",
            demoId = 4869140,
            upcoming = true,
        ),
    )

    private val byId = games.associateBy { it.id }
    fun game(id: Int): Game = byId.getValue(id)

    /** Dragon Song Tavern abre o destaque; os outros entram ao deslizar. */
    val featured = listOf(3148160, 3070450, 2372240, 4587610, 3767420).map(::game)
    val launches = listOf(3573190, 3070450, 4587610, 2372240, 3332060, 3926160, 3148160).map(::game)
    val upcoming = game(3767420)

    fun search(query: String, genre: Genre?): List<Game> {
        val q = query.trim()
        return games.filter { game ->
            (genre == null || genre in game.genres) &&
                (q.isEmpty() || listOf(game.title, game.genreLabel, game.studio, game.hook).any { it.contains(q, ignoreCase = true) })
        }
    }

    val news = listOf(
        News(
            "7 dez 2026", "Revive! Onsen Town! chegou em acesso antecipado",
            "O simulador de vida no interior do Japão já pode ser jogado na Steam.",
            newsUrl(3573190, "1851095567586142"), 3573190,
        ),
        News(
            "27 nov 2026", "Dice Tavern ganhou batalhas entre amigos",
            "A atualização também trouxe o modo Draft e suporte à Oficina Steam.",
            newsUrl(4587610, "1850460852988844"), 4587610,
        ),
        News(
            "21 nov 2026", "Combate mais fluido em Night Blood W",
            "Ajustes no Subespaço, nos controles e no comportamento dos inimigos.",
            newsUrl(3070450, "1849827110435232"), 3070450,
        ),
        News(
            "24 set 2026", "The Trickster: DLC grátis de Dice Tavern",
            "Personagem nova que começa cada partida com 2 ferramentas de trapaça.",
            newsUrl(4587610, "1844751498220206"), 4587610,
        ),
        News(
            "27 ago 2026", "Dragon Song Tavern agora em francês e alemão",
            "O jogo já fala seis idiomas. O português ainda não está entre eles.",
            newsUrl(3148160, "1842212951299748"), 3148160,
        ),
        News(
            "19 mai 2026", "Feng Shui Meowjong foi ao BitSummit, em Quioto",
            "O estande recebeu jogadores de 22 a 24 de maio.",
            newsUrl(3332060, "1832700592800538"), 3332060,
        ),
        News(
            "15 ago 2025", "HarrisonWorld confirmada na Tokyo Game Show 2025",
            "A empresa anunciou estande no maior evento de games do Japão.",
            "https://www.hsworld.co.jp/news/72.html",
        ),
        News(
            "3 mar 2025", "Site oficial da HarrisonWorld no ar",
            "A página reúne serviços, notícias e contato para estúdios.",
            "https://www.hsworld.co.jp/news/32.html",
        ),
    )

    private fun newsUrl(appId: Int, id: String) = "https://store.steampowered.com/news/app/$appId/view/$id"

    val trailers = listOf(
        Video("Nqb3GSpXodg", "Um verão para reviver uma cidade", 3573190, "1:24"),
        Video("zAy9hC4jNz4", "Witch & Dragon: novo trailer do Steam Next Fest", 3767420, "1:02"),
        Video("sGAWDFoE5Cw", "Dice Tavern: trailer de lançamento", 4587610, "1:00"),
        Video("2yMQ7NA0TGo", "Re:Night: trailer de lançamento", 2372240, "1:06"),
        Video("NVOMthfsnu4", "Night Blood W: trailer oficial", 3070450, "1:08"),
        Video("cKpqPNMzn0U", "Witch & Dragon: gameplay da demo grátis", 3767420, "0:35"),
        Video("ev8uNWvQxrU", "Revive! Onsen Town!: primeiro trailer", 3573190, "1:11"),
        Video("J0jPsosMVJA", "Feng Shui Meowjong: trailer de lançamento", 3332060, "1:20"),
    )

    val shorts = listOf(
        Video("_KfqFsl-I6A", "Baixando o cortisol com o chef dos espetinhos", 3926160, vertical = true),
        Video("doqNTXEPStQ", "Só mais um dia normal em Re:Night", 2372240, vertical = true),
        Video("AdXfHDKcoJc", "Meus muitos papéis em Onsen Town", 3573190, vertical = true),
        Video("fC-Sm4wllsI", "Vingança, cyberpunk e pixel art", 3070450, vertical = true),
        Video("a0ShmBFTKSI", "Pescar de manhã, cuidar da roça à tarde", 3573190, vertical = true),
        Video("frF-h4aHd9U", "Adivinhe onde eu estou", null, vertical = true),
        Video("9GdQ5vVi3Pk", "5 roguelikes de estratégia do Next Fest", null, vertical = true),
    )

    val clipIdeas = listOf(
        ClipIdea(
            3926160, "POV: o churrasco de domingo virou guerra", "Humor, 20 s",
            "Abra com som de brasa, corte para a horda chegando e feche com a pergunta: qual espetinho você levaria?",
        ),
        ClipIdea(
            3332060, "Aprendi mahjong com um gato", "Explicação rápida, 40 s",
            "Uma regra por meme. No fim, uma jogada absurda e o convite para testar.",
        ),
        ClipIdea(
            3070450, "Tente não piscar", "Combo sem cortes, 15 s",
            "Só gameplay no ritmo da música: gancho, combo, câmera lenta, título na tela.",
        ),
        ClipIdea(
            3573190, "Larguei tudo e fui morar no interior do Japão", "Cozy narrado, 45 s",
            "Narração calma em primeira pessoa mostrando um dia inteiro: pesca, cozinha e águas termais.",
        ),
    )

    /** Pesquisa de Hardware e Software da Steam, novembro de 2026. */
    val languageShares = listOf(
        LanguageShare("Português (Brasil)", 4.34, inCatalog = false),
        LanguageShare("Alemão", 2.89, inCatalog = true),
        LanguageShare("Francês", 2.44, inCatalog = true),
        LanguageShare("Japonês", 2.27, inCatalog = true),
    )

    val services = listOf(
        "Publicação de jogos" to "Lançamento de títulos no Japão e no mundo: pesquisa de mercado, plataformas, classificação indicativa e parte legal.",
        "Localização e culturalização" to "Mais que tradução: adaptação ao contexto cultural e ao gosto dos jogadores de cada país.",
        "Marketing e divulgação" to "Parcerias com influenciadores e streamers, anúncios digitais e campanhas com a imprensa de games.",
        "Operação e suporte" to "Eventos dentro do jogo, engajamento da comunidade e atendimento ao jogador.",
    )
}
