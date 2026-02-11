package orders


fun Order.applyDiscount(
    discountPercent: Int,
    logger: ((String) -> Unit)? = null
) {
    if (discountPercent !in 0..100) {
        throw IllegalStateException("Discount must be between 0 and 100")
    }

    for (product in products) {
        val discountedPrice = product.price * (100 - discountPercent) / 100

        val finalPrice = if (discountedPrice < 1) 1 else discountedPrice

        val discountedProduct = product.copy(price = finalPrice)

        removeProductById(productId = product.id)

        addProduct(discountedProduct)

        logger?.invoke(
            "Product '${product.name}' (${product.price}₽) " +
                    "-> ${discountedProduct.price}₽ (-$discountPercent%)"
        )
    }

}
