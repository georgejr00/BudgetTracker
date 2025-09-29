package za.ac.cput.expense.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import za.ac.cput.expense.BudgetApplication
import za.ac.cput.expense.ui.home.HomeViewModel
import za.ac.cput.expense.ui.item.ItemDetailsViewModel
import za.ac.cput.expense.ui.item.ItemEditViewModel
import za.ac.cput.expense.ui.item.ItemEntryViewModel

/*
 * Provides Factory to create instance of ViewModel for the entire Inventory app
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        // Initializer for ItemEditViewModel
        initializer {
            ItemEditViewModel(
                this.createSavedStateHandle(),
                budgetApplication().container.itemsRepository
            )
        }
        // Initializer for ItemEntryViewModel
        initializer {
            ItemEntryViewModel(budgetApplication().container.itemsRepository)
        }

        // Initializer for ItemDetailsViewModel
        initializer {
            ItemDetailsViewModel(
                this.createSavedStateHandle(),
                budgetApplication().container.itemsRepository
            )
        }

        // Initializer for HomeViewModel
        initializer {
            HomeViewModel(budgetApplication().container.itemsRepository)
        }
    }
}

/*
 * Extension function to queries for [Application] object and returns an instance of
 * [BudgetApplication].
 */
fun CreationExtras.budgetApplication(): BudgetApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as BudgetApplication)
