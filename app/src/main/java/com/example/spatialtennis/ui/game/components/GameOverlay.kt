package com.example.spatialtennis.ui.game.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.spatialtennis.R
import com.example.spatialtennis.domain.model.AiArchetype
import com.example.spatialtennis.domain.model.GameMode
import com.example.spatialtennis.domain.model.GamePhase
import com.example.spatialtennis.domain.model.PlayerId
import com.example.spatialtennis.ui.game.GameEvent
import com.example.spatialtennis.ui.game.GameUiState
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.ButtonDefaults
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Text

@Composable
fun GameOverlay(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (state.game.phase) {
        GamePhase.MENU -> MenuOverlay(state, onEvent, modifier)
        GamePhase.POINT_END -> PointEndOverlay(state, modifier)
        GamePhase.PAUSED -> PauseOverlay(onEvent, modifier)
        GamePhase.MATCH_END -> ResultOverlay(state, onEvent, modifier)
        else -> Box(Modifier.size(1.dp))
    }
}

@Composable
private fun MenuOverlay(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier,
) {
    val selectedOpponent = state.selectedOpponent
    OverlayCard(width = 580, height = 620, contentSpacing = 8, modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BrandCrest()
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    stringResource(R.string.tennis_brand),
                    color = PicoTheme.colorScheme.labelPrimary,
                    style = PicoTheme.typography.titleLarge,
                )
                Text(
                    stringResource(R.string.tennis_solo_tour),
                    color = PicoTheme.colorScheme.labelSecondary,
                    style = PicoTheme.typography.labelMedium,
                )
            }
            StatusPill(if (state.controllersReady) stringResource(R.string.tennis_controllers_ready) else stringResource(R.string.tennis_controllers_check))
        }

        Box(Modifier.fillMaxWidth().height(1.dp).background(PicoTheme.colorScheme.dividerLine))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(stringResource(R.string.tennis_island_cup), color = PicoTheme.colorScheme.alert, style = PicoTheme.typography.labelMedium)
                Text(stringResource(R.string.tennis_choose_challenger), color = PicoTheme.colorScheme.labelPrimary, style = PicoTheme.typography.titleMedium)
            }
            Text("01 — 03", color = PicoTheme.colorScheme.labelSecondary, style = PicoTheme.typography.labelMedium)
        }

        AiArchetype.entries.forEachIndexed { index, opponent ->
            OpponentRowButton(
                opponent = opponent,
                ranking = index + 1,
                accent = opponentAccent(opponent),
                selected = opponent == selectedOpponent,
                modifier = Modifier.fillMaxWidth(),
                onClick = { onEvent(GameEvent.SelectOpponent(opponent)) },
            )
        }

        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(PicoTheme.colorScheme.fillTertiary)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.tennis_selected_opponent, selectedOpponent.displayName), color = opponentAccent(selectedOpponent), style = PicoTheme.typography.labelMedium)
                Text(selectedOpponent.weaknessLabel, color = PicoTheme.colorScheme.labelSecondary, style = PicoTheme.typography.labelMedium)
            }
            Text(opponentDescriptor(selectedOpponent), style = PicoTheme.typography.labelMedium)
        }

        Button(
            onClick = { onEvent(GameEvent.StartQuickMatch(selectedOpponent)) },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor = PicoTheme.colorScheme.alert,
                    contentColor = PicoTheme.colorScheme.fillPrimary,
                ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(stringResource(R.string.tennis_challenge_opponent, selectedOpponent.displayName), style = PicoTheme.typography.titleSmall)
                    Text(stringResource(R.string.tennis_quick_match_summary), style = PicoTheme.typography.labelMedium)
                }
                Text(stringResource(R.string.tennis_start_match), style = PicoTheme.typography.labelMedium)
            }
        }

        Button(
            onClick = { onEvent(GameEvent.StartStarCup) },
            modifier = Modifier.fillMaxWidth().height(44.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor = PicoTheme.colorScheme.fillSecondary,
                    contentColor = PicoTheme.colorScheme.labelPrimary,
                ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(stringResource(R.string.tennis_tour_summary), style = PicoTheme.typography.labelMedium)
                Text(stringResource(R.string.tennis_acorn_cup), color = PicoTheme.colorScheme.alert, style = PicoTheme.typography.labelMedium)
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(stringResource(R.string.tennis_cup_progress, state.cupProgress.championCount, state.cupProgress.bestStage), color = PicoTheme.colorScheme.labelPrimary, style = PicoTheme.typography.labelMedium)
            Text(
                if (state.controllersReady) stringResource(R.string.tennis_select_hint) else state.controllerStatus,
                color = if (state.controllersReady) PicoTheme.colorScheme.labelSecondary else PicoTheme.colorScheme.alert,
                style = PicoTheme.typography.labelMedium,
            )
        }
    }
}

@Composable
private fun OpponentRowButton(
    opponent: AiArchetype,
    ranking: Int,
    accent: Color,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        modifier =
            modifier
                .height(70.dp)
                .border(
                    if (selected) 2.dp else 1.dp,
                    if (selected) accent else PicoTheme.colorScheme.dividerLine,
                    RoundedCornerShape(22.dp),
                ),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = if (selected) PicoTheme.colorScheme.fillTertiary else PicoTheme.colorScheme.fillSecondary,
                contentColor = PicoTheme.colorScheme.labelPrimary,
            ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(Modifier.size(4.dp, 42.dp).clip(RoundedCornerShape(50)).background(accent))
            Box(
                modifier = Modifier.size(38.dp).clip(CircleShape).background(accent),
                contentAlignment = Alignment.Center,
            ) {
                Text(opponentIcon(opponent), color = PicoTheme.colorScheme.fillPrimary, style = PicoTheme.typography.labelMedium)
            }
            Column(Modifier.weight(1f)) {
                Text("0$ranking  ${opponent.displayName}", color = PicoTheme.colorScheme.labelPrimary, style = PicoTheme.typography.titleSmall)
                Text(opponent.styleLabel, color = PicoTheme.colorScheme.labelSecondary, style = PicoTheme.typography.labelMedium)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(opponentDescriptor(opponent), color = accent, style = PicoTheme.typography.labelMedium)
                Text(if (selected) stringResource(R.string.tennis_selected) else stringResource(R.string.tennis_select), color = PicoTheme.colorScheme.labelPrimary, style = PicoTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun PointEndOverlay(
    state: GameUiState,
    modifier: Modifier,
) {
    val playerWonPoint = state.game.lastPointWinner == PlayerId.PLAYER
    OverlayCard(width = 430, height = 154, modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(
                    if (playerWonPoint) stringResource(R.string.tennis_point_won) else stringResource(R.string.tennis_point_lost),
                    color = if (playerWonPoint) PicoTheme.colorScheme.passable else PicoTheme.colorScheme.error,
                    style = PicoTheme.typography.labelMedium,
                )
                Text(state.game.message, style = PicoTheme.typography.titleMedium)
            }
            Text(
                "${state.game.scorePlayer} : ${state.game.scoreAi}",
                style = PicoTheme.typography.displaySmall,
            )
        }
    }
}

@Composable
private fun PauseOverlay(
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier,
) {
    OverlayCard(width = 520, height = 300, modifier = modifier) {
        StatusPill(stringResource(R.string.tennis_match_paused))
        Text(stringResource(R.string.tennis_take_a_break), style = PicoTheme.typography.headlineLarge)
        Text(stringResource(R.string.tennis_pause_hint), style = PicoTheme.typography.bodyMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { onEvent(GameEvent.TogglePause) }) { Text(stringResource(R.string.tennis_resume)) }
            Button(
                onClick = { onEvent(GameEvent.Restart) },
                colors = ButtonDefaults.buttonColors(containerColor = PicoTheme.colorScheme.fillSecondary),
            ) { Text(stringResource(R.string.tennis_restart)) }
            Button(
                onClick = { onEvent(GameEvent.ReturnToMenu) },
                colors = ButtonDefaults.buttonColors(containerColor = PicoTheme.colorScheme.fillSecondary),
            ) { Text(stringResource(R.string.tennis_menu)) }
        }
    }
}

@Composable
private fun ResultOverlay(
    state: GameUiState,
    onEvent: (GameEvent) -> Unit,
    modifier: Modifier,
) {
    val won = state.game.winner == PlayerId.PLAYER
    val stars =
        if (!won) {
            0
        } else {
            1 +
                (if (state.game.scorePlayer - state.game.scoreAi >= 3) 1 else 0) +
                (if (state.game.bestRally >= 5) 1 else 0)
        }
    OverlayCard(width = 540, height = 370, modifier = modifier) {
        StatusPill(if (won) stringResource(R.string.tennis_match_complete) else stringResource(R.string.tennis_final_score))
        Text(if (won) stringResource(R.string.tennis_victory) else stringResource(R.string.tennis_try_again), style = PicoTheme.typography.headlineLarge)
        Text(
            "${state.game.scorePlayer}  :  ${state.game.scoreAi}",
            style = PicoTheme.typography.displaySmall,
        )
        Text(
            if (won) "★".repeat(stars) + "☆".repeat(3 - stars) else stringResource(R.string.tennis_result_hint),
            color = if (won) PicoTheme.colorScheme.alert else PicoTheme.colorScheme.labelSecondary,
            style = PicoTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
        )
        Text(stringResource(R.string.tennis_best_rally, state.game.bestRally), style = PicoTheme.typography.bodyMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (state.mode == GameMode.STAR_CUP && won) {
                Button(onClick = { onEvent(GameEvent.ContinueCup) }) {
                    Text(if (state.cupIndex >= 2) stringResource(R.string.tennis_claim_title) else stringResource(R.string.tennis_next_match))
                }
            } else {
                Button(onClick = { onEvent(GameEvent.Restart) }) { Text(stringResource(R.string.tennis_play_again)) }
            }
            Button(
                onClick = { onEvent(GameEvent.ReturnToMenu) },
                colors = ButtonDefaults.buttonColors(containerColor = PicoTheme.colorScheme.fillSecondary),
            ) { Text(stringResource(R.string.tennis_back_to_menu)) }
        }
    }
}

@Composable
private fun BrandCrest() {
    Box(
        modifier =
            Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(PicoTheme.colorScheme.alert)
                .border(1.dp, PicoTheme.colorScheme.labelPrimaryLight, RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Text(stringResource(R.string.tennis_crest), color = PicoTheme.colorScheme.fillPrimary, style = PicoTheme.typography.titleMedium)
    }
}

@Composable
private fun StatusPill(label: String) {
    Box(
        modifier =
            Modifier
                .clip(RoundedCornerShape(50))
                .background(PicoTheme.colorScheme.fillTertiary)
                .border(1.dp, PicoTheme.colorScheme.dividerLine, RoundedCornerShape(50))
                .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        Text(label, color = PicoTheme.colorScheme.labelSecondary, style = PicoTheme.typography.labelMedium)
    }
}

@Composable
private fun OverlayCard(
    width: Int,
    height: Int,
    contentSpacing: Int = 12,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(30.dp)
    Box(
        modifier =
            Modifier
                .size(width.dp, height.dp)
                .then(modifier)
                .clip(shape)
                .background(PicoTheme.colorScheme.fillPrimary)
                .border(1.dp, PicoTheme.colorScheme.dividerLine, shape)
                .padding(26.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(contentSpacing.dp),
            content = { content() },
        )
    }
}

@Composable
private fun opponentAccent(opponent: AiArchetype): Color =
    when (opponent) {
        AiArchetype.SPEEDSTER -> PicoTheme.colorScheme.interaction
        AiArchetype.POWERHOUSE -> PicoTheme.colorScheme.error
        AiArchetype.TRICKSTER -> PicoTheme.colorScheme.passable
    }

@Composable
private fun opponentDescriptor(opponent: AiArchetype): String =
    when (opponent) {
        AiArchetype.SPEEDSTER -> stringResource(R.string.tennis_rabbit_style)
        AiArchetype.POWERHOUSE -> stringResource(R.string.tennis_bear_style)
        AiArchetype.TRICKSTER -> stringResource(R.string.tennis_fox_style)
    }

@Composable
private fun opponentIcon(opponent: AiArchetype): String =
    when (opponent) {
        AiArchetype.SPEEDSTER -> stringResource(R.string.tennis_rabbit_initial)
        AiArchetype.POWERHOUSE -> stringResource(R.string.tennis_bear_initial)
        AiArchetype.TRICKSTER -> stringResource(R.string.tennis_fox_initial)
    }
