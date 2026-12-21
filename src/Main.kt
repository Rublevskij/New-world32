//fun main() {
//println("Enter length ")
// val length = readln().toIntOrNull() ?: 0

// println("Enter width ")
//val width = readln().toIntOrNull() ?: 0
// if (length < 0 || width < 0) {
// println("Ошибка: длина и ширина не могут быть отрицательными")
// return
// println("p = ${(length + width) * 2}")
//println("s = ${length * width}")

//}
//}



//fun main() {
//print("Введите баллы (0–100): ")
// val points = readlnOrNull()?.toIntOrNull()

//if (points == null) {
// println("Ошибка: введите целое число")
//return
// }

//if (points < 0 || points > 100) {
// println("Ошибка: баллы должны быть от 0 до 100")
// return
// }

//val grade = when {
//  points >= 90 -> "A"
// points >= 75 -> "B"
//points >= 50 -> "C"
//points >= 30 -> "D"
// else         -> "F"
// }

// println("Оценка: $grade")
//}


//fun main() {
//    print("Введите N: ")
//    val n = readlnOrNull()?.toIntOrNull() // Читаем ввод и пытаемся превратить в число
//
//    // Проверка на корректность ввода (число не должно быть отрицательным или буквой)
//    if (n == null || n < 0) {
//        println("Ошибка: введите целое неотрицательное число")
//        return
//    }
//
//    // Обрабатываем первые два числа отдельно, чтобы не усложнять цикл
//    if (n == 0) {
//        println("F(0) = 0")
//        return
//    }
//    if (n == 1) {
//        println("F(1) = 1")
//        return
//    }
//
//    // Переменные a и b хранят два предыдущих числа Фибоначчи.
//    // Начинаем с F(0) = 0 и F(1) = 1
//    var a = 0L
//    var b = 1L
//
//    // Запускаем цикл начиная с 2-го индекса до N включительно
//    for (i in 2..n) {
//        val next = a + b // Следующее число = сумма двух предыдущих
//        a = b            // Сдвигаем "a" на место "b"
//        b = next         // Сдвигаем "b" на место нового числа
//    }
//
//    // После завершения цикла, в переменной "b" будет лежать нужное нам число F(n)
//    println("F($n) = $b")
//}

//
//fun main(){
//    println("Enter your number: ")
//    val n = readln().toInt()
//
//    for (i in 1..10){
//        println ("$n * $i = ${n * i}")
//
//    }
//
//}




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


