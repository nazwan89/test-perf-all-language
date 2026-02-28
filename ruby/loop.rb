start = Process.clock_gettime(Process::CLOCK_MONOTONIC)

for i in 1..100000
  # loop body
end

elapsed = (Process.clock_gettime(Process::CLOCK_MONOTONIC) - start) * 1_000_000
puts "Ruby loop took: #{elapsed.round(2)} µs"