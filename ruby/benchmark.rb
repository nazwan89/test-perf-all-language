require 'json'

def measure(name)
  start = Process.clock_gettime(Process::CLOCK_MONOTONIC, :nanosecond)
  yield
  elapsed = (Process.clock_gettime(Process::CLOCK_MONOTONIC, :nanosecond) - start) / 1000.0
  puts "Ruby #{name} took: #{elapsed.round(3)} µs"
end

measure("Math") do
  sum = 0
  (1..10_000_000).each { |i| sum += Math.sqrt(i) * Math.sin(i) }
end

measure("String concat") do
  s = ""
  1_000_000.times { s += "a" }
end

measure("JSON parse/write") do
  data = (0...100_000).map { |i| {id: i, name: "Item#{i}"} }
  json = JSON.generate(data)
  parsed = JSON.parse(json)
end

measure("Concurrency") do
  threads = (1..1000).map { Thread.new { Math.sqrt(rand * 1_000_000) } }
  threads.each(&:join)
end