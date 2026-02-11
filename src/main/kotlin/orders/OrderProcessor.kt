package orders

/**
 * Returns a human-readable description of the order status.
 * Use a `when` expression on [order].status:
 *   - Created  -> "Order {id} is new"
 *   - Paid     -> "Order {id} is paid"
 *   - Cancelled -> "Order {id} is cancelled: {reason}"
 */
fun processOrder(order: Order): String = with(order) {
    when (val status = status) {
        OrderStatus.Created ->
            "Order $id is new"

        OrderStatus.Paid ->
            "Order $id is paid"

        is OrderStatus.Cancelled ->
            "Order $id is cancelled: ${status.reason}"
    }
}