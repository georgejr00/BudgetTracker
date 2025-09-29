package za.ac.cput.expense.ui.item

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import za.ac.cput.expense.data.Item
import za.ac.cput.expense.data.ItemsRepository
import java.text.NumberFormat

/*
 * ViewModel to validate and insert items in the Room database.
 */
class ItemEntryViewModel(private val itemsRepository: ItemsRepository) : ViewModel() {

    /*
     * Makes the current UI state stay
     */
    var itemUiState by mutableStateOf(ItemUiState())
        private set

    /*
    This function updates the "itemUiState" with a given value and also checks if the input value is valid.
     */
    fun updateUiState(itemDetails: ItemDetails) {
        itemUiState =
            ItemUiState(itemDetails = itemDetails, isEntryValid = validateInput(itemDetails))
    }

    /*
     * Inserts an Item in the Room database
     */
    suspend fun saveItem() {
        if (validateInput()) {
            itemsRepository.insertItem(itemUiState.itemDetails.toItem())
        }
    }

    private fun validateInput(uiState: ItemDetails = itemUiState.itemDetails): Boolean {
        return with(uiState) {
            name.isNotBlank() && price.isNotBlank() && category.isNotBlank()
        }
    }
}

/*
 * Represents the Ui State for each Item.
 */
data class ItemUiState(
    val itemDetails: ItemDetails = ItemDetails(),
    val isEntryValid: Boolean = false
)

data class ItemDetails(
    val id: Int = 0,
    val name: String = "",
    val price: String = "",
    val category: String = "",
)

/*
 This extension function converts "ItemUiState" to "Item" and sets the price to 0.0 if
 it's not a valid Double and sets the quantity to 0 if it's not a valid Int.
 */
fun ItemDetails.toItem(): Item = Item(
    id = id,
    name = name,
    price = price.toDoubleOrNull() ?: 0.0,
    category = category
)

fun Item.formatedPrice(): String {
    return NumberFormat.getCurrencyInstance().format(price)
}

/*
 * Extension function to convert Item to ItemUiState
 */
fun Item.toItemUiState(isEntryValid: Boolean = false): ItemUiState = ItemUiState(
    itemDetails = this.toItemDetails(),
    isEntryValid = isEntryValid
)

/*
 * Function to convert Item to ItemDetails
 */
fun Item.toItemDetails(): ItemDetails = ItemDetails(
    id = id,
    name = name,
    price = price.toString(),
    category = category
)
