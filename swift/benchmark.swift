import Foundation

func measure(_ name: String, _ block: () -> Void) {
    let start = DispatchTime.now()
    block()
    let elapsed = Double(DispatchTime.now().uptimeNanoseconds - start.uptimeNanoseconds) / 1000.0
    print("Swift \(name) took: \(elapsed) µs")
}

measure("Math") {
    var sum = 0.0
    for i in 1...10_000_000 {
        sum += sqrt(Double(i)) * sin(Double(i))
    }
}

measure("String concat") {
    var s = ""
    for _ in 0..<1_000_000 {
        s += "a"
    }
}

measure("JSON parse/write") {
    let data = (0..<100_000).map { ["id": $0, "name": "Item\($0)"] }
    let jsonData = try! JSONSerialization.data(withJSONObject: data)
    _ = try! JSONSerialization.jsonObject(with: jsonData)
}

measure("Concurrency") {
    let group = DispatchGroup()
    for _ in 0..<1000 {
        group.enter()
        DispatchQueue.global().async {
            _ = sqrt(Double.random(in: 0..<1_000_000))
            group.leave()
        }
    }
    group.wait()
}