package com.unac.albumpanini2026

data class PlayerResponse(
    val player: List<Player>?
)

data class Player(
    val strPlayer: String?,
    val strNationality: String?,
    val strTeam: String?,
    val strPosition: String?,
    val strThumb: String?
)