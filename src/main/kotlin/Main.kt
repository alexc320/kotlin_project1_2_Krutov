fun main() {
    println("Приложение подсчитывает количество различных символов во введенной строке. Символы в ответе распологает в алфавитном порядке. ")
    println("Введите строку")
    val text = readlnOrNull() ?: ""
    if (text.isEmpty()){
        println("Вы ввели пустую строку :(")
        return
    }
    println("Результат: ")
    for (char in 'A'..'z'){
        var count = 0
        for (c in text){
            if (c == char) {
                count++
            }
        }
        if (count > 0){
            println("$char - $count")
        }
    }
}