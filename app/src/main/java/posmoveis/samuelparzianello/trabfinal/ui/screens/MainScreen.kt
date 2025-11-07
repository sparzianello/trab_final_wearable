package posmoveis.samuelparzianello.trabfinal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.TimeText
import posmoveis.samuelparzianello.trabfinal.ui.WeatherUiState
import posmoveis.samuelparzianello.trabfinal.ui.components.AnimatedInfoCard
import posmoveis.samuelparzianello.trabfinal.ui.components.InfoCardM3

@Composable
fun MainScreen(
  state: WeatherUiState,
  onRefresh: () -> Unit
) {
  Scaffold(
    timeText = { TimeText() }
  ) {
    Column(
      modifier = Modifier
        .fillMaxSize()
        .background(state.gradient)
        .padding(horizontal = 12.dp, vertical = 18.dp),
      verticalArrangement = Arrangement.SpaceBetween,
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
      ) {
        AnimatedInfoCard(
          value = state.city,
          fontSize = 13.sp,
          fontWeight = FontWeight.SemiBold,
          textColor = state.textColor,
          modifier = Modifier.padding(0.dp, 3.dp)
        )

        AnimatedInfoCard(
          value = "${state.temp.toInt()}°C",
          fontSize = 17.sp,
          fontWeight = FontWeight.ExtraBold,
          textColor = state.textColor,
          modifier = Modifier.padding(0.dp, 3.dp)
        )

        Text(
          text = state.condition,
          fontSize = 11.sp,
          color = state.textColor.copy(alpha = 0.85f),
          modifier = Modifier.padding(0.dp, 3.dp)
        )
      }

      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        InfoCardM3(
          content = state.quote,
          fontSize = 9.sp,
          textColor = state.textColor,
          modifier = Modifier.align(Alignment.Start)
        )

        InfoCardM3(
          content = state.music,
          fontSize = 9.sp,
          textColor = state.textColor,
          modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
          text = "↻ Trocar cidade",
          fontSize = 10.sp,
          fontWeight = FontWeight.Medium,
          color = state.textColor.copy(alpha = 0.8f),
          modifier = Modifier
            .clickable { onRefresh() }
            .padding(top = 3.dp)
        )
      }
    }
  }
}