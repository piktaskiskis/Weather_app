package mobilprietaismulti.oru_programele.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object WeatherRepository {
    private const val BASE_URL = "https://api.openweathermap.org/"
    private const val API_KEY = "6964a7639c78fcf937ce76093b9a1c2b"

    private val api: WeatherApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(WeatherApi::class.java)

    //Dabartinis oras
    suspend fun getCurrentWeather(
        city: String,
        units: String = "metric"
    ): Weather {
        val res = api.getWeather(city, API_KEY, units)
        return Weather(
            city = res.name,
            tempC = res.main.temp,
            condition = res.weather.firstOrNull()?.description ?: "Unknown",
            windKmh = res.wind.speed.toString(),
            pressureHpa = res.main.pressure
        )
    }

    //prognozė
    suspend fun getForecast(city: String, units: String = "metric"): List<ForecastDay> {
        val response = api.getForecast(city, API_KEY, units)

        return response.list
            .groupBy { it.dt_txt.substring(0, 10) } // sugrupuoja pagal dieną
            .map { (date, values) ->
                val avgTemp = values.map { it.main.temp }.average()
                val condition = values[values.size / 2].weather.firstOrNull()?.description ?: "Unknown" // maždaug dienos vidurio aprašymas

                ForecastDay(
                    date = date,
                    tempC = avgTemp,
                    condition = condition
                )
            }
    }

}
