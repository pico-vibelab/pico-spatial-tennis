package com.example.spatialtennis.domain.model

data class CupOpponent(
    val archetype: AiArchetype,
    val roundName: String,
    val targetScore: Int,
    val tip: String,
)

val STAR_CUP_OPPONENTS =
    listOf(
        CupOpponent(AiArchetype.SPEEDSTER, "Round 1", 5, "Move toward the landing spot early. Keep moving."),
        CupOpponent(AiArchetype.TRICKSTER, "Round 2", 5, "Step forward to return high shots."),
        CupOpponent(AiArchetype.POWERHOUSE, "Final", 7, "Use lobs and side-to-side shots to counter power."),
    )

data class CupProgress(
    val championCount: Int = 0,
    val bestStage: Int = 0,
)
