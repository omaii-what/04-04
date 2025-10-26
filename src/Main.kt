fun main() {
    println("Введите слова через пробел:")
    val words = readln().split(" ")

    var bestWord1 = ""
    var bestWord2 = ""
    var maxCommon = 0
    var bestLetters = listOf<Char>()

    for (i in words.indices) {
        for (j in i + 1 until words.size) {
            val word1 = words[i]
            val word2 = words[j]

            val freq1 = mutableMapOf<Char, Int>()
            val freq2 = mutableMapOf<Char, Int>()

            for (char in word1) {
                freq1[char] = freq1.getOrDefault(char, 0) + 1
            }
            for (char in word2) {
                freq2[char] = freq2.getOrDefault(char, 0) + 1
            }

            val common = mutableListOf<Char>()
            var count = 0

            for ((char, count1) in freq1) {
                val count2 = freq2[char] ?: 0
                val minCount = minOf(count1, count2)
                repeat(minCount) {
                    common.add(char)
                }
                count += minCount
            }

            if (count > maxCommon) {
                maxCommon = count
                bestWord1 = word1
                bestWord2 = word2
                bestLetters = common
            }
        }
    }

    println("Пара слов: $bestWord1 и $bestWord2")
    println("Количество общих букв: $maxCommon")
    println("Общие буквы: ${bestLetters.joinToString(", ")}")
}