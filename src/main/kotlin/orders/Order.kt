package orders

class Order(
    val id: Int
) : PriceCalculator {

    private val _products: MutableList<Product> = mutableListOf()

    val products: List<Product> get() = _products.toList()

    var status: OrderStatus = OrderStatus.Created
        private set

    fun addProduct(product: Product?) {
        product?.let { _products.add(it) }
    }


    fun removeProductById(productId: Int) {
        _products.indexOfFirst { it.id == productId }
            .takeIf { it >= 0 }
            ?.let { _products.removeAt(it) }
    }

    override fun calculateTotal(): Int {
        return _products.sumOf { it.price }
    }

    fun pay() {
        if (_products.isEmpty()) throw IllegalStateException("Cannot pay for empty order $id")
        status = OrderStatus.Paid
    }

    fun cancel(reason: String?) {
        status = OrderStatus.Cancelled(reason ?: "Unknown reason")
    }
}
