package za.ac.cput.expense.ui.home

import za.ac.cput.expense.data.Item

/**This is the function of the Grandtotal.
 * It calculates the grand total price from the prices
 */
fun calculateGrandTotal(itemList: List<Item>): Double {
    var grandTotal = 0.0 // This is the variable for the Grandtotal
    for (item in itemList) {
        grandTotal += item.price
    }
    return grandTotal
}
