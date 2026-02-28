def start = System.nanoTime()

for (int i = 1; i <= 100000; i++) {
    // loop body
}

def elapsedMicros = (System.nanoTime() - start) / 1000
println "Groovy loop took: ${elapsedMicros} µs"