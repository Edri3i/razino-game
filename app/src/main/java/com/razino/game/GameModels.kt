package com.razino.game

data class Player(
    val id: String,
    val name: String,
    val score: Int = 0,
    val removed: Boolean = false
)

enum class GamePhase { SETUP, REVEAL, PLAYING, VOTING, RESULTS, FINISHED }

data class GameSettings(
    val outsiderCount: Int = 1,
    val teammatesKnowEachOther: Boolean = false,
    val madmanEnabled: Boolean = false,
    val madmanReward: Int = 3,
    val roundSeconds: Int = 105
)

data class GameState(
    val players: List<Player> = emptyList(),
    val round: Int = 1,
    val phase: GamePhase = GamePhase.SETUP,
    val settings: GameSettings = GameSettings(),
    val moderatorPin: String? = null,
    val secretWord: String? = null,
    val category: String? = null
) {
    val activePlayers: List<Player> get() = players.filterNot { it.removed }
    val rankedPlayers: List<Player>
        get() = players.sortedWith(compareBy<Player> { it.removed }.thenByDescending { it.score })
}
