fun main() {
    val catalog = listOf(
        Product("Игровой ноутбук", 40000),
        Product("Беспроводная мышь", 1500),
        Product("Клавиатура", 3500),
        Product("Монитор", 20000),
        Product("Веб-камера", 4000),
        Product("USB-хаб", 1200),
        Product("Внешний HDD", 8000),
        Product("Наушники", 6000),
        Product("Смарт-часы", 10000),
        Product("Планшет", 25000),
        Product("Зарядное устройство", 2500),
        Product("Кабель HDMI", 900),
        Product("Диктофон", 3000),
        Product("Роутер", 5000),
        Product("Портативная колонка", 7000)
    )

    val cart = Cart()

    while (true) {
        println("Каталог товаров:")
        catalog.forEachIndexed { index, product ->
            println("${index + 1}. ${product.name} - ${product.price} руб.")
        }
        println(
            "\nМеню:\n" +
                    "1 - Добавить товар\n" +
                    "2 - Удалить товар\n" +
                    "3 - Завершить покупку\n" +
                    "Выберите действие:"
        )
        when (readLine()?.trim()) {
            "1" -> {
                println("Введите номер товара и количество через пробел:")
                val input = readLine()
                if (input.isNullOrBlank()) {
                    println("Ошибка: ввод не может быть пустым.")
                    continue
                }
                val parts = input.trim().split(" ")
                if (parts.size != 2) {
                    println("Ошибка: введите ровно два числа.")
                    continue
                }
                val productNumber = parts[0].toIntOrNull()
                val quantity = parts[1].toIntOrNull()
                if (productNumber == null || quantity == null || productNumber !in 1..catalog.size) {
                    println("Ошибка: неверный номер товара или количество.")
                    continue
                }
                if (quantity <= 0) {
                    println("Ошибка: количество должно быть положительным.")
                    continue
                }
                cart.addProduct(catalog[productNumber - 1], quantity)
                cart.printState()
            }

            "2" -> {
                if (cart.products.isEmpty()) {
                    println("Корзина пуста.")
                    continue
                }
                cart.printState()
                println("Введите номер товара и количество для удаления через пробел:")
                val input = readLine()
                if (input.isNullOrBlank()) {
                    println("Ошибка: ввод не может быть пустым.")
                    continue
                }
                val parts = input.trim().split(" ")
                if (parts.size != 2) {
                    println("Ошибка: введите ровно два числа.")
                    continue
                }
                val productNumber = parts[0].toIntOrNull()
                val quantity = parts[1].toIntOrNull()
                if (productNumber == null || quantity == null || productNumber !in 1..catalog.size) {
                    println("Ошибка: неверный номер товара или количество.")
                    continue
                }
                if (quantity <= 0) {
                    println("Ошибка: количество должно быть положительным.")
                    continue
                }
                cart.removeProduct(catalog[productNumber - 1], quantity)
                cart.printState()
            }

            "3" -> {
                println("Итоговое сообщение о покупке:")
                cart.printState()
                println("Спасибо за покупку!")
                break
            }

            else -> println("Неверный выбор. Пожалуйста, попробуйте ещё раз.")
        }
    }
}