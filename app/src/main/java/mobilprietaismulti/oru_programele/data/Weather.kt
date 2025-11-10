package mobilprietaismulti.oru_programele.data

data class Weather(
    val city: String,
    val tempC: Double,
    val windKmh: String,
    val pressureHpa: Int,
    val condition: String,
)
