package za.ac.cput.expense.data

import android.content.Context

/*
 * Dependency injection for App container.
 */
interface AppContainer {
    val itemsRepository: ItemsRepository
}


class AppDataContainer(private val context: Context) : AppContainer {
    /*
     * Implementation for [ItemsRepository]
     */
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(BudgetDatabase.getDatabase(context).itemDao())
    }
}