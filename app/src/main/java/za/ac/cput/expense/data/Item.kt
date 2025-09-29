package za.ac.cput.expense.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/*
 * This is th entity data cass and each entity represents a column in the database.
 */
@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true) //this is the primary key (ID)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val category: String
)
