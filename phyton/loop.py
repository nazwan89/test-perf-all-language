import time

start = time.perf_counter()

for i in range(1, 100001):
    # loop body
    pass

elapsed_microseconds = (time.perf_counter() - start) * 1_000_000
print(f"Python loop took: {elapsed_microseconds:.3f} µs")

# run with: python3 phyton/loop.py