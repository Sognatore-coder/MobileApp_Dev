package com.example.cityguide.data

import com.example.cityguide.R
import com.example.cityguide.model.Category
import com.example.cityguide.model.Place

object CityGuideDataSource {
    val categories = listOf(
        Category("restaurants", "Рестораны", R.drawable.ic_restaurant),
        Category("coffee", "Кофейни", R.drawable.ic_coffee),
        Category("parks", "Парки", R.drawable.ic_park),
        Category("cinemas", "Кинотеатры", R.drawable.ic_cinema),
        Category("malls", "Торговые центры", R.drawable.ic_mall)
    )

    val places = listOf(
        // Рестораны
        Place(
            "r1", "restaurants", "Mama Roma",
            "Уютный итальянский ресторан в центре города.",
            listOf("Адрес" to "пр. Советский, 48", "Кухня" to "Итальянская", "График" to "12:00 - 23:00"),
            imageResId = R.drawable.img_mama_roma
        ),
        Place(
            "r2", "restaurants", "Горячий цех",
            "Ресторан с авторской кухней и большими порциями.",
            listOf("Адрес" to "ул. Кирова, 11", "Кухня" to "Европейская, Русская", "График" to "11:00 - 00:00"),
            imageResId = R.drawable.img_hot_shop
        ),
        Place(
            "r3", "restaurants", "Гриль-бар 42",
            "Мясные блюда на гриле и крафтовое пиво.",
            listOf("Адрес" to "Октябрьский пр., 34", "Кухня" to "Гриль, Стейки", "График" to "12:00 - 02:00"),
            imageResId = R.drawable.img_gril_bar42
        ),

        // Кофейни
        Place(
            "c1", "coffee", "Булочная-кондитерская № 1",
            "Свежая выпечка и ароматный кофе по утрам.",
            listOf("Адрес" to "ул. Весенняя, 7", "График" to "08:00 - 21:00", "Особенность" to "Собственная пекарня"),
            imageResId = R.drawable.img_bakery
        ),
        Place(
            "c2", "coffee", "Black Pearl",
            "Стильная кофейня с профессиональными бариста.",
            listOf("Адрес" to "пр. Октябрьский, 56", "График" to "08:00 - 22:00", "Особенность" to "Альтернативные методы заваривания"),
            imageResId = R.drawable.img_black_pearl
        ),
        Place(
            "c3", "coffee", "Малевич",
            "Арт-пространство с кофе и десертами.",
            listOf("Адрес" to "ул. 50 лет Октября, 4", "График" to "10:00 - 23:00", "Особенность" to "Творческая атмосфера, арт-вечеринки"),
            imageResId = R.drawable.img_malevich
        ),

        // Парки
        Place(
            "p1", "parks", "Парк Ангелов",
            "Живописный парк с множеством скульптур и фонтаном.",
            listOf("Площадь" to "Более 10 га", "Адрес" to "Притомская набережная"),
            imageResId = R.drawable.img_angel_park
        ),
        Place(
            "p2", "parks", "Парк Чудес",
            "Семейный парк с аттракционами и колесом обозрения.",
            listOf("Площадь" to "8 га", "Адрес" to "пр. Октябрьский, 34"),
            imageResId = R.drawable.img_park_of_wonders
        ),
        Place(
            "p3", "parks", "Парк им. Веры Волошиной",
            "Тихий лесопарк с соснами и прогулочными тропинками.",
            listOf("Площадь" to "50 га", "Адрес" to "ул. Волошиной"),
            imageResId = R.drawable.img_vera_voloshina_park
        ),

        // Кинотеатры
        Place(
            "k1", "cinemas", "Юбилейный",
            "Один из старейших кинотеатров города.",
            listOf("Адрес" to "пр. Советский, 41", "Цена билета" to "от 250 руб."),
            imageResId = R.drawable.img_anniversary
        ),
        Place(
            "k2", "cinemas", "Киноцентр «Космос»",
            "Современный кинотеатр с большими залами и IMAX.",
            listOf("Адрес" to "ТРЦ «Лапландия», Октябрьский пр., 34", "Цена билета" to "от 350 руб."),
            imageResId = R.drawable.img_space
        ),
        Place(
            "k3", "cinemas", "Рио Синема",
            "Комфортный кинотеатр с удобными креслами.",
            listOf("Адрес" to "ТРЦ «Летосити», пр. Ленина, 59А", "Цена билета" to "от 300 руб."),
            imageResId = R.drawable.img_rio_cinema
        ),

        // ТЦ (картинок на скрине нет, используем ic_city как заглушку)
        Place(
            "m1", "malls", "ТРЦ «Лапландия»",
            "Самый большой торгово-развлекательный центр Кемерово.",
            listOf("Адрес" to "Октябрьский пр., 34", "График" to "10:00 - 22:00"),
            imageResId = R.drawable.img_lapland
        ),
        Place(
            "m2", "malls", "«Летосити»",
            "Торговый центр с большим выбором бутиков.",
            listOf("Адрес" to "пр. Ленина, 59А", "График" to "10:00 - 22:00"),
            imageResId = R.drawable.img_summer_city
        ),
        Place(
            "m3", "malls", "«Облака»",
            "ТЦ с кинотеатром, фудкортом и детской зоной.",
            listOf("Адрес" to "ул. Тухачевского, 40А", "График" to "10:00 - 21:00"),
            imageResId = R.drawable.img_clouds
        )
    )
}