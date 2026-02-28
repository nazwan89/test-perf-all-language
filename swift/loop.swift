import Foundation

let start = DispatchTime.now()

for _ in 1...1000 {
    // loop body
}

let end = DispatchTime.now()
let nanoTime = end.uptimeNanoseconds - start.uptimeNanoseconds
let microseconds = Double(nanoTime) / 1_000.0

print(String(format: "Swift loop took: %.3f µs", microseconds))

// run with: swift swift/loop.swift