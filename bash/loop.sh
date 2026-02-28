#!/usr/bin/env bash

start=$(date +%s%N)

for i in {1..100000}; do
  : # loop body (no-op)
done

end=$(date +%s%N)
elapsed=$(( (end - start) / 1000 )) # convert nanoseconds to microseconds

echo "Bash loop took: ${elapsed} µs"