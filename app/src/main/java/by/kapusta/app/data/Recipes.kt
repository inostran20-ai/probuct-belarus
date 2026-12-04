package by.kapusta.app.data

object RecipeBook {

    val recipes: List<Recipe> = listOf(
        Recipe(
            id = "omelet",
            imageUrl = "https://www.themealdb.com/images/media/meals/hqaejl1695738653.jpg",
            title = "Омлет с помидорами и сыром",
            emoji = "🍳",
            meal = Meal.BREAKFAST,
            timeMin = 15,
            kcal = 320,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Домашняя кухня", "Кето"),
            styles = setOf("Быстро", "Одна сковородка"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Яйца", "6 шт", 3.20, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Молоко", "100 мл", 0.50, product = "Молоко", allergens = setOf("Молоко")),
                Ingredient("Помидор", "1 шт", 1.20, product = "Помидоры"),
                Ingredient("Сыр", "50 г", 2.00, product = "Сыр", allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Взбейте яйца с молоком и щепоткой соли до однородности.",
                "Помидор нарежьте кубиками, сыр натрите на крупной тёрке.",
                "Разогрейте сковороду с маслом, вылейте яйца.",
                "Когда низ схватится, разложите помидоры и посыпьте сыром.",
                "Сложите омлет пополам, накройте крышкой на 2 минуты."
            ),
            tip = "Крышка на сковороде = пышный омлет без переворота."
        ),
        Recipe(
            id = "oatmeal",
            imageUrl = "https://www.themealdb.com/images/media/meals/sng9bm1765320170.jpg",
            title = "Овсянка с бананом и мёдом",
            emoji = "🥣",
            meal = Meal.BREAKFAST,
            timeMin = 10,
            kcal = 290,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            excludes = setOf("Мёд"),
            ingredients = listOf(
                Ingredient("Овсяные хлопья", "200 г", 0.90, product = "Овсянка", allergens = setOf("Глютен")),
                Ingredient("Молоко", "300 мл", 1.40, product = "Молоко", allergens = setOf("Молоко")),
                Ingredient("Банан", "1 шт", 1.10, product = "Бананы"),
                Ingredient("Мёд", "1 ст. л.", 1.50, product = "Мёд")
            ),
            steps = listOf(
                "Вскипятите молоко с щепоткой соли.",
                "Всыпьте хлопья и варите 5–7 минут, помешивая.",
                "Банан нарежьте кружочками.",
                "Разложите по тарелкам, добавьте банан и мёд."
            ),
            tip = "Любите погуще — дайте каше постоять под крышкой 2 минуты."
        ),
        Recipe(
            id = "syrniki",
            imageUrl = "https://www.themealdb.com/images/media/meals/rwuyqx1511383174.jpg",
            title = "Сырники со сметаной",
            emoji = "🥞",
            meal = Meal.BREAKFAST,
            timeMin = 25,
            kcal = 380,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Как из доставки"),
            ingredients = listOf(
                Ingredient("Творог", "400 г", 3.50, product = "Творог", allergens = setOf("Молоко")),
                Ingredient("Яйцо", "1 шт", 0.55, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Мука", "3 ст. л.", 0.30, product = "Мука", allergens = setOf("Глютен")),
                Ingredient("Сахар", "2 ст. л.", 0.20, product = "Сахар"),
                Ingredient("Сметана", "100 г", 1.20, product = "Сметана", allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Разотрите творог с яйцом и сахаром.",
                "Добавьте муку, замесите мягкое тесто.",
                "Сформируйте шайбочки, обваляйте в муке.",
                "Жарьте на среднем огне по 3–4 минуты с каждой стороны.",
                "Подавайте со сметаной."
            ),
            tip = "Тесто липнет? Смочите руки водой — лепить станет легко."
        ),
        Recipe(
            id = "toast",
            imageUrl = "https://www.themealdb.com/images/media/meals/iydbwy1763816111.jpg",
            title = "Тост с творожным сыром и огурцом",
            emoji = "🥪",
            meal = Meal.BREAKFAST,
            timeMin = 5,
            kcal = 210,
            appliances = setOf("Тостер"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.40, product = "Хлеб", allergens = setOf("Глютен")),
                Ingredient("Творожный сыр", "50 г", 2.50, product = "Сыр", allergens = setOf("Молоко")),
                Ingredient("Огурец", "1 шт", 0.90, product = "Огурцы"),
                Ingredient("Яйцо варёное", "1 шт", 0.55, product = "Яйца", allergens = setOf("Яйца"))
            ),
            steps = listOf(
                "Подрумяньте хлеб в тостере.",
                "Намажьте творожным сыром.",
                "Выложите кружочки огурца и яйца.",
                "Посыпьте зеленью или щепоткой соли."
            ),
            tip = "Нет тостера — подсушите хлеб на сухой сковороде."
        ),
        Recipe(
            id = "overnight",
            imageUrl = "https://www.themealdb.com/images/media/meals/sng9bm1765320170.jpg",
            title = "Ленивая овсянка в банке",
            emoji = "🫙",
            meal = Meal.BREAKFAST,
            timeMin = 5,
            kcal = 260,
            appliances = setOf("Микроволновка"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Овсяные хлопья", "60 г", 0.30, product = "Овсянка", allergens = setOf("Глютен")),
                Ingredient("Молоко", "150 мл", 0.70, product = "Молоко", allergens = setOf("Молоко")),
                Ingredient("Банан", "1 шт", 1.10, product = "Бананы"),
                Ingredient("Ягоды замороженные", "100 г", 2.20, product = "Яблоки")
            ),
            steps = listOf(
                "Сложите в банку хлопья и ягоды.",
                "Залейте молоком, перемешайте.",
                "Грейте в микроволновке 90 секунд — или оставьте в холодильнике на ночь.",
                "Сверху выложите нарезанный банан."
            ),
            tip = "Готовите с вечера — завтрак сам ждёт вас утром."
        ),
        Recipe(
            id = "buckwheat_chicken",
            imageUrl = "https://www.themealdb.com/images/media/meals/wyxwsp1486979827.jpg",
            title = "Гречка с курицей и овощами",
            emoji = "🍗",
            meal = Meal.LUNCH,
            timeMin = 30,
            kcal = 520,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Гречка", "300 г", 1.20, product = "Гречка"),
                Ingredient("Куриное филе", "500 г", 6.50, product = "Курица"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Масло растительное", "2 ст. л.", 0.40, product = "Масло растительное")
            ),
            steps = listOf(
                "Курицу нарежьте кубиками, обжарьте до румяности.",
                "Добавьте лук и морковь, готовьте 5 минут.",
                "Всыпьте гречку, залейте водой 1:2, посолите.",
                "Тушите под крышкой 15 минут на слабом огне."
            ),
            tip = "Вчера на ужин — сегодня на работу: гречка вкуснее на второй день."
        ),
        Recipe(
            id = "chicken_soup",
            imageUrl = "https://www.themealdb.com/images/media/meals/7kb44y1763589084.jpg",
            title = "Куриный суп с вермишелью",
            emoji = "🍜",
            meal = Meal.LUNCH,
            timeMin = 40,
            kcal = 340,
            appliances = setOf("Плита"),
            diets = setOf("Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            ingredients = listOf(
                Ingredient("Курица (суповая часть)", "400 г", 4.50, product = "Курица"),
                Ingredient("Картофель", "3 шт", 0.90, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Вермишель", "100 г", 0.80, product = "Макароны", allergens = setOf("Глютен"))
            ),
            steps = listOf(
                "Залейте курицу 2 л воды, варите 20 минут, снимая пену.",
                "Добавьте нарезанный картофель, лук и морковь.",
                "Варите 10 минут, всыпьте вермишель.",
                "Готовьте ещё 5 минут, посолите по вкусу."
            ),
            tip = "Лавровый лист в конце — и суп как у бабушки."
        ),
        Recipe(
            id = "borscht",
            imageUrl = "https://www.themealdb.com/images/media/meals/zadvgb1699012544.jpg",
            title = "Борщ домашний",
            emoji = "🍲",
            meal = Meal.LUNCH,
            timeMin = 60,
            kcal = 410,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Свёкла", "1 шт", 0.70, product = "Свёкла"),
                Ingredient("Капуста", "300 г", 0.80, product = "Капуста"),
                Ingredient("Картофель", "3 шт", 0.90, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Томатная паста", "2 ст. л.", 0.90, product = "Томатная паста"),
                Ingredient("Говядина", "400 г", 9.00, product = "Фарш")
            ),
            steps = listOf(
                "Сварите бульон из говядины (40 минут), мясо нарежьте.",
                "Свёклу натрите, потушите с томатной пастой 10 минут.",
                "В бульон добавьте картофель, через 10 минут — капусту.",
                "Добавьте зажарку из лука и моркови, затем свёклу.",
                "Варите 5 минут, дайте настояться 15 минут."
            ),
            tip = "Ложка сметаны в тарелке — обязательный ритуал."
        ),
        Recipe(
            id = "tuna_pasta",
            imageUrl = "https://www.themealdb.com/images/media/meals/wvqpwt1468339226.jpg",
            title = "Паста с тунцом и помидорами",
            emoji = "🍝",
            meal = Meal.LUNCH,
            timeMin = 20,
            kcal = 480,
            appliances = setOf("Плита"),
            diets = setOf("С рыбой", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро", "Одна сковородка", "Как из доставки"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Макароны", "400 г", 2.20, product = "Макароны", allergens = setOf("Глютен")),
                Ingredient("Тунец в собственном соку", "1 банка", 5.50, product = "Консервы", allergens = setOf("Рыба")),
                Ingredient("Помидоры", "2 шт", 2.40, product = "Помидоры"),
                Ingredient("Чеснок", "2 зубчика", 0.30, product = "Чеснок"),
                Ingredient("Масло растительное", "2 ст. л.", 0.40, product = "Масло растительное")
            ),
            steps = listOf(
                "Отварите макароны до состояния аль денте.",
                "Помидоры нарежьте кубиками, чеснок измельчите.",
                "Обжарьте чеснок 30 секунд, добавьте помидоры, тушите 5 минут.",
                "Добавьте тунец, затем макароны, перемешайте."
            ),
            tip = "Половина банки томатов + ложка воды = соус, как в кафе."
        ),
        Recipe(
            id = "mushroom_rice",
            imageUrl = "https://www.themealdb.com/images/media/meals/wuyd2h1765655837.jpg",
            title = "Рис с грибами и сметаной",
            emoji = "🍄",
            meal = Meal.LUNCH,
            timeMin = 30,
            kcal = 430,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Одна сковородка", "Больше клетчатки"),
            excludes = setOf("Грибы"),
            ingredients = listOf(
                Ingredient("Шампиньоны", "400 г", 4.50, product = "Грибы"),
                Ingredient("Рис", "300 г", 1.50, product = "Рис"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Сметана", "100 г", 1.20, product = "Сметана", allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Обжарьте лук до прозрачности.",
                "Добавьте нарезанные грибы, готовьте 10 минут.",
                "Всыпьте рис, залейте водой 1:1.5.",
                "Тушите 15 минут, в конце добавьте сметану."
            ),
            tip = "Не солите грибы сразу — дайте им выпустить сок."
        ),
        Recipe(
            id = "keto_salad",
            imageUrl = "https://www.themealdb.com/images/media/meals/7ytdtz1784833420.jpg",
            title = "Салат с яйцом, сыром и сметаной",
            emoji = "🥗",
            meal = Meal.LUNCH,
            timeMin = 15,
            kcal = 290,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Кето", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Яйца", "3 шт", 1.65, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Сыр", "80 г", 3.20, product = "Сыр", allergens = setOf("Молоко")),
                Ingredient("Огурец", "1 шт", 0.90, product = "Огурцы"),
                Ingredient("Сметана", "2 ст. л.", 1.00, product = "Сметана", allergens = setOf("Молоко")),
                Ingredient("Зелень", "1 пучок", 1.20, product = "Зелень")
            ),
            steps = listOf(
                "Сварите яйца вкрутую (9 минут), остудите.",
                "Нарежьте яйца, сыр и огурец кубиками.",
                "Заправьте сметаной, посолите, посыпьте зеленью."
            ),
            tip = "Сварите яйца на 2 дня впрок — перекус готов всегда."
        ),
        Recipe(
            id = "cutlets",
            imageUrl = "https://www.themealdb.com/images/media/meals/72fgzj1764109947.jpg",
            title = "Котлеты с картофельным пюре",
            emoji = "🥩",
            meal = Meal.DINNER,
            timeMin = 45,
            kcal = 560,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок", "Как из доставки"),
            ingredients = listOf(
                Ingredient("Фарш", "500 г", 7.50, product = "Фарш"),
                Ingredient("Картофель", "800 г", 2.40, product = "Картофель"),
                Ingredient("Молоко", "100 мл", 0.50, product = "Молоко", allergens = setOf("Молоко")),
                Ingredient("Масло сливочное", "30 г", 1.00, product = "Масло сливочное", allergens = setOf("Молоко")),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Яйцо", "1 шт", 0.55, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Хлеб", "2 ломтика", 0.40, product = "Хлеб", allergens = setOf("Глютен"))
            ),
            steps = listOf(
                "Хлеб размочите в молоке, отожмите.",
                "Смешайте фарш, хлеб, яйцо, тёртый лук, посолите.",
                "Сформируйте котлеты, жарьте по 4 минуты с каждой стороны.",
                "Картофель отварите, разомните с маслом и молоком.",
                "Тушите котлеты под крышкой 10 минут."
            ),
            tip = "Влажными руками котлеты получаются ровнее и сочнее."
        ),
        Recipe(
            id = "baked_fish",
            imageUrl = "https://www.themealdb.com/images/media/meals/ysxwuq1487323065.jpg",
            title = "Рыба, запечённая с овощами",
            emoji = "🐟",
            meal = Meal.DINNER,
            timeMin = 35,
            kcal = 380,
            appliances = setOf("Духовка"),
            diets = setOf("С рыбой", "Без мяса", "Больше белка", "Кето", "Домашняя кухня"),
            styles = setOf("Как из доставки", "Больше клетчатки"),
            excludes = setOf("Болгарский перец", "Баклажаны"),
            ingredients = listOf(
                Ingredient("Рыба (минтай/хек)", "600 г", 8.00, product = "Рыба", allergens = setOf("Рыба")),
                Ingredient("Кабачок", "1 шт", 1.80, product = "Кабачок"),
                Ingredient("Болгарский перец", "1 шт", 2.50, product = "Болгарский перец"),
                Ingredient("Баклажан", "1 шт", 2.20, product = "Баклажаны"),
                Ingredient("Лимон", "0.5 шт", 1.50, product = "Яблоки")
            ),
            steps = listOf(
                "Рыбу сбрызните лимонным соком, посолите.",
                "Овощи нарежьте кружочками.",
                "Выложите всё в форму, слегка полейте маслом.",
                "Запекайте 25 минут при 200 °C."
            ),
            tip = "Фольга сверху первые 15 минут — рыба останется сочной."
        ),
        Recipe(
            id = "ragu",
            imageUrl = "https://www.themealdb.com/images/media/meals/qvrwpt1511181864.jpg",
            title = "Овощное рагу с фасолью",
            emoji = "🥘",
            meal = Meal.DINNER,
            timeMin = 40,
            kcal = 350,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Готовить впрок", "Одна сковородка", "Больше клетчатки"),
            excludes = setOf("Болгарский перец", "Помидоры"),
            ingredients = listOf(
                Ingredient("Кабачок", "1 шт", 1.80, product = "Кабачок"),
                Ingredient("Болгарский перец", "1 шт", 2.50, product = "Болгарский перец"),
                Ingredient("Помидоры", "2 шт", 2.40, product = "Помидоры"),
                Ingredient("Фасоль консервированная", "1 банка", 2.80, product = "Фасоль"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь")
            ),
            steps = listOf(
                "Обжарьте лук и морковь 5 минут.",
                "Добавьте кабачок и перец, готовьте 10 минут.",
                "Всыпьте помидоры и фасоль, тушите 15 минут.",
                "Посолите, добавьте зелень по вкусу."
            ),
            tip = "Фасоль даёт белок — мясо тут совсем не нужно."
        ),
        Recipe(
            id = "chicken_kefir",
            imageUrl = "https://www.themealdb.com/images/media/meals/wyxwsp1486979827.jpg",
            title = "Курица в кефире с салатом",
            emoji = "🍗",
            meal = Meal.DINNER,
            timeMin = 30,
            kcal = 420,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Кето", "Домашняя кухня"),
            styles = setOf("Быстро", "Как из доставки"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Куриное филе", "500 г", 6.50, product = "Курица"),
                Ingredient("Кефир", "200 мл", 0.90, product = "Кефир", allergens = setOf("Молоко")),
                Ingredient("Чеснок", "2 зубчика", 0.30, product = "Чеснок"),
                Ingredient("Огурцы", "2 шт", 1.80, product = "Огурцы"),
                Ingredient("Помидоры", "2 шт", 2.40, product = "Помидоры"),
                Ingredient("Зелень", "1 пучок", 1.20, product = "Зелень")
            ),
            steps = listOf(
                "Филе замаринуйте в кефире с чесноком на 15 минут.",
                "Обжарьте на сильном огне по 4 минуты с каждой стороны.",
                "Нарежьте огурцы и помидоры, смешайте салат.",
                "Подавайте курицу с салатом и зеленью."
            ),
            tip = "Кефир делает курицу нежной даже без долгого маринования."
        ),
        Recipe(
            id = "multicooker_buckwheat",
            imageUrl = "https://www.themealdb.com/images/media/meals/5r5rvx1763287943.jpg",
            title = "Гречка с тушёнкой в мультиварке",
            emoji = "🍚",
            meal = Meal.DINNER,
            timeMin = 50,
            kcal = 470,
            appliances = setOf("Мультиварка"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок", "Одна сковородка"),
            ingredients = listOf(
                Ingredient("Гречка", "300 г", 1.20, product = "Гречка"),
                Ingredient("Тушёнка", "1 банка", 5.00, product = "Тушёнка"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь")
            ),
            steps = listOf(
                "На режиме «Жарка» обжарьте лук и морковь.",
                "Добавьте тушёнку, разомните вилкой.",
                "Всыпьте гречку, залейте водой 1:2, посолите.",
                "Режим «Крупа» или «Плов» — и можно отдыхать."
            ),
            tip = "Мультиварка сама выключится — идеальный ужин в конце тяжёлого дня."
        ),
        Recipe(
            id = "plov",
            imageUrl = "https://www.themealdb.com/images/media/meals/kos9av1699014767.jpg",
            title = "Плов с курицей",
            emoji = "🍛",
            meal = Meal.DINNER,
            timeMin = 60,
            kcal = 540,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Острое"),
            ingredients = listOf(
                Ingredient("Рис", "400 г", 2.00, product = "Рис"),
                Ingredient("Курица", "500 г", 6.50, product = "Курица"),
                Ingredient("Морковь", "2 шт", 1.20, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Масло растительное", "3 ст. л.", 0.60, product = "Масло растительное")
            ),
            steps = listOf(
                "Обжарьте курицу до золотистой корочки.",
                "Добавьте лук и морковь соломкой, готовьте 7 минут.",
                "Всыпьте рис, залейте горячей водой на 1.5 см выше риса.",
                "Тушите под крышкой 25 минут, не перемешивая."
            ),
            tip = "Не мешайте рис после заливки — иначе будет каша."
        ),
        Recipe(
            id = "wings",
            imageUrl = "https://www.themealdb.com/images/media/meals/feh9k21784665694.jpg",
            title = "Крылышки в аэрогриле",
            emoji = "🔥",
            meal = Meal.DINNER,
            timeMin = 40,
            kcal = 500,
            appliances = setOf("Аэрогриль"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Как из доставки"),
            excludes = setOf("Острое"),
            ingredients = listOf(
                Ingredient("Куриные крылышки", "700 г", 6.00, product = "Курица"),
                Ingredient("Специи для курицы", "1 пакетик", 1.00, product = "Соль"),
                Ingredient("Картофель", "600 г", 1.80, product = "Картофель")
            ),
            steps = listOf(
                "Крылышки обсушите и натрите специями.",
                "Картофель нарежьте дольками, слегка полейте маслом.",
                "Выложите на решётку аэрогриля.",
                "Готовьте 30 минут при 200 °C, перевернув раз."
            ),
            tip = "Дольки картофеля кладите под крылышки — пропитаются соком."
        ),
        Recipe(
            id = "cottage_snack",
            imageUrl = "https://www.themealdb.com/images/media/meals/w0rsga1782683912.jpg",
            title = "Творог с яблоком и мёдом",
            emoji = "🍎",
            meal = Meal.SNACK,
            timeMin = 5,
            kcal = 190,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            excludes = setOf("Мёд"),
            ingredients = listOf(
                Ingredient("Творог", "200 г", 1.80, product = "Творог", allergens = setOf("Молоко")),
                Ingredient("Яблоко", "1 шт", 0.80, product = "Яблоки"),
                Ingredient("Мёд", "1 ст. л.", 1.50, product = "Мёд")
            ),
            steps = listOf(
                "Яблоко нарежьте кубиками.",
                "Смешайте с творогом, полейте мёдом."
            ),
            tip = "Горсть грецких орехов превращает перекус в полноценный полдник."
        ),
        Recipe(
            id = "yogurt_nuts",
            imageUrl = "https://www.themealdb.com/images/media/meals/y2irzl1585563479.jpg",
            title = "Кефир с бананом и орехами",
            emoji = "🍌",
            meal = Meal.SNACK,
            timeMin = 3,
            kcal = 230,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро"),
            excludes = setOf("Орехи"),
            ingredients = listOf(
                Ingredient("Кефир", "300 мл", 1.80, product = "Кефир", allergens = setOf("Молоко")),
                Ingredient("Орехи", "30 г", 2.50, product = "Орехи", allergens = setOf("Орехи")),
                Ingredient("Банан", "1 шт", 1.10, product = "Бананы")
            ),
            steps = listOf(
                "Банан нарежьте кружочками.",
                "Смешайте с кефиром, посыпьте рублеными орехами."
            ),
            tip = "Классный перекус перед тренировкой."
        ),
        Recipe(
            id = "veggie_sticks",
            imageUrl = "https://www.themealdb.com/images/media/meals/7ytdtz1784833420.jpg",
            title = "Овощные палочки с творожным соусом",
            emoji = "🥕",
            meal = Meal.SNACK,
            timeMin = 7,
            kcal = 150,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Кето", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Огурец", "1 шт", 0.90, product = "Огурцы"),
                Ingredient("Творог", "150 г", 1.40, product = "Творог", allergens = setOf("Молоко")),
                Ingredient("Зелень", "0.5 пучка", 0.60, product = "Зелень")
            ),
            steps = listOf(
                "Морковь и огурец нарежьте длинными палочками.",
                "Взбейте творог с зеленью и щепоткой соли.",
                "Подавайте палочки с соусом."
            ),
            tip = "Хрустим и худеем — соус можно сделать заранее."
        ),
        Recipe(
            id = "eggs_bacon",
            imageUrl = "https://www.themealdb.com/images/media/meals/t5rgav1784659936.jpg",
            title = "Яичница с беконом и тостами",
            emoji = "🍳",
            meal = Meal.BREAKFAST,
            timeMin = 12,
            kcal = 410,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня", "Кето"),
            styles = setOf("Быстро", "Одна сковородка"),
            ingredients = listOf(
                Ingredient("Яйца", "3 шт", 1.65, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Бекон", "100 г", 2.50, product = "Колбаса"),
                Ingredient("Хлеб", "2 ломтика", 0.40, product = "Хлеб", allergens = setOf("Глютен"))
            ),
            steps = listOf(
                "Обжарьте бекон до хрустящей корочки.",
                "Выложите бекон, влейте яйца на той же сковороде.",
                "Подрумяньте хлеб и соберите тосты.",
                "Подавайте яичницу с тостами и беконом."
            ),
            tip = "Бекон даёт достаточно жира — масло не понадобится."
        ),
        Recipe(
            id = "pancakes",
            imageUrl = "https://www.themealdb.com/images/media/meals/rwuyqx1511383174.jpg",
            title = "Блины на кефире",
            emoji = "🥞",
            meal = Meal.BREAKFAST,
            timeMin = 30,
            kcal = 360,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Как из доставки", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Мука", "300 г", 0.50, product = "Мука", allergens = setOf("Глютен")),
                Ingredient("Кефир", "300 мл", 1.80, product = "Кефир", allergens = setOf("Молоко")),
                Ingredient("Яйца", "2 шт", 1.10, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Сахар", "2 ст. л.", 0.20, product = "Сахар"),
                Ingredient("Масло растительное", "2 ст. л.", 0.40, product = "Масло растительное")
            ),
            steps = listOf(
                "Смешайте яйца с сахаром, влейте кефир.",
                "Всыпьте муку, замесите тесто без комков.",
                "Выпекайте на горячей сковороде по 1–2 минуты с каждой стороны.",
                "Стопку блинов подавайте с чем любите."
            ),
            tip = "Остатки можно заморозить — завтрак на неделю готов."
        ),
        Recipe(
            id = "sandwich_kolbasa",
            imageUrl = "https://www.themealdb.com/images/media/meals/djdg8l1784578885.jpg",
            title = "Сэндвич с колбасой и сыром",
            emoji = "🥪",
            meal = Meal.BREAKFAST,
            timeMin = 6,
            kcal = 320,
            appliances = setOf("Тостер"),
            diets = setOf("Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.40, product = "Хлеб", allergens = setOf("Глютен")),
                Ingredient("Колбаса", "60 г", 1.50, product = "Колбаса"),
                Ingredient("Сыр", "40 г", 1.60, product = "Сыр", allergens = setOf("Молоко")),
                Ingredient("Огурец", "0.5 шт", 0.45, product = "Огурцы")
            ),
            steps = listOf(
                "Подрумяньте хлеб в тостере.",
                "Выложите колбасу и сыр между ломтями.",
                "Добавьте кружочки огурца."
            ),
            tip = "Прогрейте сэндвич 30 секунд в микроволновке — сыр расплавится."
        ),
        Recipe(
            id = "pea_soup",
            imageUrl = "https://www.themealdb.com/images/media/meals/xxtsvx1511814083.jpg",
            title = "Гороховый суп с копчёностями",
            emoji = "🫛",
            meal = Meal.LUNCH,
            timeMin = 55,
            kcal = 390,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            ingredients = listOf(
                Ingredient("Горох колотый", "250 г", 1.00, product = "Горох"),
                Ingredient("Копчёная грудинка", "200 г", 4.00, product = "Колбаса"),
                Ingredient("Картофель", "2 шт", 0.60, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук")
            ),
            steps = listOf(
                "Промойте горох, залейте 2 л воды, варите 30 минут.",
                "Добавьте картофель, лук и морковь.",
                "Всыпьте грудинку, варите ещё 15 минут.",
                "Посолите, дайте настояться 10 минут."
            ),
            tip = "Замочите горох с вечера — суп сварится вдвое быстрее."
        ),
        Recipe(
            id = "navy_pasta",
            imageUrl = "https://www.themealdb.com/images/media/meals/wvqpwt1468339226.jpg",
            title = "Макароны по-флотски",
            emoji = "🍝",
            meal = Meal.LUNCH,
            timeMin = 25,
            kcal = 520,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро", "Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Макароны", "400 г", 2.20, product = "Макароны", allergens = setOf("Глютен")),
                Ingredient("Фарш", "300 г", 4.50, product = "Фарш"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь")
            ),
            steps = listOf(
                "Отварите макароны до готовности.",
                "Обжарьте фарш с луком и морковью 10 минут.",
                "Соедините с макаронами, прогрейте 3 минуты."
            ),
            tip = "Дешевле и быстрее этого обеда на белке просто нет."
        ),
        Recipe(
            id = "chicken_egg_salad",
            imageUrl = "https://www.themealdb.com/images/media/meals/pk8wtn1763758591.jpg",
            title = "Салат с курицей и яйцом",
            emoji = "🥗",
            meal = Meal.LUNCH,
            timeMin = 20,
            kcal = 310,
            appliances = setOf(),
            diets = setOf("Больше белка", "Кето", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Куриное филе варёное", "200 г", 2.60, product = "Курица"),
                Ingredient("Яйца", "2 шт", 1.10, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Огурец", "1 шт", 0.90, product = "Огурцы"),
                Ingredient("Сметана", "2 ст. л.", 1.00, product = "Сметана", allergens = setOf("Молоко")),
                Ingredient("Зелень", "0.5 пучка", 0.60, product = "Зелень")
            ),
            steps = listOf(
                "Отварите филе и яйца, остудите.",
                "Нарежьте всё кубиками.",
                "Заправьте сметаной, посолите, посыпьте зеленью."
            ),
            tip = "Курицу можно отварить накануне с обедом."
        ),
        Recipe(
            id = "rice_veggie_egg",
            imageUrl = "https://www.themealdb.com/images/media/meals/wuyd2h1765655837.jpg",
            title = "Рис с овощами и яйцом",
            emoji = "🍚",
            meal = Meal.LUNCH,
            timeMin = 25,
            kcal = 420,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Одна сковородка", "Больше клетчатки", "Как из доставки"),
            excludes = setOf("Болгарский перец"),
            ingredients = listOf(
                Ingredient("Рис", "300 г", 1.50, product = "Рис"),
                Ingredient("Яйца", "2 шт", 1.10, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Болгарский перец", "1 шт", 2.50, product = "Болгарский перец"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Масло растительное", "1 ст. л.", 0.20, product = "Масло растительное")
            ),
            steps = listOf(
                "Отварите рис до готовности.",
                "Обжарьте лук, морковь и перец 7 минут.",
                "Вбейте яйца, перемешайте, добавьте рис.",
                "Прогрейте 3 минуты, посолите."
            ),
            tip = "Вчерашний рис для этого блюда подходит идеально."
        ),
        Recipe(
            id = "tefteli",
            imageUrl = "https://www.themealdb.com/images/media/meals/72fgzj1764109947.jpg",
            title = "Тефтели в томатном соусе с рисом",
            emoji = "🍖",
            meal = Meal.DINNER,
            timeMin = 50,
            kcal = 530,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок", "Как из доставки"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Фарш", "400 г", 6.00, product = "Фарш"),
                Ingredient("Рис", "150 г", 0.80, product = "Рис"),
                Ingredient("Лук", "1 шт", 0.40, product = "Лук"),
                Ingredient("Томатная паста", "2 ст. л.", 0.90, product = "Томатная паста"),
                Ingredient("Сметана", "2 ст. л.", 1.00, product = "Сметана", allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Смешайте фарш с половиной отваренного риса и тёртым луком.",
                "Скатайте шарики, обжарьте слегка.",
                "Томатную пасту разведите водой со сметаной, залейте тефтели.",
                "Тушите под крышкой 25 минут, подавайте с рисом."
            ),
            tip = "Соус загустеет от риса — не переживайте, если покажется жидким."
        ),
        Recipe(
            id = "oven_chicken_potato",
            imageUrl = "https://www.themealdb.com/images/media/meals/nlxald1764112200.jpg",
            title = "Курица с картошкой в духовке",
            emoji = "🍗",
            meal = Meal.DINNER,
            timeMin = 60,
            kcal = 560,
            appliances = setOf("Духовка"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок", "Как из доставки"),
            ingredients = listOf(
                Ingredient("Курица", "700 г", 7.50, product = "Курица"),
                Ingredient("Картофель", "800 г", 2.40, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Чеснок", "2 зубчика", 0.30, product = "Чеснок"),
                Ingredient("Масло растительное", "2 ст. л.", 0.40, product = "Масло растительное")
            ),
            steps = listOf(
                "Курицу натрите чесноком и солью.",
                "Картофель и морковь нарежьте, смешайте с маслом.",
                "Выложите всё на противень.",
                "Запекайте 45 минут при 200 °C."
            ),
            tip = "Один противень — и ужин, и гарнир готовы одновременно."
        ),
        Recipe(
            id = "pasta_broccoli",
            imageUrl = "https://www.themealdb.com/images/media/meals/wvqpwt1468339226.jpg",
            title = "Паста с сыром и брокколи",
            emoji = "🥦",
            meal = Meal.DINNER,
            timeMin = 20,
            kcal = 440,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Одна сковородка", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Макароны", "350 г", 1.90, product = "Макароны", allergens = setOf("Глютен")),
                Ingredient("Брокколи", "300 г", 3.00, product = "Брокколи"),
                Ingredient("Сыр", "100 г", 4.00, product = "Сыр", allergens = setOf("Молоко")),
                Ingredient("Сметана", "100 г", 1.20, product = "Сметана", allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Отварите макароны, за 3 минуты до готовности всыпьте брокколи.",
                "Слейте воду, оставив полстакана.",
                "Добавьте сметану и тёртый сыр, перемешайте.",
                "Прогрейте до расплавления сыра."
            ),
            tip = "Полстакана воды от варки сделает соус шелковым."
        ),
        Recipe(
            id = "sandwich_snack",
            imageUrl = "https://www.themealdb.com/images/media/meals/djdg8l1784578885.jpg",
            title = "Бутерброды с сыром и колбасой",
            emoji = "🥖",
            meal = Meal.SNACK,
            timeMin = 5,
            kcal = 240,
            appliances = setOf(),
            diets = setOf("Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.40, product = "Хлеб", allergens = setOf("Глютен")),
                Ingredient("Сыр", "40 г", 1.60, product = "Сыр", allergens = setOf("Молоко")),
                Ingredient("Колбаса", "40 г", 1.20, product = "Колбаса"),
                Ingredient("Огурец", "0.5 шт", 0.45, product = "Огурцы")
            ),
            steps = listOf(
                "Нарежьте сыр, колбасу и огурец.",
                "Соберите бутерброды."
            ),
            tip = "Классика, которая всегда выручает."
        ),
        Recipe(
            id = "fruit_plate",
            imageUrl = "https://www.themealdb.com/images/media/meals/dk70uv1784670127.jpg",
            title = "Фруктовая тарелка",
            emoji = "🍌",
            meal = Meal.SNACK,
            timeMin = 3,
            kcal = 160,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Яблоки", "2 шт", 1.60, product = "Яблоки"),
                Ingredient("Бананы", "2 шт", 2.20, product = "Бананы")
            ),
            steps = listOf(
                "Вымойте фрукты.",
                "Нарежьте дольками и выложите на тарелку."
            ),
            tip = "Самый честный перекус без единой кастрюли."
        ),
        Recipe(
            id = "boiled_egg_veggies",
            imageUrl = "https://www.themealdb.com/images/media/meals/1529446137.jpg",
            title = "Яйцо с морковью и огурцом",
            emoji = "🥚",
            meal = Meal.SNACK,
            timeMin = 10,
            kcal = 140,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Кето", "Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Яйца", "2 шт", 1.10, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Огурец", "1 шт", 0.90, product = "Огурцы")
            ),
            steps = listOf(
                "Сварите яйца вкрутую (9 минут).",
                "Нарежьте морковь и огурец брусками.",
                "Подавайте с щепоткой соли."
            ),
            tip = "Сварите яйца заранее — перекус за 30 секунд."
        )
    )
}
