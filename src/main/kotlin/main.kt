fun main() {
    val userName = "Дмитрий"
    val agoInSeconds = 22 //* 60 //* 60 //для проверки минут и часов раскомментировать доп.множитель

    println("$userName был(а) в сети ${agoToText(agoInSeconds)}.")
}

fun agoToText(ago: Int): String {
    return when (ago) {
        in 1..<60 -> "только что"
        in 61..<60 * 60 + 1 -> "${secToMinutes(ago)} тому назад"
        in 60 * 60 + 1..<24 * 60 * 60 + 1 -> "${secToHours(ago)} тому назад"
        in 24 * 60 * 60 + 1..<2 * 24 * 60 * 60 + 1 -> "вчера"
        in 2 * 24 * 60 * 60 + 1..<3 * 24 * 60 * 60 -> "позавчера"
        else -> "давно"
    }
}

fun secToMinutes(sec: Int): String {
    val min = sec / 60
    return when {
        min % 10 == 1 && min % 100 != 11 -> "$min минуту"
        min % 10 in 2..<5 && min % 100 !in 12..<15 -> "$min минуты"
        else -> "$min минут"
    }
}

fun secToHours(sec: Int): String {
    val hours = sec / 60 / 60
    return when {
        hours % 10 == 1 && hours % 100 != 11 -> "$hours час"
        hours % 10 in 2..<5 && hours % 100 !in 12..<15 -> "$hours часа"
        else -> "$hours часов"
    }
}