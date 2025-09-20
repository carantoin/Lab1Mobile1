import kotlin.random.Random

//Практическая работа 1
//12.54
//fun main() {
//    val random = Random(System.currentTimeMillis())
//    val students = Array(5) { courseIndex ->
//        IntArray(8) {
//            val baseStudents = when (courseIndex) {
//                0 -> 25  // 1 курс
//                1 -> 23  // 2 курс
//                2 -> 20  // 3 курс
//                3 -> 18  // 4 курс
//                4 -> 15  // 5 курс
//                else -> 20
//            }
//            baseStudents + random.nextInt(-3, 4)
//        }
//    }
//
//    val thirdCourseIndex = 2
//    val thirdCourseGroups = students[thirdCourseIndex]
//    val totalStudents = thirdCourseGroups.sum()
//    val averageStudents = totalStudents.toDouble() / thirdCourseGroups.size
//
//    println("Количество студентов по группам 3 курса: ${thirdCourseGroups.joinToString()}")
//    println("Общее количество студентов на 3 курсе: $totalStudents")
//    println("Среднее число студентов в одной группе на 3 курсе: ${"%.2f".format(averageStudents)}")
//
//    // Дополнительно: покажем данные по всем курсам
//    println("\nДанные по всем курсам:")
//    students.forEachIndexed { index, groups ->
//        println("Курс ${index + 1}: ${groups.joinToString()} (всего: ${groups.sum()})")
//    }
//}


//11.57
fun main() {
    val random = Random(System.currentTimeMillis())
    val precipitation = DoubleArray(28) { day ->
        val hasPrecipitation = when (day % 7) {
            0, 6 -> random.nextDouble() < 0.3
            else -> random.nextDouble() < 0.6
        }

        if (hasPrecipitation) {
            // Случайное количество осадков от 0.1 до 8.0 мм
            val amount = random.nextDouble(0.1, 8.0)
            "%.1f".format(amount).toDouble()
        } else {
            0.0
        }
    }

    var total = 0.0
    for (i in precipitation.indices) {
        if ((i + 1) % 2 == 0) {
            total += precipitation[i]
        }
    }

    println("Осадки по дням:")
    precipitation.forEachIndexed { index, amount ->
        println("День ${index + 1}: ${"%.1f".format(amount)} мм")
    }

    println("\nОбщее число осадков по четным числам: ${"%.1f".format(total)} мм")
}
