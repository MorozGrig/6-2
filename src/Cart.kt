class Cart {
    private val productsInCart = mutableMapOf<Product, Int>()

    val products: List<Pair<Product, Int>>
        get() = productsInCart.toList()

    val totalCost: Int
        get() = productsInCart.entries.sumOf { it.key.price * it.value }

    val discountPercent: Int
        get() = when (totalCost) {
            in 0 until 5000 -> 0
            in 5000 until 15000 -> 5
            in 15000 until 50000 -> 10
            else -> 15
        }

    val discountAmount: Double
        get() = totalCost * discountPercent / 100.0

    val finalPrice: Double
        get() = totalCost - discountAmount

    fun addProduct(product: Product, quantity: Int) {
        productsInCart[product] = (productsInCart[product] ?: 0) + quantity
    }

    fun removeProduct(product: Product, quantity: Int) {
        val currentQty = productsInCart[product] ?: return
        val newQty = currentQty - quantity
        if (newQty > 0) {
            productsInCart[product] = newQty
        } else {
            productsInCart.remove(product)
        }
    }

    fun printState() {
        println("Содержимое корзины:")
        println("№  Наименование         Цена  Процент скидки  Цена со скидкой  Количество")
        products.forEachIndexed { index, (product, qty) ->
            val discount = discountPercent
            val priceWithoutDiscount = product.price
            val priceWithDiscount = priceWithoutDiscount * (100 - discount) / 100.0
            println("${index + 1}. ${product.name.padEnd(18)} $priceWithoutDiscount     $discount%       ${"%.2f".format(priceWithDiscount)}         $qty")
        }
        println("Общая сумма без скидки: $totalCost")
        println("Процент скидки: $discountPercent%")
        println("Сумма скидки: ${"%.2f".format(discountAmount)}")
        println("Итоговая сумма к оплате: ${"%.2f".format(finalPrice)}")
        println("------")
    }
}