start = System.monotonic_time()

for _i <- 1..100000 do
  # loop body
end

elapsed = (System.monotonic_time() - start) / 1000
IO.puts("Elixir loop took: #{elapsed} µs")