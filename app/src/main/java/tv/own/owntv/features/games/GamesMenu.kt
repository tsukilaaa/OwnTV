package tv.own.owntv.features.games

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.tv.material3.Text
import tv.own.owntv.features.blindtest.BlindTestActivity
import tv.own.owntv.ui.components.OwnTVIcon
import tv.own.owntv.ui.components.OwnTVPopup
import tv.own.owntv.ui.stage.StagePoster
import tv.own.owntv.ui.stage.stageBackground
import tv.own.owntv.ui.theme.StageColors
import tv.own.owntv.ui.theme.mpx
import tv.own.owntv.ui.theme.stageAccent
import tv.own.owntv.ui.theme.stageText

/** Un jeu du menu : ses couleurs de carte et ce que OK lance. */
private class Game(
    val title: String,
    val line: String,
    val icon: OwnTVIcon,
    val color: Color,
    val launch: (Context) -> Unit,
)

/** TSK TV : les jeux, dans l'ordre du menu. Pour en ajouter un, ajouter une entrée ici. */
private val Games = listOf(
    Game("Blind Test by TSK", "Devine les sons avec tes potes, sur vos téléphones", OwnTVIcon.EQ, Color(0xFFFFD400)) {
        // NO_USER_ACTION : une chaîne en cours ne passe pas en petite fenêtre par-dessus le jeu.
        it.startActivity(Intent(it, BlindTestActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_USER_ACTION))
    },
)

/** L'écran « Jeux » : une carte par jeu, plein écran. Il reste ouvert derrière le jeu, Retour y ramène. */
@Composable
fun GamesMenu(onClose: () -> Unit) {
    OwnTVPopup(onDismissRequest = onClose, dismissOnClickOutside = false, stageLayout = true, stageScaled = false) {
        val context = LocalContext.current
        val first = remember { FocusRequester() }
        LaunchedEffect(Unit) {
            // La grille ne pose ses cartes qu'à la première image.
            repeat(10) {
                withFrameNanos { }
                if (runCatching { first.requestFocus() }.getOrDefault(false)) return@LaunchedEffect
            }
        }
        Column(
            Modifier
                .fillMaxSize()
                .background(Color(0xFF0B0B0D))
                .stageBackground(stageAccent.accent),
        ) {
            Column(Modifier.padding(start = 90.mpx, end = 90.mpx, top = 70.mpx)) {
                Text("Jeux", style = stageText(54, 800), color = StageColors.Text)
                Text("Choisis un jeu", style = stageText(22, 500), color = StageColors.Muted, modifier = Modifier.padding(top = 6.mpx))
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 90.mpx, end = 90.mpx, top = 50.mpx, bottom = 70.mpx),
                horizontalArrangement = Arrangement.spacedBy(50.mpx),
                verticalArrangement = Arrangement.spacedBy(50.mpx),
            ) {
                itemsIndexed(Games) { i, game ->
                    StagePoster(
                        title = game.title,
                        line = game.line,
                        onClick = { game.launch(context) },
                        width = 540.mpx,
                        height = 304.mpx,
                        modifier = if (i == 0) Modifier.focusRequester(first) else Modifier,
                    ) {
                        Box(
                            Modifier.fillMaxSize().background(
                                Brush.linearGradient(listOf(game.color, game.color.copy(alpha = 0.55f))),
                            ),
                            contentAlignment = Alignment.Center,
                        ) { OwnTVIcon(game.icon, Color(0xFF0B0B0D), Modifier.size(130.mpx)) }
                    }
                }
            }
        }
    }
}
