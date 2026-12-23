package br.com.hwbrasilhub.data

class QuizAnswer(val text: String, vararg val points: Int)

class QuizQuestion(val text: String, val answers: List<QuizAnswer>)

private const val TAVERN = 3148160
private const val WOLF = 3070450
private const val NIGHT = 2372240
private const val DICE = 4587610
private const val MEOW = 3332060
private const val SKEWER = 3926160
private const val ONSEN = 3573190

val quizQuestions = listOf(
    QuizQuestion(
        "Sexta à noite. O que combina mais com você?",
        listOf(
            QuizAnswer("Coberta, chá e um jogo tranquilo", TAVERN, ONSEN),
            QuizAnswer("Adrenalina até o dedo doer", WOLF, WOLF),
            QuizAnswer("Pensar três jogadas à frente", NIGHT, NIGHT, DICE),
            QuizAnswer("Dar risada com algo bem maluco", MEOW, SKEWER),
        ),
    ),
    QuizQuestion(
        "Escolha sua arma",
        listOf(
            QuizAnswer("Um gancho e uma lâmina", WOLF, WOLF),
            QuizAnswer("Um punhado de dados viciados", DICE, DICE),
            QuizAnswer("Uma panela e um cardápio", TAVERN, TAVERN, SKEWER),
            QuizAnswer("Uma vara de pesca", ONSEN, ONSEN),
        ),
    ),
    QuizQuestion(
        "Quem vai com você nessa?",
        listOf(
            QuizAnswer("Um dragão de estimação", TAVERN, TAVERN),
            QuizAnswer("Um gato suspeito", MEOW, MEOW, MEOW),
            QuizAnswer("Um time de três heróis", NIGHT, NIGHT),
            QuizAnswer("Um esquadrão de espetinhos", SKEWER, SKEWER, SKEWER),
        ),
    ),
)

/** Soma os pontos das respostas. Em empate, vence o jogo que pontuou primeiro. */
fun quizResult(answers: List<QuizAnswer>): Game {
    val score = LinkedHashMap<Int, Int>()
    answers.forEach { answer -> answer.points.forEach { id -> score[id] = (score[id] ?: 0) + 1 } }
    return Catalog.game(score.maxByOrNull { it.value }?.key ?: TAVERN)
}
