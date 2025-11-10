package mobilprietaismulti.oru_programele

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.assertIsDisplayed
import org.junit.Rule
import org.junit.Test
import mobilprietaismulti.oru_programele.ui.screens.FavoritesScreen
import mobilprietaismulti.oru_programele.ui.WeatherViewModel

class FavoritesScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun addButton_isVisible() {
        composeTestRule.setContent {
            FavoritesScreen(vm = WeatherViewModel())
        }

        composeTestRule.onNodeWithText("Add").assertIsDisplayed()
    }
}
