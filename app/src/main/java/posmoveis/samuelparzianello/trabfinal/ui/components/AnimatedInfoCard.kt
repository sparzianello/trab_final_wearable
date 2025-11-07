package posmoveis.samuelparzianello.trabfinal.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.with
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimatedInfoCard(
  value: String,
  fontSize: TextUnit = 16.sp,
  fontWeight: FontWeight = FontWeight.Normal,
  textColor: Color = Color.White,
  modifier: Modifier = Modifier,
  textAlign: TextAlign = TextAlign.Center
) {
  Box(
    modifier = modifier,
    contentAlignment = Alignment.Center
  ) {
    AnimatedContent(
      targetState = value,
      transitionSpec = {
        fadeIn(animationSpec = tween(600)) with fadeOut(animationSpec = tween(600))
      },
      label = "AnimatedInfoCardTransition"
    ) { targetValue ->
      Text(
        text = targetValue,
        fontSize = fontSize,
        fontWeight = fontWeight,
        color = textColor,
        textAlign = textAlign,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}
