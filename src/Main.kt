fun main() {
    print("Введите число n: ")
    val n = readLine()?.toIntOrNull() ?: return

    println("Простые числа-палиндромы в двоичной системе (не более $n):")
    val results = findBinaryPalindromePrimes(n)
    results.forEach { prime ->
        println("$prime (двоичная запись: ${prime.toString(2)})")
    }
    println("Найдено чисел: ${results.size}")
}

//является ли число палиндромом
fun isBinaryPalindrome(number: Int): Boolean {
    val binaryString = number.toString(2)
    return binaryString == binaryString.reversed()
}

//проверка числа
fun isPrime(number: Int): Boolean {
    if (number < 2) return false
    if (number == 2) return true
    if (number % 2 == 0) return false

    var divisor = 3
    while (divisor * divisor <= number) {
        if (number % divisor == 0) return false
        divisor += 2
    }
    return true
}

//поиск чисел-палиндромов
fun findBinaryPalindromePrimes(limit: Int): List<Int> {
    val result = mutableListOf<Int>()

    for (num in 2..limit) {
        if (isPrime(num) && isBinaryPalindrome(num)) {
            result.add(num)
        }
    }

    return result
}