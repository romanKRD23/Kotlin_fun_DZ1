import javax.print.attribute.standard.PagesPerMinute

fun main() {
     val seconds = 75650
     println(seconds)
     val minutes = (seconds+59)/60
     val hours=seconds/3600

     fun getMinute(minutes: Int): String {
          return when (minutes) {

                    1, 21, 31, 41, 51 -> "минуту"

                    2, 22, 32, 42, 52,
                    3, 23, 33, 43, 53,
                    4, 24, 34, 44, 54 -> "минуты"

                    5, 25, 35, 45, 55,
                    6, 26, 36, 46, 56,
                    7, 27, 37, 47, 57,
                    8, 28, 38, 48, 58,
                    9, 29, 39, 49, 59 -> "минут"

                    11, 12, 13, 14 -> "минут"
               else -> "минут"
          }
     }


     fun getHours(hours: Int): String {

          return when (hours) {
               1, 21 -> "час"
               2, 3, 4, 22, 23, 24, -> "часа"
               else -> "часов"
          }
     }

     fun agoToText (seconds: Int): String {
                    return when {
               seconds <= 60 -> "был(а) только что"
               seconds in 61..60 * 60 -> "был(а) $minutes ${getMinute(minutes)}  назад"
               seconds in 60 * 60 + 1..24 * 60 * 60 -> "был(а) $hours ${getHours(hours)} назад"
               seconds in 24 * 60 * 60..24 * 60 * 60 * 2 -> "был(а) вчера"
               seconds in 24 * 60 * 60 * 2..24 * 60 * 60 * 3 -> "был(а) позавчера"
               else -> "был(а) давно"
          }
     }
     println(agoToText(seconds))
     }


