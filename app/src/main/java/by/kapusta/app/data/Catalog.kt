package by.kapusta.app.data

object Catalog {

    val stores = listOf(
        "Евроопт", "Копеечка", "Грошык", "Гринн",
        "Соседи", "Доброном", "Санта Импэкс", "Белмаркет"
    )

    val storeEmoji = mapOf(
        "Евроопт" to "🛒",
        "Копеечка" to "🪙",
        "Грошык" to "🥔",
        "Гринн" to "🌳",
        "Соседи" to "🏘️",
        "Доброном" to "🏡",
        "Санта Импэкс" to "❄️",
        "Белмаркет" to "🏪"
    )

    val storeFactor = mapOf(
        "Евроопт" to 0.96,
        "Копеечка" to 1.02,
        "Грошык" to 1.05,
        "Гринн" to 0.99,
        "Соседи" to 1.03,
        "Доброном" to 1.08,
        "Санта Импэкс" to 1.01,
        "Белмаркет" to 0.98
    )

    val appliances = listOf(
        "Плита" to "🍳",
        "Духовка" to "🥧",
        "Микроволновка" to "♨️",
        "Аэрогриль" to "🌀",
        "Мультиварка" to "🍚",
        "Тостер" to "🍞"
    )

    val diets = listOf(
        "Без ограничений" to "😋",
        "Вегетарианское" to "🥦",
        "С рыбой" to "🐟",
        "Без мяса" to "🥕",
        "Больше белка" to "💪",
        "Домашняя кухня" to "🏠",
        "Кето" to "🥑"
    )

    val styles = listOf(
        "Быстро" to "⚡",
        "Одна сковородка" to "🍳",
        "Готовить впрок" to "📦",
        "Больше клетчатки" to "🌾",
        "Как из доставки" to "🛵"
    )

    val allergies = listOf(
        "Орехи" to "🥜",
        "Яйца" to "🥚",
        "Глютен" to "🌾",
        "Морепродукты" to "🦐",
        "Соя" to "🫘",
        "Рыба" to "🐟",
        "Молоко" to "🥛",
        "Кунжут" to "🌰"
    )

    val dislikes = listOf(
        "Болгарский перец" to "🫑",
        "Острое" to "🌶️",
        "Грибы" to "🍄",
        "Помидоры" to "🍅",
        "Баклажаны" to "🍆",
        "Брокколи" to "🥦",
        "Лук" to "🧅",
        "Оливки" to "🫒",
        "Мёд" to "🍯"
    )

    val weekDays = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")

    val homeProducts = listOf(
        HomeProduct("Картофель", "🥔"),
        HomeProduct("Морковь", "🥕"),
        HomeProduct("Лук", "🧅"),
        HomeProduct("Чеснок", "🧄"),
        HomeProduct("Капуста", "🥬"),
        HomeProduct("Свёкла", "🫐"),
        HomeProduct("Огурцы", "🥒"),
        HomeProduct("Помидоры", "🍅"),
        HomeProduct("Болгарский перец", "🫑"),
        HomeProduct("Кабачок", "🥒"),
        HomeProduct("Баклажаны", "🍆"),
        HomeProduct("Яблоки", "🍎"),
        HomeProduct("Бананы", "🍌"),
        HomeProduct("Зелень", "🌿"),
        HomeProduct("Яйца", "🥚"),
        HomeProduct("Молоко", "🥛"),
        HomeProduct("Кефир", "🥛"),
        HomeProduct("Сметана", "🥣"),
        HomeProduct("Творог", "🧈"),
        HomeProduct("Сыр", "🧀"),
        HomeProduct("Масло сливочное", "🧈"),
        HomeProduct("Масло растительное", "🫗"),
        HomeProduct("Курица", "🍗"),
        HomeProduct("Фарш", "🥩"),
        HomeProduct("Рыба", "🐟"),
        HomeProduct("Консервы", "🥫"),
        HomeProduct("Тушёнка", "🥫"),
        HomeProduct("Колбаса", "🌭"),
        HomeProduct("Хлеб", "🍞"),
        HomeProduct("Макароны", "🍝"),
        HomeProduct("Рис", "🍚"),
        HomeProduct("Гречка", "🌾"),
        HomeProduct("Овсянка", "🥣"),
        HomeProduct("Мука", "🌾"),
        HomeProduct("Сахар", "🍬"),
        HomeProduct("Соль", "🧂"),
        HomeProduct("Мёд", "🍯"),
        HomeProduct("Томатная паста", "🥫"),
        HomeProduct("Фасоль", "🫘"),
        HomeProduct("Горох", "🫛"),
        HomeProduct("Брокколи", "🥦"),
        HomeProduct("Грибы", "🍄")
    )

    fun homeEmoji(product: String): String =
        homeProducts.firstOrNull { it.name == product }?.emoji ?: "🛒"

    fun dietEmoji(diet: String): String =
        diets.firstOrNull { it.first == diet }?.second ?: "😋"

    fun styleEmoji(style: String): String =
        styles.firstOrNull { it.first == style }?.second ?: "⚡"
}
