import kotlin.math.*
import kotlin.system.*
import kotlinx.coroutines.*
import com.google.gson.Gson

fun main() {
    mathComputation()
    stringConcat()
    jsonParseWrite()
    concurrencyTest()
}

fun mathComputation() {
    val start = System.nanoTime()
    var sum = 0.0
    for (i in 1..10_000_000)
        sum += sqrt(i.toDouble()) * sin(i.toDouble())
    val elapsed = (System.nanoTime() - start) / 1000
    println("Kotlin Math took: $elapsed µs, result=$sum")
}

fun stringConcat() {
    val start = System.nanoTime()
    val sb = StringBuilder()
    repeat(1_000_000) { sb.append("a") }
    val elapsed = (System.nanoTime() - start) / 1000
    println("Kotlin String concat took: $elapsed µs, length=${sb.length}")
}

fun jsonParseWrite() {
    val start = System.nanoTime()
    val gson = Gson()
    val list = List(100_000) { mapOf("id" to it, "name" to "Item$it") }
    val json = gson.toJson(list)
    val parsed = gson.fromJson(json, List::class.java)
    val elapsed = (System.nanoTime() - start) / 1000
    println("Kotlin JSON parse/write took: $elapsed µs, size=${parsed.size}")
}

fun concurrencyTest() = runBlocking {
    val start = System.nanoTime()
    val jobs = List(1000) { launch { sqrt(Math.random() * 1_000_000) } }
    jobs.joinAll()
    val elapsed = (System.nanoTime() - start) / 1000
    println("Kotlin concurrency took: $elapsed µs")
}