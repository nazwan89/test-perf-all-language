object Loop {
  def main(args: Array[String]): Unit = {
    val start = System.nanoTime()

    for (i <- 1 to 100000) {
      // loop body
    }

    val elapsed = (System.nanoTime() - start) / 1000
    println(s"Scala loop took: $elapsed µs")
  }
}