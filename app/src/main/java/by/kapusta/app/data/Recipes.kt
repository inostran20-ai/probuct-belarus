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
                Ingredient("Яйца", "6 шт", 2.70, allergens = setOf("Яйца")),
                Ingredient("Молоко", "100 мл", 0.22, allergens = setOf("Молоко")),
                Ingredient("Помидор", "1 шт", 1.00),
                Ingredient("Сыр", "50 г", 1.20, allergens = setOf("Молоко"))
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
                Ingredient("Овсяные хлопья", "200 г", 0.44, allergens = setOf("Глютен")),
                Ingredient("Молоко", "300 мл", 0.66, allergens = setOf("Молоко")),
                Ingredient("Банан", "1 шт", 0.72),
                Ingredient("Мёд", "1 ст. л.", 0.38)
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
                Ingredient("Творог", "400 г", 2.72, allergens = setOf("Молоко")),
                Ingredient("Яйцо", "1 шт", 0.45, allergens = setOf("Яйца")),
                Ingredient("Мука", "3 ст. л.", 0.10, allergens = setOf("Глютен")),
                Ingredient("Сахар", "2 ст. л.", 0.10),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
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
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен")),
                Ingredient("Творожный сыр", "50 г", 1.40, allergens = setOf("Молоко")),
                Ingredient("Огурец", "1 шт", 0.70),
                Ingredient("Яйцо варёное", "1 шт", 0.45, allergens = setOf("Яйца"))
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
            imageUrl = "https://www.themealdb.com/images/media/meals/oe8rg51699014028.jpg",
            title = "Ленивая овсянка в банке",
            emoji = "🫙",
            meal = Meal.BREAKFAST,
            timeMin = 5,
            kcal = 260,
            appliances = setOf("Микроволновка"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Овсяные хлопья", "60 г", 0.13, allergens = setOf("Глютен")),
                Ingredient("Молоко", "150 мл", 0.33, allergens = setOf("Молоко")),
                Ingredient("Банан", "1 шт", 0.72),
                Ingredient("Ягоды замороженные", "100 г", 2.00)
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
                Ingredient("Гречка", "300 г", 0.90),
                Ingredient("Куриное филе", "500 г", 6.50),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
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
                Ingredient("Курица (суповая часть)", "400 г", 4.20),
                Ingredient("Картофель", "3 шт", 0.90, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Вермишель", "100 г", 0.26, allergens = setOf("Глютен"))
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
                Ingredient("Капуста", "300 г", 0.48),
                Ingredient("Картофель", "3 шт", 0.90, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Говядина", "400 г", 6.40)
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
                Ingredient("Макароны", "400 г", 1.04, allergens = setOf("Глютен")),
                Ingredient("Тунец в собственном соку", "1 банка", 4.20, allergens = setOf("Рыба")),
                Ingredient("Помидоры", "2 шт", 2.00),
                Ingredient("Чеснок", "2 зубчика", 0.30, product = "Чеснок"),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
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
                Ingredient("Шампиньоны", "400 г", 4.40),
                Ingredient("Рис", "300 г", 1.08),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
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
                Ingredient("Яйца", "3 шт", 1.35, allergens = setOf("Яйца")),
                Ingredient("Сыр", "80 г", 1.92, allergens = setOf("Молоко")),
                Ingredient("Огурец", "1 шт", 0.70),
                Ingredient("Сметана", "2 ст. л.", 0.65, allergens = setOf("Молоко")),
                Ingredient("Зелень", "1 пучок", 1.70)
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
                Ingredient("Фарш", "500 г", 5.50),
                Ingredient("Картофель", "800 г", 0.96),
                Ingredient("Молоко", "100 мл", 0.22, allergens = setOf("Молоко")),
                Ingredient("Масло сливочное", "30 г", 0.81, allergens = setOf("Молоко")),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Яйцо", "1 шт", 0.45, allergens = setOf("Яйца")),
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен"))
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
                Ingredient("Рыба (минтай/хек)", "600 г", 7.20, allergens = setOf("Рыба")),
                Ingredient("Кабачок", "1 шт", 1.80, product = "Кабачок"),
                Ingredient("Болгарский перец", "1 шт", 1.50),
                Ingredient("Баклажан", "1 шт", 2.20, product = "Баклажаны"),
                Ingredient("Лимон", "0.5 шт", 0.45, product = "Яблоки")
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
                Ingredient("Болгарский перец", "1 шт", 1.50),
                Ingredient("Помидоры", "2 шт", 2.00),
                Ingredient("Фасоль консервированная", "1 банка", 2.60),
                Ingredient("Лук", "1 шт", 0.55),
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
            imageUrl = "https://www.themealdb.com/images/media/meals/04axct1763793018.jpg",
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
                Ingredient("Куриное филе", "500 г", 6.50),
                Ingredient("Кефир", "200 мл", 0.48, allergens = setOf("Молоко")),
                Ingredient("Чеснок", "2 зубчика", 0.30, product = "Чеснок"),
                Ingredient("Огурцы", "2 шт", 1.40),
                Ingredient("Помидоры", "2 шт", 2.00),
                Ingredient("Зелень", "1 пучок", 1.70)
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
                Ingredient("Гречка", "300 г", 0.90),
                Ingredient("Тушёнка", "1 банка", 3.80),
                Ingredient("Лук", "1 шт", 0.55),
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
                Ingredient("Рис", "400 г", 1.44),
                Ingredient("Курица", "500 г", 5.25),
                Ingredient("Морковь", "2 шт", 1.20, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Масло растительное", "3 ст. л.", 0.23)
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
                Ingredient("Куриные крылышки", "700 г", 7.35),
                Ingredient("Специи для курицы", "1 пакетик", 1.20),
                Ingredient("Картофель", "600 г", 0.72)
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
                Ingredient("Творог", "200 г", 1.36, allergens = setOf("Молоко")),
                Ingredient("Яблоко", "1 шт", 0.80, product = "Яблоки"),
                Ingredient("Мёд", "1 ст. л.", 0.38)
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
                Ingredient("Кефир", "300 мл", 0.72, allergens = setOf("Молоко")),
                Ingredient("Орехи", "30 г", 0.66, allergens = setOf("Орехи")),
                Ingredient("Банан", "1 шт", 0.72)
            ),
            steps = listOf(
                "Банан нарежьте кружочками.",
                "Смешайте с кефиром, посыпьте рублеными орехами."
            ),
            tip = "Классный перекус перед тренировкой."
        ),
        Recipe(
            id = "veggie_sticks",
            imageUrl = "https://www.themealdb.com/images/media/meals/ei21r61764365935.jpg",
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
                Ingredient("Огурец", "1 шт", 0.70),
                Ingredient("Творог", "150 г", 1.02, allergens = setOf("Молоко")),
                Ingredient("Зелень", "0.5 пучка", 0.85)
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
                Ingredient("Яйца", "3 шт", 1.35, allergens = setOf("Яйца")),
                Ingredient("Бекон", "100 г", 1.80),
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен"))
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
            imageUrl = "https://www.themealdb.com/images/media/meals/0206h11699013358.jpg",
            title = "Блины на кефире",
            emoji = "🥞",
            meal = Meal.BREAKFAST,
            timeMin = 30,
            kcal = 360,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Как из доставки", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Мука", "300 г", 0.48, allergens = setOf("Глютен")),
                Ingredient("Кефир", "300 мл", 0.72, allergens = setOf("Молоко")),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Сахар", "2 ст. л.", 0.10),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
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
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен")),
                Ingredient("Колбаса", "60 г", 1.08),
                Ingredient("Сыр", "40 г", 0.96, allergens = setOf("Молоко")),
                Ingredient("Огурец", "0.5 шт", 0.35)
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
                Ingredient("Горох колотый", "250 г", 0.62),
                Ingredient("Копчёная грудинка", "200 г", 3.60),
                Ingredient("Картофель", "2 шт", 0.60, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.55)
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
            imageUrl = "https://www.themealdb.com/images/media/meals/5fu4ew1760524857.jpg",
            title = "Макароны по-флотски",
            emoji = "🍝",
            meal = Meal.LUNCH,
            timeMin = 25,
            kcal = 520,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро", "Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Макароны", "400 г", 1.04, allergens = setOf("Глютен")),
                Ingredient("Фарш", "300 г", 3.30),
                Ingredient("Лук", "1 шт", 0.55),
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
                Ingredient("Куриное филе варёное", "200 г", 2.60),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Огурец", "1 шт", 0.70),
                Ingredient("Сметана", "2 ст. л.", 0.65, allergens = setOf("Молоко")),
                Ingredient("Зелень", "0.5 пучка", 0.85)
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
            imageUrl = "https://www.themealdb.com/images/media/meals/hblwvg1763478203.jpg",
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
                Ingredient("Рис", "300 г", 1.08),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Болгарский перец", "1 шт", 1.50),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Масло растительное", "1 ст. л.", 0.10)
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
            imageUrl = "https://www.themealdb.com/images/media/meals/8rfd4q1764112993.jpg",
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
                Ingredient("Фарш", "400 г", 4.40),
                Ingredient("Рис", "150 г", 0.54),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Сметана", "2 ст. л.", 0.65, allergens = setOf("Молоко"))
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
                Ingredient("Курица", "700 г", 7.35),
                Ingredient("Картофель", "800 г", 0.96),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Чеснок", "2 зубчика", 0.30, product = "Чеснок"),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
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
            imageUrl = "https://www.themealdb.com/images/media/meals/ustsqw1468250014.jpg",
            title = "Паста с сыром и брокколи",
            emoji = "🥦",
            meal = Meal.DINNER,
            timeMin = 20,
            kcal = 440,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Одна сковородка", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Макароны", "350 г", 0.91, allergens = setOf("Глютен")),
                Ingredient("Брокколи", "300 г", 2.85),
                Ingredient("Сыр", "100 г", 2.40, allergens = setOf("Молоко")),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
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
            imageUrl = "https://www.themealdb.com/images/media/meals/xutquv1505330523.jpg",
            title = "Бутерброды с сыром и колбасой",
            emoji = "🥖",
            meal = Meal.SNACK,
            timeMin = 5,
            kcal = 240,
            appliances = setOf(),
            diets = setOf("Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен")),
                Ingredient("Сыр", "40 г", 0.96, allergens = setOf("Молоко")),
                Ingredient("Колбаса", "40 г", 0.72),
                Ingredient("Огурец", "0.5 шт", 0.35)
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
                Ingredient("Бананы", "2 шт", 1.44)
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
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Огурец", "1 шт", 0.70)
            ),
            steps = listOf(
                "Сварите яйца вкрутую (9 минут).",
                "Нарежьте морковь и огурец брусками.",
                "Подавайте с щепоткой соли."
            ),
            tip = "Сварите яйца заранее — перекус за 30 секунд."
        ),
        Recipe(
            id = "omelet_veggies",
            imageUrl = "https://www.themealdb.com/images/media/meals/yvpuuy1511797244.jpg",
            title = "Омлет с овощами и зеленью",
            emoji = "🍳",
            meal = Meal.BREAKFAST,
            timeMin = 12,
            kcal = 280,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Больше белка", "Домашняя кухня", "Кето"),
            styles = setOf("Быстро", "Одна сковородка"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Яйца", "3 шт", 1.35, allergens = setOf("Яйца")),
                Ingredient("Молоко", "60 мл", 0.13, allergens = setOf("Молоко")),
                Ingredient("Помидор", "1 шт", 1.00),
                Ingredient("Зелень", "0.5 пучка", 0.85)
            ),
            steps = listOf(
                "Взбейте яйца с молоком и щепоткой соли.",
                "Помидор нарежьте кубиками.",
                "Вылейте яйца на разогретую сковороду.",
                "Добавьте помидоры и зелень, готовьте под крышкой 3 минуты."
            ),
            tip = "Зелень добавляйте в конце — так омлет останется пышным."
        ),
        Recipe(
            id = "oat_pancake",
            imageUrl = "https://www.themealdb.com/images/media/meals/eqnf3p1779649407.jpg",
            title = "Овсяноблин с сыром",
            emoji = "🥞",
            meal = Meal.BREAKFAST,
            timeMin = 15,
            kcal = 350,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Овсянка", "40 г", 0.10),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Молоко", "50 мл", 0.11, allergens = setOf("Молоко")),
                Ingredient("Сыр", "30 г", 0.72, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Смешайте овсянку, яйца и молоко, дайте постоять 5 минут.",
                "Вылейте на разогретую сковороду тонким слоем.",
                "Когда низ схватится, посыпьте сыром и сложите пополам.",
                "Обжарьте ещё минуту с каждой стороны."
            ),
            tip = "Овсянку можно смолоть в муку — блин будет нежнее."
        ),
        Recipe(
            id = "egg_in_bread",
            imageUrl = "https://www.themealdb.com/images/media/meals/47y6ii1765658818.jpg",
            title = "Яичница в хлебе",
            emoji = "🍞",
            meal = Meal.BREAKFAST,
            timeMin = 10,
            kcal = 300,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро", "Одна сковородка"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен")),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Масло растительное", "10 мл", 0.10)
            ),
            steps = listOf(
                "Вырежьте в ломтиках хлеба отверстие стаканом.",
                "Разогрейте масло и положите хлеб на сковороду.",
                "Вбейте по яйцу в каждое отверстие.",
                "Жарьте 3 минуты, переверните и доведите до готовности."
            ),
            tip = "Вырезанный мякиш поджарьте рядом — это лучший бонус к завтраку."
        ),
        Recipe(
            id = "rice_milk_kasha",
            imageUrl = "https://www.themealdb.com/images/media/meals/hyk47c1762772689.jpg",
            title = "Рисовая каша с яблоком",
            emoji = "🍚",
            meal = Meal.BREAKFAST,
            timeMin = 25,
            kcal = 320,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            ingredients = listOf(
                Ingredient("Рис", "80 г", 0.29),
                Ingredient("Молоко", "250 мл", 0.55, allergens = setOf("Молоко")),
                Ingredient("Яблоко", "1 шт", 0.90, product = "Яблоки"),
                Ingredient("Сахар", "10 г", 0.10)
            ),
            steps = listOf(
                "Отварите рис до полуготовности.",
                "Добавьте молоко, сахар и нарезанное яблоко.",
                "Варите на слабом огне 10 минут, помешивая.",
                "Дайте настояться под крышкой 5 минут."
            ),
            tip = "Каша густеет при остывании — на завтрак разбавьте молоком."
        ),
        Recipe(
            id = "shchi",
            imageUrl = "https://www.themealdb.com/images/media/meals/60oc3k1699009846.jpg",
            title = "Щи с курицей",
            emoji = "🍲",
            meal = Meal.LUNCH,
            timeMin = 40,
            kcal = 310,
            appliances = setOf("Плита"),
            diets = setOf("Домашняя кухня", "Больше белка"),
            styles = setOf("Готовить впрок", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Курица", "200 г", 2.10),
                Ingredient("Капуста", "300 г", 0.48),
                Ingredient("Картофель", "2 шт", 0.80, product = "Картофель"),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Лук", "1 шт", 0.55)
            ),
            steps = listOf(
                "Отварите курицу 20 минут, достаньте и разберите на волокна.",
                "В бульон добавьте картофель, через 10 минут — капусту.",
                "Обжарьте лук с морковью и отправьте в кастрюлю.",
                "Верните курицу, варите ещё 5 минут."
            ),
            tip = "На второй день щи становятся только вкуснее."
        ),
        Recipe(
            id = "goulash_mash",
            imageUrl = "https://www.themealdb.com/images/media/meals/cyuhwp1764362103.jpg",
            title = "Гуляш из фарша с пюре",
            emoji = "🥘",
            meal = Meal.LUNCH,
            timeMin = 35,
            kcal = 450,
            appliances = setOf("Плита"),
            diets = setOf("Домашняя кухня", "Больше белка"),
            styles = setOf("Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Фарш", "250 г", 2.75),
                Ingredient("Картофель", "3 шт", 1.20, product = "Картофель"),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Масло растительное", "20 мл", 0.10)
            ),
            steps = listOf(
                "Обжарьте лук, добавьте фарш и готовьте 7 минут.",
                "Положите томатную пасту, влейте полстакана воды, тушите 15 минут.",
                "Картофель отварите и разомните с маслом.",
                "Подавайте гуляш поверх пюре."
            ),
            tip = "Тушите фарш подольше — соус станет насыщеннее."
        ),
        Recipe(
            id = "buckwheat_mushroom",
            imageUrl = "https://www.themealdb.com/images/media/meals/0r7y5n1782681336.jpg",
            title = "Гречка с грибами и луком",
            emoji = "🍄",
            meal = Meal.LUNCH,
            timeMin = 25,
            kcal = 330,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Гречка", "100 г", 0.30),
                Ingredient("Грибы", "200 г", 2.20),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Масло растительное", "20 мл", 0.10)
            ),
            steps = listOf(
                "Отварите гречку до готовности.",
                "Обжарьте лук, добавьте грибы и готовьте 10 минут.",
                "Смешайте гречку с грибами, прогрейте пару минут."
            ),
            tip = "Не промывайте грибы — протрите влажной губкой, так они не наберут воду."
        ),
        Recipe(
            id = "chicken_cream_rice",
            imageUrl = "https://www.themealdb.com/images/media/meals/er4d081765186828.jpg",
            title = "Курица в сливочном соусе с рисом",
            emoji = "🍛",
            meal = Meal.LUNCH,
            timeMin = 30,
            kcal = 480,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Курица", "250 г", 2.62),
                Ingredient("Рис", "100 г", 0.36),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко")),
                Ingredient("Лук", "1 шт", 0.55)
            ),
            steps = listOf(
                "Обжарьте кусочки курицы до золотистого цвета.",
                "Добавьте лук, через 5 минут — сметану и немного воды.",
                "Тушите под крышкой 10 минут.",
                "Подавайте с отварным рисом, полив соусом."
            ),
            tip = "Пара ложек соуса в рис — и гарнир уже не сухой."
        ),
        Recipe(
            id = "mac_cheese",
            imageUrl = "https://www.themealdb.com/images/media/meals/kpiu4t1782242131.jpg",
            title = "Макароны с сыром",
            emoji = "🧀",
            meal = Meal.LUNCH,
            timeMin = 20,
            kcal = 430,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Как из доставки"),
            ingredients = listOf(
                Ingredient("Макароны", "120 г", 0.31, allergens = setOf("Глютен")),
                Ingredient("Сыр", "60 г", 1.44, allergens = setOf("Молоко")),
                Ingredient("Молоко", "100 мл", 0.22, allergens = setOf("Молоко")),
                Ingredient("Масло сливочное", "20 г", 0.54, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Отварите макароны, сохраните полстакана воды от варки.",
                "В кастрюле растопите масло, влейте молоко.",
                "Добавьте тёртый сыр и размешивайте до однородного соуса.",
                "Смешайте с макаронами, при необходимости добавьте воду от варки."
            ),
            tip = "Соус загустеет за минуту — не перегревайте, иначе сыр свернётся."
        ),
        Recipe(
            id = "pelmeni_smetana",
            imageUrl = "https://www.themealdb.com/images/media/meals/jbw8m11780155348.jpg",
            title = "Пельмени со сметаной",
            emoji = "🥟",
            meal = Meal.DINNER,
            timeMin = 15,
            kcal = 480,
            appliances = setOf("Плита"),
            diets = setOf("Домашняя кухня", "Больше белка"),
            styles = setOf("Быстро", "Как из доставки"),
            ingredients = listOf(
                Ingredient("Пельмени", "300 г", 3.00, allergens = setOf("Глютен")),
                Ingredient("Сметана", "50 г", 0.65, allergens = setOf("Молоко")),
                Ingredient("Лук", "0.5 шт", 0.28)
            ),
            steps = listOf(
                "Вскипятите воду, подсолите.",
                "Опустите пельмени и варите 7 минут после всплытия.",
                "Обжарьте лук до золотистого цвета и добавьте в тарелку.",
                "Подавайте со сметаной."
            ),
            tip = "Слитая вода от пельменей — отличный бульон для супа на завтра."
        ),
        Recipe(
            id = "chicken_veggie_pan",
            imageUrl = "https://www.themealdb.com/images/media/meals/cj56fs1762340001.jpg",
            title = "Куриная грудка с капустой на сковороде",
            emoji = "🍗",
            meal = Meal.DINNER,
            timeMin = 25,
            kcal = 380,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня", "Кето"),
            styles = setOf("Быстро", "Одна сковородка"),
            ingredients = listOf(
                Ingredient("Курица", "250 г", 2.62),
                Ingredient("Капуста", "300 г", 0.48),
                Ingredient("Морковь", "1 шт", 0.60, product = "Морковь"),
                Ingredient("Масло растительное", "20 мл", 0.10)
            ),
            steps = listOf(
                "Нарежьте грудку полосками, обжарьте 5 минут на сильном огне.",
                "Добавьте нашинкованную капусту и морковь.",
                "Тушите под крышкой 10 минут, посолите.",
                "Приправьте перцем и подавайте сразу."
            ),
            tip = "Капуста даёт много сока — крышка в конце не нужна, дайте испариться."
        ),
        Recipe(
            id = "pasta_tomato_cheese",
            imageUrl = "https://www.themealdb.com/images/media/meals/sutysw1468247559.jpg",
            title = "Паста с томатным соусом и сыром",
            emoji = "🍝",
            meal = Meal.DINNER,
            timeMin = 20,
            kcal = 420,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Как из доставки"),
            excludes = setOf("Помидоры"),
            ingredients = listOf(
                Ingredient("Макароны", "120 г", 0.31, allergens = setOf("Глютен")),
                Ingredient("Томатная паста", "3 ст. л.", 0.90),
                Ingredient("Сыр", "40 г", 0.96, allergens = setOf("Молоко")),
                Ingredient("Чеснок", "1 зубчик", 0.15),
                Ingredient("Масло растительное", "15 мл", 0.10)
            ),
            steps = listOf(
                "Отварите макароны.",
                "На масле прогрейте чеснок, добавьте томатную пасту и полстакана воды.",
                "Тушите соус 5 минут.",
                "Смешайте с макаронами и посыпьте сыром."
            ),
            tip = "Щепотка сахара в соусе уберёт лишнюю кислоту томата."
        ),
        Recipe(
            id = "lazy_vareniki",
            imageUrl = "https://www.themealdb.com/images/media/meals/sfahy01763752319.jpg",
            title = "Ленивые вареники из творога",
            emoji = "🍥",
            meal = Meal.DINNER,
            timeMin = 20,
            kcal = 360,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Творог", "200 г", 1.36, allergens = setOf("Молоко")),
                Ingredient("Мука", "100 г", 0.16, allergens = setOf("Глютен")),
                Ingredient("Яйца", "1 шт", 0.45, allergens = setOf("Яйца")),
                Ingredient("Сахар", "15 г", 0.10),
                Ingredient("Сметана", "30 г", 0.39, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Разотрите творог с яйцом и сахаром.",
                "Добавьте муку, замесите мягкое тесто.",
                "Скатайте колбаску, нарежьте на кусочки.",
                "Отварите в подсоленной воде 3 минуты после всплытия, подавайте со сметаной."
            ),
            tip = "Лишние вареники можно заморозить — заготовка на неделю."
        ),
        Recipe(
            id = "okroshka",
            imageUrl = "https://www.themealdb.com/images/media/meals/93iok31766436070.jpg",
            title = "Окрошка на кефире",
            emoji = "🥣",
            meal = Meal.LUNCH,
            timeMin = 15,
            kcal = 280,
            appliances = setOf(),
            diets = setOf("Домашняя кухня"),
            styles = setOf("Быстро", "Больше клетчатки"),
            ingredients = listOf(
                Ingredient("Кефир", "400 мл", 0.96, allergens = setOf("Молоко")),
                Ingredient("Огурцы", "2 шт", 1.40),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Колбаса", "100 г", 1.80),
                Ingredient("Зелень", "0.5 пучка", 0.85)
            ),
            steps = listOf(
                "Сварите яйца вкрутую и остудите.",
                "Нарежьте огурцы, яйца, колбасу и зелень.",
                "Залейте кефиром, при необходимости разбавьте водой.",
                "Посолите и охладите 10 минут."
            ),
            tip = "Без плиты: идеальный обед в жару, когда готовить не хочется."
        ),
        Recipe(
            id = "cheese_bread",
            imageUrl = "https://www.themealdb.com/images/media/meals/oal8x31764119345.jpg",
            title = "Гренки с сыром",
            emoji = "🥪",
            meal = Meal.SNACK,
            timeMin = 8,
            kcal = 220,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "Без мяса"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен")),
                Ingredient("Сыр", "30 г", 0.72, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Подсушите хлеб в тостере или на сухой сковороде.",
                "Посыпьте тёртым сыром, дайте ему подплавиться."
            ),
            tip = "Добавьте ломтик помидора — перекус станет сочнее."
        ),
        Recipe(
            id = "honey_toast",
            imageUrl = "https://www.themealdb.com/images/media/meals/ysqupp1511640538.jpg",
            title = "Тост с мёдом и орехами",
            emoji = "🍯",
            meal = Meal.SNACK,
            timeMin = 5,
            kcal = 210,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "Без мяса"),
            styles = setOf("Быстро"),
            excludes = setOf("Мед"),
            ingredients = listOf(
                Ingredient("Хлеб", "1 ломтик", 0.17, allergens = setOf("Глютен")),
                Ingredient("Мёд", "15 г", 0.22),
                Ingredient("Орехи", "20 г", 0.44, allergens = setOf("Орехи"))
            ),
            steps = listOf(
                "Подсушите хлеб.",
                "Смажьте мёдом и посыпьте рублеными орехами."
            ),
            tip = "Быстрые углеводы перед тренировкой — то, что нужно."
        ),
        Recipe(
            id = "banana_oat_smoothie",
            imageUrl = "https://www.themealdb.com/images/media/meals/pjbaq11784731571.jpg",
            title = "Банановый смузи с овсянкой",
            emoji = "🥤",
            meal = Meal.SNACK,
            timeMin = 5,
            kcal = 240,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Банан", "1 шт", 0.72),
                Ingredient("Овсянка", "30 г", 0.10),
                Ingredient("Молоко", "200 мл", 0.44, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Овсянку залейте молоком на 5 минут.",
                "Взбейте с бананом до однородности.",
                "Перелейте в стакан и пейте сразу."
            ),
            tip = "Замороженный банан сделает смузи холодным без льда."
        ),
        Recipe(
            id = "tvorozhnaya_zapekanka",
            imageUrl = "https://www.themealdb.com/images/media/meals/vptwyt1511450962.jpg",
            title = "Творожная запеканка",
            emoji = "🍮",
            meal = Meal.BREAKFAST,
            timeMin = 45,
            kcal = 340,
            appliances = setOf("Духовка"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            ingredients = listOf(
                Ingredient("Творог", "500 г", 3.40, allergens = setOf("Молоко")),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Мука", "3 ст. л.", 0.10, allergens = setOf("Глютен")),
                Ingredient("Сахар", "3 ст. л.", 0.15),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Разотрите творог с яйцами и сахаром до однородности.",
                "Всыпьте муку и перемешайте.",
                "Выложите массу в смазанную форму, разровняйте.",
                "Запекайте 35 минут при 180°C до румяной корочки.",
                "Подавайте со сметаной, тёплой или холодной."
            ),
            tip = "Запеканка вкуснее на следующий день — удобно готовить впрок."
        ),
        Recipe(
            id = "grenki",
            imageUrl = "https://www.themealdb.com/images/media/meals/6dpa7m1763331105.jpg",
            title = "Сладкие гренки",
            emoji = "🍞",
            meal = Meal.BREAKFAST,
            timeMin = 10,
            kcal = 310,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "4 ломтика", 0.68, allergens = setOf("Глютен")),
                Ingredient("Яйцо", "1 шт", 0.45, product = "Яйца", allergens = setOf("Яйца")),
                Ingredient("Молоко", "80 мл", 0.18, allergens = setOf("Молоко")),
                Ingredient("Сахар", "1 ст. л.", 0.05),
                Ingredient("Масло сливочное", "20 г", 0.54, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Взбейте яйцо с молоком и сахаром.",
                "Обмакните ломтики хлеба в смесь с двух сторон.",
                "Обжарьте на сливочном масле по 2 минуты с каждой стороны.",
                "Подавайте горячими, можно с мёдом или вареньем."
            ),
            tip = "Чёрствый хлеб для гренок даже лучше — он впитывает меньше смеси."
        ),
        Recipe(
            id = "sup_frikadelki",
            imageUrl = "https://www.themealdb.com/images/media/meals/qwtrtp1511799242.jpg",
            title = "Суп с фрикадельками",
            emoji = "🍲",
            meal = Meal.LUNCH,
            timeMin = 35,
            kcal = 380,
            appliances = setOf("Плита"),
            diets = setOf("С рыбой", "Больше белка", "Домашняя кухня"),
            styles = setOf("Домашняя кухня", "Одна сковородка"),
            ingredients = listOf(
                Ingredient("Фарш", "300 г", 3.30),
                Ingredient("Картофель", "400 г", 0.48),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Вермишель", "80 г", 0.21, product = "Макароны", allergens = setOf("Глютен")),
                Ingredient("Масло растительное", "1 ст. л.", 0.08),
                Ingredient("Зелень", "0.5 пучка", 0.85)
            ),
            steps = listOf(
                "Слепите из фарша маленькие шарики.",
                "Вскипятите 1,5 л воды, опустите фрикадельки, снимите пену.",
                "Добавьте нарезанный картофель, варите 10 минут.",
                "Обжарьте лук с морковью и отправьте в суп вместе с вермишелью.",
                "Варите ещё 7 минут, посолите, добавьте зелень."
            ),
            tip = "Фрикадельки не развалятся, если фарш посолить и хорошо вымесить."
        ),
        Recipe(
            id = "rassolnik",
            imageUrl = "https://www.themealdb.com/images/media/meals/x2fw9e1560460636.jpg",
            title = "Рассольник с рисом",
            emoji = "🥣",
            meal = Meal.LUNCH,
            timeMin = 40,
            kcal = 320,
            appliances = setOf("Плита"),
            diets = setOf("С рыбой", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            ingredients = listOf(
                Ingredient("Картофель", "400 г", 0.48),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Огурцы солёные", "200 г", 0.90, product = "Огурцы"),
                Ingredient("Рис", "100 г", 0.36),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Вскипятите 1,5 л бульона или воды, засыпьте промытый рис.",
                "Через 5 минут добавьте нарезанный картофель.",
                "Обжарьте лук с морковью, добавьте натёртые солёные огурцы, тушите 5 минут.",
                "Отправьте зажарку в суп, варите ещё 10 минут.",
                "Дайте настояться под крышкой 10 минут."
            ),
            tip = "Если перебрали с огурцами — добавьте ложку сметаны, она смягчит кислоту."
        ),
        Recipe(
            id = "uha",
            imageUrl = "https://www.themealdb.com/images/media/meals/7n8su21699013057.jpg",
            title = "Уха домашняя",
            emoji = "🐟",
            meal = Meal.LUNCH,
            timeMin = 40,
            kcal = 280,
            appliances = setOf("Плита"),
            diets = setOf("С рыбой", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Домашняя кухня"),
            ingredients = listOf(
                Ingredient("Рыба", "500 г", 6.00, allergens = setOf("Рыба", "Морепродукты")),
                Ingredient("Картофель", "400 г", 0.48),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Зелень", "0.5 пучка", 0.85)
            ),
            steps = listOf(
                "Нарежьте рыбу крупными кусками, удалите кости.",
                "Вскипятите 1,5 л воды с луковицей, варите 10 минут.",
                "Добавьте картофель и морковь, варите 10 минут.",
                "Опустите рыбу, варите на малом огне 10 минут, снимая пену.",
                "Посолите, поперчите, добавьте зелень и дайте настояться."
            ),
            tip = "Не давайте ухе сильно кипеть — бульон останется прозрачным."
        ),
        Recipe(
            id = "grechka_kupecheskaya",
            imageUrl = "https://www.themealdb.com/images/media/meals/1ngcbf1628770793.jpg",
            title = "Гречка по-купечески с фаршем",
            emoji = "🥘",
            meal = Meal.LUNCH,
            timeMin = 30,
            kcal = 420,
            appliances = setOf("Плита"),
            diets = setOf("С рыбой", "Больше белка", "Домашняя кухня"),
            styles = setOf("Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Гречка", "300 г", 0.90, allergens = setOf("Глютен")),
                Ingredient("Фарш", "300 г", 3.30),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Томатная паста", "1 ст. л.", 0.30),
                Ingredient("Масло растительное", "1 ст. л.", 0.08)
            ),
            steps = listOf(
                "Обжарьте фарш с луком и морковью до рассыпчатости.",
                "Добавьте томатную пасту, перемешайте.",
                "Всыпьте промытую гречку, залейте 600 мл кипятка.",
                "Накройте крышкой и тушите 15 минут на малом огне.",
                "Перемешайте и дайте постоять 5 минут."
            ),
            tip = "Пропорция 1:2 — на стакан гречки два стакана воды, каша выйдет рассыпчатой."
        ),
        Recipe(
            id = "kartofelnaya_zapekanka",
            imageUrl = "https://www.themealdb.com/images/media/meals/w8umt11583268117.jpg",
            title = "Картофельная запеканка с фаршем",
            emoji = "🥔",
            meal = Meal.DINNER,
            timeMin = 60,
            kcal = 480,
            appliances = setOf("Духовка"),
            diets = setOf("С рыбой", "Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            ingredients = listOf(
                Ingredient("Картофель", "800 г", 0.96),
                Ingredient("Фарш", "400 г", 4.40),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Молоко", "100 мл", 0.22, allergens = setOf("Молоко")),
                Ingredient("Сыр", "60 г", 1.44, allergens = setOf("Молоко")),
                Ingredient("Масло сливочное", "20 г", 0.54, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Отварите картофель и разомните с молоком и маслом.",
                "Обжарьте фарш с луком до готовности, посолите.",
                "В форму выложите слой пюре, затем фарш, сверху остальное пюре.",
                "Посыпьте тёртым сыром.",
                "Запекайте 25 минут при 180°C до золотистой корочки."
            ),
            tip = "Сыр лучше добавлять за 10 минут до конца — так корочка не пересохнет."
        ),
        Recipe(
            id = "skumbriya",
            imageUrl = "https://www.themealdb.com/images/media/meals/ikizdm1763760862.jpg",
            title = "Скумбрия, запечённая с луком",
            emoji = "🐠",
            meal = Meal.DINNER,
            timeMin = 45,
            kcal = 390,
            appliances = setOf("Духовка"),
            diets = setOf("С рыбой", "Без мяса", "Больше белка", "Кето"),
            styles = setOf("Домашняя кухня"),
            ingredients = listOf(
                Ingredient("Скумбрия", "600 г", 7.20, product = "Рыба", allergens = setOf("Рыба", "Морепродукты")),
                Ingredient("Лимон", "0.5 шт", 0.45),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Масло растительное", "1 ст. л.", 0.08),
                Ingredient("Зелень", "0.5 пучка", 0.85)
            ),
            steps = listOf(
                "Выпотрошите скумбрию, промойте и обсушите.",
                "Натрите солью, перцем и сбрызните лимонным соком.",
                "Нафаршируйте кольцами лука и зеленью.",
                "Запекайте в рукаве или фольге 30 минут при 180°C.",
                "Разверните и подрумяньте ещё 7 минут."
            ),
            tip = "Рукав сохранит сочность, а лимон уберёт характерный рыбный запах."
        ),
        Recipe(
            id = "tushenaya_kapusta",
            imageUrl = "https://www.themealdb.com/images/media/meals/e2g2r21764367568.jpg",
            title = "Тушёная капуста с курицей",
            emoji = "🥬",
            meal = Meal.DINNER,
            timeMin = 40,
            kcal = 350,
            appliances = setOf("Плита"),
            diets = setOf("С рыбой", "Больше белка", "Домашняя кухня", "Кето"),
            styles = setOf("Одна сковородка", "Готовить впрок"),
            ingredients = listOf(
                Ingredient("Капуста", "600 г", 0.96),
                Ingredient("Курица", "400 г", 4.20),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Обжарьте кусочки курицы до румяности.",
                "Добавьте лук и морковь, готовьте 5 минут.",
                "Всыпьте нашинкованную капусту, влейте полстакана воды.",
                "Добавьте томатную пасту, тушите под крышкой 25 минут.",
                "Посолите, поперчите, перемешайте."
            ),
            tip = "Молодая капуста тушится 15 минут, зимняя — до 30, подливайте воду понемногу."
        ),
        Recipe(
            id = "perec_farshirovanny",
            imageUrl = "https://www.themealdb.com/images/media/meals/oga0ax1780089591.jpg",
            title = "Перец, фаршированный мясом и рисом",
            emoji = "🫑",
            meal = Meal.DINNER,
            timeMin = 60,
            kcal = 410,
            appliances = setOf("Духовка", "Плита"),
            diets = setOf("С рыбой", "Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Болгарский перец"),
            ingredients = listOf(
                Ingredient("Болгарский перец", "4 шт", 6.00),
                Ingredient("Фарш", "300 г", 3.30),
                Ingredient("Рис", "150 г", 0.54),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Отварите рис до полуготовности, смешайте с фаршем и половиной лука.",
                "Очистите перцы от семян, наполните начинкой.",
                "Поставьте перцы вертикально в глубокую форму.",
                "Смешайте томатную пасту со сметаной и водой, залейте перцы.",
                "Тушите под крышкой 40 минут при 180°C."
            ),
            tip = "Часть перцев можно заморозить с начинкой — заготовка на будущую неделю."
        ),
        Recipe(
            id = "ovoshi_duhovka",
            imageUrl = "https://www.themealdb.com/images/media/meals/wrpwuu1511786491.jpg",
            title = "Овощи в духовке с творожным соусом",
            emoji = "🥗",
            meal = Meal.DINNER,
            timeMin = 50,
            kcal = 290,
            appliances = setOf("Духовка"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня", "Больше клетчатки", "Кето"),
            styles = setOf("Домашняя кухня"),
            excludes = setOf("Болгарский перец"),
            ingredients = listOf(
                Ingredient("Кабачок", "400 г", 1.40),
                Ingredient("Баклажаны", "300 г", 1.95),
                Ingredient("Помидоры", "2 шт", 2.00),
                Ingredient("Болгарский перец", "2 шт", 3.00),
                Ingredient("Масло растительное", "2 ст. л.", 0.15),
                Ingredient("Творог", "200 г", 1.36, allergens = setOf("Молоко")),
                Ingredient("Чеснок", "2 зубчика", 0.30),
                Ingredient("Зелень", "0.5 пучка", 0.85)
            ),
            steps = listOf(
                "Нарежьте овощи крупными кусками, смешайте с маслом и солью.",
                "Запекайте на противне 30 минут при 200°C, один раз перемешав.",
                "Разотрите творог с чесноком, зеленью и щепоткой соли.",
                "Разведите соус парой ложек воды до консистенции сметаны.",
                "Подавайте овощи тёплыми с соусом."
            ),
            tip = "Баклажаны посолите заранее и оставьте на 10 минут — уйдёт горечь."
        ),
        Recipe(
            id = "ovsyanoe_pechene",
            imageUrl = "https://www.themealdb.com/images/media/meals/yleo1y1784839077.jpg",
            title = "Овсяное печенье из 3 ингредиентов",
            emoji = "🍪",
            meal = Meal.SNACK,
            timeMin = 25,
            kcal = 210,
            appliances = setOf("Духовка"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня", "Больше клетчатки"),
            styles = setOf("Быстро"),
            excludes = setOf("Мёд", "Орехи"),
            ingredients = listOf(
                Ingredient("Овсяные хлопья", "150 г", 0.33, product = "Овсянка", allergens = setOf("Глютен")),
                Ingredient("Бананы", "2 шт", 1.44),
                Ingredient("Мёд", "2 ст. л.", 0.75),
                Ingredient("Орехи", "30 г", 0.66, allergens = setOf("Орехи"))
            ),
            steps = listOf(
                "Разомните бананы вилкой в пюре.",
                "Смешайте с овсяными хлопьями и мёдом, дайте постоять 10 минут.",
                "Сформируйте печенье и выложите на пергамент.",
                "Посыпьте рублеными орехами.",
                "Выпекайте 15 минут при 180°C."
            ),
            tip = "Добавьте изюм или тёмный шоколад — печенье станет праздничным."
        ),
        Recipe(
            id = "sendvich_yaico",
            imageUrl = "https://www.themealdb.com/images/media/meals/j80gmw1764372176.jpg",
            title = "Сэндвич с яйцом и огурцом",
            emoji = "🥪",
            meal = Meal.SNACK,
            timeMin = 10,
            kcal = 260,
            appliances = setOf(),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Больше белка", "Домашняя кухня"),
            styles = setOf("Быстро"),
            ingredients = listOf(
                Ingredient("Хлеб", "2 ломтика", 0.34, allergens = setOf("Глютен")),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Огурец", "1 шт", 0.70, product = "Огурцы"),
                Ingredient("Творожный сыр", "30 г", 0.84, product = "Сыр", allergens = setOf("Молоко")),
                Ingredient("Зелень", "0.25 пучка", 0.42)
            ),
            steps = listOf(
                "Отварите яйца вкрутую и нарежьте кружочками.",
                "Намажьте хлеб творожным сыром.",
                "Выложите огурец тонкими слайсами и яйца.",
                "Посыпьте зеленью, соберите сэндвич."
            ),
            tip = "Сыр можно заменить смесью творога с солью — дешевле и полезнее."
        ),
        Recipe(
            id = "kabachkovye_oladi",
            imageUrl = "https://www.themealdb.com/images/media/meals/nmtq3n1782772031.jpg",
            title = "Кабачковые оладьи со сметаной",
            emoji = "🥒",
            meal = Meal.LUNCH,
            timeMin = 25,
            kcal = 300,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня", "Больше клетчатки"),
            styles = setOf("Быстро", "Одна сковородка"),
            ingredients = listOf(
                Ingredient("Кабачок", "500 г", 1.75),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Мука", "4 ст. л.", 0.13, allergens = setOf("Глютен")),
                Ingredient("Чеснок", "1 зубчик", 0.15),
                Ingredient("Масло растительное", "2 ст. л.", 0.15),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Натрите кабачок на крупной тёрке, отожмите сок.",
                "Смешайте с яйцами, мукой, чесноком и солью.",
                "Выкладывайте ложкой на разогретую сковороду.",
                "Обжарьте по 2–3 минуты с каждой стороны.",
                "Подавайте со сметаной."
            ),
            tip = "Хорошо отжатый кабачок — главный секрет плотных оладий."
        ),
        Recipe(
            id = "pshennaya_kasha",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/4/44/%D0%93%D0%B0%D1%80%D0%B1%D1%83%D0%B7%D0%BE%D0%B2%D0%BE-%D0%BF%D1%88%D0%BE%D0%BD%D1%8F%D0%BD%D0%B0_%D0%BA%D0%B0%D1%88%D0%B0.jpg/960px-%D0%93%D0%B0%D1%80%D0%B1%D1%83%D0%B7%D0%BE%D0%B2%D0%BE-%D0%BF%D1%88%D0%BE%D0%BD%D1%8F%D0%BD%D0%B0_%D0%BA%D0%B0%D1%88%D0%B0.jpg",
            title = "Пшённая каша с тыквой",
            emoji = "🎃",
            meal = Meal.BREAKFAST,
            timeMin = 30,
            kcal = 310,
            appliances = setOf("Плита"),
            diets = setOf("Вегетарианское", "С рыбой", "Без мяса", "Домашняя кухня", "Больше клетчатки"),
            styles = setOf("Домашняя кухня"),
            ingredients = listOf(
                Ingredient("Тыква", "300 г", 0.90),
                Ingredient("Пшено", "150 г", 0.45, allergens = setOf("Глютен")),
                Ingredient("Молоко", "300 мл", 0.66, allergens = setOf("Молоко")),
                Ingredient("Сахар", "2 ст. л.", 0.10),
                Ingredient("Масло сливочное", "20 г", 0.54, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Промойте пшено в горячей воде до прозрачности.",
                "Нарежьте тыкву мелкими кубиками.",
                "Залейте пшено 300 мл воды, варите 10 минут.",
                "Добавьте тыкву, молоко и сахар, варите ещё 10 минут под крышкой.",
                "Добавьте масло и дайте настояться 5 минут."
            ),
            tip = "Ошпаренное кипятком пшено не горчит."
        ),

        Recipe(
            id = "draniki",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2b/Potato_pancakes.jpg/960px-Potato_pancakes.jpg",
            title = "Драники со сметаной",
            emoji = "🥔",
            meal = Meal.DINNER,
            timeMin = 35,
            kcal = 480,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Одна сковородка"),
            excludes = setOf("Картофель"),
            ingredients = listOf(
                Ingredient("Картофель", "800 г", 0.96),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Яйца", "1 шт", 0.45, allergens = setOf("Яйца")),
                Ingredient("Мука", "2 ст. л.", 0.06, allergens = setOf("Глютен")),
                Ingredient("Масло растительное", "3 ст. л.", 0.23),
                Ingredient("Сметана", "150 г", 1.95, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Картофель и лук натрите на мелкой тёрке, отожмите лишний сок.",
                "Вмешайте яйцо, муку и соль — тесто должно быть густым.",
                "Жарьте драники на раскалённой сковороде с маслом по 3–4 минуты с каждой стороны.",
                "Подавайте горячими со сметаной."
            ),
            tip = "Чем сильнее отжать картофель, тем более хрустящими получатся драники."
        ),
        Recipe(
            id = "khaladnik",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/d/df/Chlodnik_%28Cold_Borscht%29.jpg/960px-Chlodnik_%28Cold_Borscht%29.jpg",
            title = "Холодник на кефире",
            emoji = "🌸",
            meal = Meal.LUNCH,
            timeMin = 30,
            kcal = 210,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Свёкла"),
            ingredients = listOf(
                Ingredient("Свёкла", "300 г", 0.45),
                Ingredient("Кефир", "500 мл", 1.20, allergens = setOf("Молоко")),
                Ingredient("Огурцы", "2 шт", 1.40),
                Ingredient("Яйца", "2 шт", 0.90, allergens = setOf("Яйца")),
                Ingredient("Зелень", "1 пучок", 1.70),
                Ingredient("Сметана", "50 г", 0.65, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Свёклу отварите до готовности и остудите, натрите на крупной тёрке.",
                "Огурцы нарежьте соломкой, зелень измельчите, яйца порубите.",
                "Соедините всё в кастрюле, залейте кефиром, посолите.",
                "Дайте холоднику настояться в холодильнике хотя бы 30 минут.",
                "Подавайте со сметаной."
            ),
            tip = "Холодник вкуснее всего на второй день — свёкла успевает отдать цвет."
        ),
        Recipe(
            id = "zrazy_kartofelnye",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/f/f2/Zrazy1.jpg/960px-Zrazy1.jpg",
            title = "Картофельные зразы с грибами",
            emoji = "🥟",
            meal = Meal.DINNER,
            timeMin = 55,
            kcal = 520,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Картофель"),
            ingredients = listOf(
                Ingredient("Картофель", "900 г", 1.08),
                Ingredient("Грибы", "300 г", 3.30),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Яйца", "1 шт", 0.45, allergens = setOf("Яйца")),
                Ingredient("Мука", "2 ст. л.", 0.06, allergens = setOf("Глютен")),
                Ingredient("Масло растительное", "3 ст. л.", 0.23),
                Ingredient("Сметана", "100 г", 1.30, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Картофель отварите и разомните в пюре, остудите.",
                "Грибы с луком обжарьте до готовности, посолите.",
                "Из пюре сформируйте лепёшки, внутрь положите грибы и защипните зразу.",
                "Обваляйте в муке и обжарьте с двух сторон до румяной корочки.",
                "Подавайте со сметаной."
            ),
            tip = "Если пюре жидковато — добавьте пару ложек муки, зразы будут держать форму."
        ),
        Recipe(
            id = "vareniki_kartoshka",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/98/Pierogi%2C_Gniezno%2C_Polonia3.jpg/960px-Pierogi%2C_Gniezno%2C_Polonia3.jpg",
            title = "Вареники с картошкой и луком",
            emoji = "🍲",
            meal = Meal.DINNER,
            timeMin = 60,
            kcal = 430,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Картофель"),
            ingredients = listOf(
                Ingredient("Мука", "400 г", 0.64, allergens = setOf("Глютен")),
                Ingredient("Вода", "150 мл", 0.00),
                Ingredient("Картофель", "600 г", 0.72),
                Ingredient("Лук", "2 шт", 1.10),
                Ingredient("Масло сливочное", "30 г", 0.81, allergens = setOf("Молоко")),
                Ingredient("Сметана", "150 г", 1.95, allergens = setOf("Молоко"))
            ),
            steps = listOf(
                "Замесите тесто из муки, воды и соли, дайте отдохнуть 20 минут под плёнкой.",
                "Картофель отварите и разомните с обжаренным луком.",
                "Раскатайте тесто, вырежьте кружки, выложите начинку и защипните края.",
                "Варите в подсоленной воде 3–4 минуты после всплытия.",
                "Подавайте с растопленным маслом и сметаной."
            ),
            tip = "Часть вареников можно заморозить — отличная заготовка на неделю."
        ),
        Recipe(
            id = "machanka",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/80/Machanka.jpg/960px-Machanka.jpg",
            title = "Мачанка домашняя",
            emoji = "🥘",
            meal = Meal.DINNER,
            timeMin = 50,
            kcal = 640,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Колбаса"),
            ingredients = listOf(
                Ingredient("Колбаса", "300 г", 5.40),
                Ingredient("Сметана", "200 г", 2.60, allergens = setOf("Молоко")),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Мука", "1 ст. л.", 0.03, allergens = setOf("Глютен")),
                Ingredient("Хлеб", "4 ломтика", 0.68, allergens = setOf("Глютен"))
            ),
            steps = listOf(
                "Колбасу нарежьте кубиками и обжарьте до румяности.",
                "Добавьте лук, готовьте до мягкости.",
                "Вмешайте муку, затем сметану и полстакана воды — тушите 10 минут до густоты.",
                "Хлеб подсушите в тостере или на сковороде.",
                "Подавайте мачанку горячей с хлебом, макая его в подливу."
            ),
            tip = "Классика — подавать мачанку в глиняном горшочке прямо из печи."
        ),
        Recipe(
            id = "bigos",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/5/56/Bigos%2C_March_2023.jpg/960px-Bigos%2C_March_2023.jpg",
            title = "Бигос с курицей",
            emoji = "🍲",
            meal = Meal.DINNER,
            timeMin = 70,
            kcal = 390,
            appliances = setOf("Плита"),
            diets = setOf("Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Капуста"),
            ingredients = listOf(
                Ingredient("Капуста", "600 г", 0.96),
                Ingredient("Курица", "400 г", 4.20),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Морковь", "1 шт", 0.15),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Курицу нарежьте кусочками и обжарьте до румяности.",
                "Добавьте лук и морковь, готовьте 5 минут.",
                "Нашинкуйте капусту, добавьте в казан вместе с томатной пастой.",
                "Тушите под крышкой на медленном огне 40–50 минут, помешивая.",
                "В конце посолите, поперчите по вкусу."
            ),
            tip = "На следующий день бигос ещё вкуснее — тушёная капуста настаивается."
        ),
        Recipe(
            id = "kisel",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5c/Kisiel.jpg/960px-Kisiel.jpg",
            title = "Кисель ягодный",
            emoji = "🍷",
            meal = Meal.SNACK,
            timeMin = 20,
            kcal = 120,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Быстро"),
            excludes = setOf(),
            ingredients = listOf(
                Ingredient("Ягоды замороженные", "300 г", 6.00),
                Ingredient("Сахар", "3 ст. л.", 0.15),
                Ingredient("Крахмал", "2 ст. л.", 0.12),
                Ingredient("Вода", "1 л", 0.00)
            ),
            steps = listOf(
                "Ягоды залейте водой, доведите до кипения и варите 10 минут.",
                "Процедите отвар, добавьте сахар.",
                "Крахмал разведите в половине стакана холодной воды.",
                "Влейте крахмал в кипящий отвар тонкой струйкой, помешивая.",
                "Проварите 1–2 минуты и остудите — кисель загустеет."
            ),
            tip = "Любите пожиже — добавьте ещё ложку крахмала, погуще — меньше."
        ),
        Recipe(
            id = "vinegret",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/c/cb/Vinaigrette_salad.jpg/960px-Vinaigrette_salad.jpg",
            title = "Винегрет",
            emoji = "🥗",
            meal = Meal.SNACK,
            timeMin = 45,
            kcal = 180,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Свёкла"),
            ingredients = listOf(
                Ingredient("Свёкла", "300 г", 0.45),
                Ingredient("Картофель", "300 г", 0.36),
                Ingredient("Морковь", "150 г", 0.23),
                Ingredient("Огурцы", "2 шт", 1.40),
                Ingredient("Фасоль", "200 г", 0.84),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Свёклу, картофель и морковь отварите отдельно до готовности и остудите.",
                "Овощи нарежьте мелкими кубиками, огурцы — тоже.",
                "Добавьте фасоль, заправьте маслом, посолите и аккуратно перемешайте.",
                "Дайте винегрету постоять 15 минут в холодильнике."
            ),
            tip = "Свёклу перед нарезкой сбрызните маслом — она не окрасит остальные овощи."
        ),
        Recipe(
            id = "seld_pod_shuboy",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2e/Herring_under_a_fur_coat_%28salad%29%2C_haute_cuisine_style.jpg/960px-Herring_under_a_fur_coat_%28salad%29%2C_haute_cuisine_style.jpg",
            title = "Селёдка под шубой",
            emoji = "🐟",
            meal = Meal.DINNER,
            timeMin = 40,
            kcal = 320,
            appliances = setOf("Плита"),
            diets = setOf("Домашняя кухня", "С рыбой"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Рыба"),
            ingredients = listOf(
                Ingredient("Рыба", "200 г", 2.40),
                Ingredient("Картофель", "300 г", 0.36),
                Ingredient("Морковь", "150 г", 0.23),
                Ingredient("Свёкла", "300 г", 0.45),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Майонез", "200 г", 1.60)
            ),
            steps = listOf(
                "Картофель, морковь и свёклу отварите отдельно и остудите.",
                "Филе рыбы нарежьте мелкими кубиками и выложите первым слоем.",
                "Выкладывайте слоями: картофель, морковь, лук, свёкла — каждый слой промазывайте майонезом.",
                "Дайте салату пропитаться в холодильнике 2–3 часа."
            ),
            tip = "Натирайте овощи прямо на предыдущий слой — салат получится нежнее."
        ),
        Recipe(
            id = "grechka_moloko",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/96/%D0%93%D1%80%D0%B5%D1%87%D0%BD%D0%B5%D0%B2%D0%B0%D1%8F_%D0%BA%D0%B0%D1%88%D0%B0.jpg/960px-%D0%93%D1%80%D0%B5%D1%87%D0%BD%D0%B5%D0%B2%D0%B0%D1%8F_%D0%BA%D0%B0%D1%88%D0%B0.jpg",
            title = "Гречка с молоком",
            emoji = "🥣",
            meal = Meal.BREAKFAST,
            timeMin = 20,
            kcal = 310,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Быстро"),
            excludes = setOf("Гречка"),
            ingredients = listOf(
                Ingredient("Гречка", "200 г", 0.60),
                Ingredient("Молоко", "400 мл", 0.88, allergens = setOf("Молоко")),
                Ingredient("Масло сливочное", "15 г", 0.41, allergens = setOf("Молоко")),
                Ingredient("Сахар", "1 ст. л.", 0.05)
            ),
            steps = listOf(
                "Промойте гречку и залейте водой 1:2, посолите.",
                "Варите под крышкой 15 минут до впитывания воды.",
                "Добавьте масло и размешайте.",
                "Разложите по тарелкам и залейте горячим или холодным молоком.",
                "Сладкоежки — добавьте ложку сахара или мёда."
            ),
            tip = "Гречка получится рассыпчатой, если её не мешать во время варки."
        ),
        Recipe(
            id = "gribnoy_sup",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/9/95/Bowl_of_Cream_of_Mushroom_Soup.JPG/960px-Bowl_of_Cream_of_Mushroom_Soup.JPG",
            title = "Грибной суп со сливками",
            emoji = "🍄",
            meal = Meal.LUNCH,
            timeMin = 40,
            kcal = 260,
            appliances = setOf("Плита"),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Грибы"),
            ingredients = listOf(
                Ingredient("Грибы", "400 г", 4.40),
                Ingredient("Картофель", "300 г", 0.36),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Морковь", "1 шт", 0.15),
                Ingredient("Сливки", "200 мл", 1.40, allergens = setOf("Молоко")),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Грибы нарежьте и обжарьте с луком до золотистости.",
                "Картофель кубиками залейте 1 л воды, варите 10 минут.",
                "Добавьте грибы с луком и морковь, варите ещё 15 минут.",
                "Влейте сливки, посолите, прогрейте 3 минуты, не доводя до кипения."
            ),
            tip = "Щепотка тимьяна делает грибной суп по-настоящему лесным."
        ),
        Recipe(
            id = "kartoshka_tushenaya",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/a/ac/Braised_pork_and_potatoes_%283089327692%29.jpg/960px-Braised_pork_and_potatoes_%283089327692%29.jpg",
            title = "Картошка, тушённая с мясом",
            emoji = "🍖",
            meal = Meal.DINNER,
            timeMin = 60,
            kcal = 520,
            appliances = setOf("Плита"),
            diets = setOf("Больше белка", "Домашняя кухня"),
            styles = setOf("Готовить впрок"),
            excludes = setOf("Картофель"),
            ingredients = listOf(
                Ingredient("Картофель", "800 г", 0.96),
                Ingredient("Говядина", "400 г", 6.40),
                Ingredient("Морковь", "1 шт", 0.15),
                Ingredient("Лук", "1 шт", 0.55),
                Ingredient("Томатная паста", "2 ст. л.", 0.60),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Мясо нарежьте кубиками и обжарьте до румяной корочки.",
                "Добавьте лук и морковь, готовьте 5 минут.",
                "Положите томатную пасту, залейте водой, тушите 30 минут.",
                "Добавьте картофель крупными кубиками и тушите ещё 20 минут до мягкости.",
                "Посолите, поперчите, дайте настояться 10 минут."
            ),
            tip = "Не солите картофель сразу — он станет жёстче, солите в конце."
        ),
        Recipe(
            id = "kapusta_salat",
            imageUrl = "https://thumb.wikimedia.org/wikipedia/commons/thumb/8/8d/Fresh_cabbage_1.jpg/960px-Fresh_cabbage_1.jpg",
            title = "Салат из свежей капусты",
            emoji = "🥬",
            meal = Meal.SNACK,
            timeMin = 10,
            kcal = 90,
            appliances = setOf(),
            diets = setOf("Без мяса", "Вегетарианское", "Домашняя кухня"),
            styles = setOf("Быстро"),
            excludes = setOf("Капуста"),
            ingredients = listOf(
                Ingredient("Капуста", "400 г", 0.64),
                Ingredient("Морковь", "100 г", 0.15),
                Ingredient("Огурцы", "1 шт", 0.70),
                Ingredient("Масло растительное", "2 ст. л.", 0.15)
            ),
            steps = listOf(
                "Капусту тонко нашинкуйте, посолите и помните руками, чтобы дала сок.",
                "Морковь натрите на крупной тёрке, огурец нарежьте соломкой.",
                "Смешайте всё, заправьте маслом.",
                "Дайте салату постоять 10 минут перед подачей."
            ),
            tip = "Капуста станет мягче и сочнее, если помять её с щепоткой соли."
        ),
    )
}
