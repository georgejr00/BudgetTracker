package za.ac.cput.expense

import android.app.Application
import za.ac.cput.expense.data.AppContainer
import za.ac.cput.expense.data.AppDataContainer

class BudgetApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
