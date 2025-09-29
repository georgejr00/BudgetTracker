package za.ac.cput.expense.data

import kotlinx.coroutines.flow.Flow
import za.ac.cput.expense.data.Item

/*
 * Repository that provides CRUD for the database
 */
interface ItemsRepository {

    fun getAllItems(): Flow<List<Item>>
    /*
     * Retrieves all the items from the database
     */
    fun getAllItemsStream(): Flow<List<Item>>

    /*
     * Retrieves an item from the database that corresponds to the [id].
     */
    fun getItemStream(id: Int): Flow<Item?>

    /*
     * Insert item in the data source
     */
    suspend fun insertItem(item: Item)

    /*
     * Delete items from the database
     */
    suspend fun deleteItem(item: Item)

    /*
     * Updates items in the database
     */
    suspend fun updateItem(item: Item)


}
