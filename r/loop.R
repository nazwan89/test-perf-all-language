start <- proc.time()

for (i in 1:100000) {
  # loop body
}

elapsed <- (proc.time() - start)["elapsed"] * 1e6
cat(sprintf("R loop took: %.3f µs\n", elapsed))