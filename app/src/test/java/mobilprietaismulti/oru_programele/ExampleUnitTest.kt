package mobilprietaismulti.oru_programele

import mobilprietaismulti.oru_programele.ui.WeatherViewModel
import org.junit.Assert.*
import org.junit.Test

class WeatherViewModelTest {

    @Test
    fun addFavorite_addsCity() {
        val vm = WeatherViewModel()
        vm.addFavorite("Vilnius")

        assertTrue(vm.favorites.contains("Vilnius"))
    }
}
