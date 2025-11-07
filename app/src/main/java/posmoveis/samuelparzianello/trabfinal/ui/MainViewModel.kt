package posmoveis.samuelparzianello.trabfinal.ui

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import posmoveis.samuelparzianello.trabfinal.data.locals.CityProvider
import posmoveis.samuelparzianello.trabfinal.data.remotes.WeatherApi

data class WeatherUiState(
  val city: String = "",
  val temp: Float = 0f,
  val condition: String = "",
  val description: String = "",
  val quote: String = "",
  val music: String = "",
  val gradient: Brush = Brush.verticalGradient(
    listOf(Color(0xFF1E1E2E), Color(0xFF121212))
  ),
  val textColor: Color = Color.White
)

class MainViewModel(
  private val weatherApi: WeatherApi,
  private val cityProvider: CityProvider
) : ViewModel() {

  private val _state = MutableStateFlow(WeatherUiState())
  val state: StateFlow<WeatherUiState> = _state

  fun loadWeather(apiKey: String) {
    viewModelScope.launch {
      try {
        val city = cityProvider.getRandomCity()
        val weather = weatherApi.getWeather(city, apiKey)

        val condition = weather.weather.firstOrNull()?.main ?: "unknown"
        val description = weather.weather.firstOrNull()?.description ?: ""
        val (gradient, textColor) = getGradientAndTextColor(condition)

        _state.value = WeatherUiState(
          city = "${city.split(",")[0].trim()}, ${city.split(",")[1].trim()}",
          temp = weather.main.temp,
          condition = getConditionInPortuguese(condition),
          description = description,
          quote = getQuoteForWeather(condition),
          music = getMusicForWeather(condition),
          gradient = gradient,
          textColor = textColor
        )
      } catch (e: Exception) {
        _state.value = _state.value.copy(
          quote = "Não foi possível carregar o clima.",
          music = "–"
        )
      }
    }
  }

  private fun getQuoteForWeather(condition: String): String = when (condition.lowercase()) {
    "clear" -> "Céu limpo, mente leve."
    "rain" -> "Mesmo na chuva, há calmaria."
    "clouds" -> "As nuvens lembram: tudo passa."
    "snow" -> "O frio também traz beleza e paz."
    "drizzle" -> "Uma garoa tranquila para desacelerar."
    "thunderstorm" -> "Toda tempestade passa — e deixa o ar mais puro."
    "mist" -> "Entre a névoa, o silêncio ganha voz."
    "fog" -> "Nem sempre é preciso ver longe pra seguir."
    "haze" -> "A neblina cobre o mundo, mas o sol continua lá."
    else -> "A natureza muda, e nós mudamos com ela."
  }

  private fun getMusicForWeather(condition: String): String = when (condition.lowercase()) {
    "clear" -> "♫ Good Vibes Playlist"
    "rain" -> "♫ Lo-Fi Chuva & Café"
    "clouds" -> "♫ Acústico Suave"
    "snow" -> "♫ Piano de Inverno"
    "drizzle" -> "♫ Chill Garoa Mix"
    "thunderstorm" -> "♫ Deep Ambient Storm"
    "mist" -> "♫ Calm Morning Sounds"
    "fog" -> "♫ Dreamy Lo-Fi"
    "haze" -> "♫ Soft Focus Beats"
    else -> "♫ Nature Chill Session"
  }

  private fun getConditionInPortuguese(condition: String): String = when (condition.lowercase()) {
    "clear" -> "Céu limpo"
    "rain" -> "Chuva"
    "clouds" -> "Nublado"
    "snow" -> "Neve"
    "drizzle" -> "Garoa"
    "thunderstorm" -> "Tempestade"
    "mist" -> "Névoa"
    "fog" -> "Nevoeiro"
    "haze" -> "Neblina"
    else -> "Condição desconhecida"
  }

  private fun getReadableTextColorFromGradient(colors: List<Color>): Color {
    val avgLuminance = colors
      .map { (0.299 * it.red + 0.587 * it.green + 0.114 * it.blue) }
      .average()

    return if (avgLuminance > 0.6) Color.Black else Color.White
  }

  private fun getGradientAndTextColor(condition: String): Pair<Brush, Color> {
    val colors = when (condition.lowercase()) {
      "clear" -> listOf(Color(0xFFFFD700), Color(0xFFFFA500))
      "clouds" -> listOf(Color(0xFF757F9A), Color(0xFFD7DDE8))
      "rain" -> listOf(Color(0xFF4B79A1), Color(0xFF283E51))
      "drizzle" -> listOf(Color(0xFF89F7FE), Color(0xFF66A6FF))
      "thunderstorm" -> listOf(Color(0xFF232526), Color(0xFF414345))
      "snow" -> listOf(Color(0xFFE0EAFC), Color(0xFFCFDEF3))
      "mist", "fog", "haze" -> listOf(Color(0xFFBDC3C7), Color(0xFF2C3E50))
      else -> listOf(Color(0xFF2C2C3A), Color(0xFF121212))
    }

    val textColor = getReadableTextColorFromGradient(colors)
    val brush = Brush.verticalGradient(colors)
    return brush to textColor
  }
}
