package com.example.uniquegenerator

object UniqueNumberGenerator {

    fun generate(count: Int, min: Int, max: Int): List<Int> {
        val result = HashSet<Int>(count * 2)
        while (result.size < count) {
            result.add((min..max).random())
        }
        return result.toList()
    }
}