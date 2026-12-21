
//// Абстрактный класс — это «шаблон» сотрудника. Нельзя создать объект Employee напрямую,
//// можно только наследовать от него конкретных сотрудников.
//abstract class Employee(val name: String, initialRate: Double) {
//
//    // Свойство со своим сеттером (set).
//    // Сначала задаём 0.0, а реальное значение присвоим в init ниже,
//    // чтобы даже первоначальная ставка прошла проверку.
//    var baseRate: Double = 0.0
//        set(value) {
//            // Проверка: ставка должна быть строго больше нуля
//            require(value > 0) { "Ставка должна быть больше нуля!" }
//            field = value // field — специальное слово для обращения к самой переменной внутри сеттера
//        }
//
//    // Блок инициализации: выполняется при создании объекта
//    init {
//        baseRate = initialRate
//    }
//
//    // Абстрактный метод: у каждого наследника своя формула расчёта зарплаты
//    abstract fun salary(): Double
//
//    // Переопределяем стандартный toString(), чтобы красиво выводить объект
//    override fun toString(): String {
//        return "$name | Ставка: ${"%.2f".format(baseRate)} | Зарплата: ${"%.2f".format(salary())} руб."
//    }
//}
//
//// Менеджер: ставка + бонус
//class Manager(name: String, rate: Double, val bonus: Double) : Employee(name, rate) {
//    override fun salary(): Double {
//        return baseRate + bonus
//    }
//
//    override fun toString(): String {
//        return "Менеджер $name | Ставка: ${"%.2f".format(baseRate)} + Бонус: ${"%.2f".format(bonus)} | Итого: ${"%.2f".format(salary())} руб."
//    }
//}
//
//// Разработчик: ставка + переработка (часы × оплата за час)
//class Developer(
//    name: String,
//    rate: Double,
//    val overtimeHours: Double,
//    val hourlyRate: Double
//) : Employee(name, rate) {
//    override fun salary(): Double {
//        return baseRate + (overtimeHours * hourlyRate)
//    }
//
//    override fun toString(): String {
//        return "Разработчик $name | Ставка: ${"%.2f".format(baseRate)} + Переработка: $overtimeHours ч × ${"%.2f".format(hourlyRate)} | Итого: ${"%.2f".format(salary())} руб."
//    }
//}
//
//// Стажёр: только ставка
//class Intern(name: String, rate: Double) : Employee(name, rate) {
//    override fun salary(): Double {
//        return baseRate
//    }
//
//    override fun toString(): String {
//        return "Стажёр $name | Ставка: ${"%.2f".format(baseRate)} | Итого: ${"%.2f".format(salary())} руб."
//    }
//}
//
//fun main() {
//    // Массив сотрудников (общий тип — абстрактный класс Employee)
//    val employees: Array<Employee> = arrayOf(
//        Manager("Анна", 60000.0, 15000.0),
//        Developer("Иван", 80000.0, 12.0, 1500.0),
//        Intern("Олег", 30000.0),
//        Manager("Мария", 55000.0, 10000.0),
//        Developer("Пётр", 90000.0, 5.0, 2000.0)
//    )
//
//    var totalFund = 0.0 // Общий фонд зарплат
//
//    println("=== Сотрудники и их зарплаты ===")
//    for (employee in employees) {
//        println(employee)                   // Неявно вызывается toString()
//        totalFund += employee.salary()      // Полиморфизм: у каждого своя формула salary()
//    }
//
//    println("---------------------------------------")
//    println("Общий фонд зарплат: ${"%.2f".format(totalFund)} руб.")
//
//    // Демонстрация работы сеттера с проверкой
//    println("\n--- Проверка сеттера ---")
//    val intern = employees[2]
//    println("Пытаемся поставить стажёру ставку -100...")
//    try {
//        intern.baseRate = -100.0
//    } catch (e: IllegalArgumentException) {
//        println("Ошибка: ${e.message}")
//    }
//
//    println("Пытаемся поставить стажёру ставку 35000...")
//    intern.baseRate = 35000.0
//    println("Новая ставка Олега: ${intern.baseRate} руб.")
//}



//// Интерфейс способа доставки — задаёт контракт: любой способ должен уметь считать цену по весу
//interface DeliveryMethod {
//    fun cost(weightKg: Double): Double
//}
//
//// 1. Курьер: базовая подача 200 руб. + 50 руб. за каждый кг
//class Courier : DeliveryMethod {
//    override fun cost(weightKg: Double): Double {
//        return 200.0 + weightKg * 50.0
//    }
//}
//
//// 2. Самовывоз: всегда бесплатно
//class Pickup : DeliveryMethod {
//    override fun cost(weightKg: Double): Double {
//        return 0.0
//    }
//}
//
//// 3. Почта: базовая отправка 150 руб. + 30 руб. за каждый кг
//class PostOffice : DeliveryMethod {
//    override fun cost(weightKg: Double): Double {
//        return 150.0 + weightKg * 30.0
//    }
//}
//
//// 4. НОВЫЙ способ — Постамат (ParcelLocker): 80 руб. база + 15 руб. за кг
//class ParcelLocker : DeliveryMethod {
//    override fun cost(weightKg: Double): Double {
//        return 80.0 + weightKg * 15.0
//    }
//}
//
//// Класс заказа. Принимает способ доставки через конструктор (внедрение зависимости)
//class Order(
//    private val itemsCost: Double,          // стоимость товаров
//    private val weightKg: Double,           // общий вес заказа
//    private val deliveryMethod: DeliveryMethod // выбранный способ доставки
//) {
//    // Считает итоговую сумму: товары + доставка
//    fun total(): Double {
//        val deliveryCost = deliveryMethod.cost(weightKg)
//        return itemsCost + deliveryCost
//    }
//
//    // Красивый вывод деталей заказа
//    override fun toString(): String {
//        return "Товары: ${"%.2f".format(itemsCost)} руб. | " +
//                "Доставка (${deliveryMethod::class.simpleName}): ${"%.2f".format(deliveryMethod.cost(weightKg))} руб. | " +
//                "Итого: ${"%.2f".format(total())} руб."
//    }
//}
//
//fun main() {
//    val orders: List<Order> = listOf(
//        Order(itemsCost = 5000.0, weightKg = 2.0, deliveryMethod = Courier()),
//        Order(itemsCost = 1200.0, weightKg = 1.5, deliveryMethod = Pickup()),
//        Order(itemsCost = 3000.0, weightKg = 3.0, deliveryMethod = PostOffice()),
//        Order(itemsCost = 4500.0, weightKg = 4.0, deliveryMethod = ParcelLocker()) // 4-й способ
//    )
//
//    println("=== Заказы ===")
//    orders.forEach { println(it) }
//}









