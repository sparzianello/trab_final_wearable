package posmoveis.samuelparzianello.trabfinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import posmoveis.samuelparzianello.trabfinal.data.locals.CityProvider
import posmoveis.samuelparzianello.trabfinal.data.remotes.WeatherApi
import posmoveis.samuelparzianello.trabfinal.ui.MainViewModel
import posmoveis.samuelparzianello.trabfinal.ui.screens.MainScreen
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val API_KEY = "fe42418b48666ce811c0ab693748b10b"

object RetrofitInstance {
  val api: WeatherApi by lazy {
    Retrofit.Builder()
      .baseUrl("https://api.openweathermap.org/")
      .addConverterFactory(GsonConverterFactory.create())
      .build()
      .create(WeatherApi::class.java)
  }
}

class MainActivity : ComponentActivity() {

  private val viewModel: MainViewModel by viewModels {
    object : ViewModelProvider.Factory {
      override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val cityProvider = CityProvider(this@MainActivity)
        val api = RetrofitInstance.api
        @Suppress("UNCHECKED_CAST")
        return MainViewModel(api, cityProvider) as T
      }
    }
  }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    setContent {
      val state by viewModel.state.collectAsState()

      MainScreen(
        state = state,
        onRefresh = { viewModel.loadWeather(API_KEY) }
      )
    }

    viewModel.loadWeather(API_KEY)
  }
}
