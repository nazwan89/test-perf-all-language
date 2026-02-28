fun main() {
    val start = System.nanoTime()

    for (i in 1..100000) {
        // loop body
    }

    val end = System.nanoTime()
    val elapsedMicroseconds = (end - start) / 1000.0
    println("Kotlin loop took: %.3f µs".format(elapsedMicroseconds))
}

// run with: kotlin/Loop.kt