import groovy.json.JsonOutput
import groovy.json.JsonSlurper

def measure(name, closure) {
    def start = System.nanoTime()
    closure()
    def elapsed = (System.nanoTime() - start) / 1000
    println "Groovy ${name} took: ${elapsed} µs"
}

measure("Math") {
    def sum = 0
    (1..10_000_000).each { sum += Math.sqrt(it) * Math.sin(it) }
}

measure("String concat") {
    def sb = new StringBuilder()
    (1..1_000_000).each { sb.append("a") }
}

measure("JSON parse/write") {
    def list = (0..<100_000).collect { [id: it, name: "Item$it"] }
    def json = JsonOutput.toJson(list)
    def parsed = new JsonSlurper().parseText(json)
}

measure("Concurrency") {
    def threads = (1..1000).collect {
        Thread.start { Math.sqrt(Math.random() * 1_000_000) }
    }
    threads*.join()
}