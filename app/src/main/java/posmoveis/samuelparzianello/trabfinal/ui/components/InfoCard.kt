package posmoveis.samuelparzianello.trabfinal.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InfoCardM3(
  content: String,
  fontSize: TextUnit = 10.sp,
  fontWeight: FontWeight = FontWeight.Normal,
  textColor: Color = Color.White,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .shadow(
        elevation = 2.dp,
        shape = RoundedCornerShape(12.dp),
        ambientColor = Color.Black.copy(alpha = 0.3f),
        spotColor = Color.Black.copy(alpha = 0.3f)
      )
      .background(
        brush = Brush.verticalGradient(
          listOf(
            Color.White.copy(alpha = 0.18f),
            Color.White.copy(alpha = 0.08f)
          )
        ),
        shape = RoundedCornerShape(12.dp)
      )
      .blur(0.1.dp)
      .padding(horizontal = 10.dp, vertical = 4.dp),
    contentAlignment = Alignment.Center
  ) {
    Text(
      text = content,
      fontSize = fontSize,
      fontWeight = fontWeight,
      color = textColor.copy(alpha = 0.95f),
      textAlign = TextAlign.Center,
      lineHeight = fontSize * 1.1f
    )
  }
}