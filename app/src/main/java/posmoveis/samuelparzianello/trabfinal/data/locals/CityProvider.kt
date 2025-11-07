package posmoveis.samuelparzianello.trabfinal.data.locals

import android.content.Context
import posmoveis.samuelparzianello.trabfinal.R

class CityProvider(private val context: Context) {

  fun getRandomCity(): String {
    val inputStream = context.resources.openRawResource(R.raw.municipios)
    val cities = inputStream.bufferedReader().readLines()

    val cityName = cities.random().trim()

    return "$cityName,BR"
  }
}
