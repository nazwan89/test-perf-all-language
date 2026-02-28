import math, json, time, concurrent.futures

def math_computation():
    start = time.perf_counter_ns()
    total = sum(math.sqrt(i) * math.sin(i) for i in range(1, 10_000_001))
    elapsed = (time.perf_counter_ns() - start) / 1000
    print(f"Python Math took: {elapsed:.3f} µs, result={total}")

def string_concat():
    start = time.perf_counter_ns()
    s = ""
    for _ in range(1_000_000):
        s += "a"
    elapsed = (time.perf_counter_ns() - start) / 1000
    print(f"Python String concat took: {elapsed:.3f} µs, length={len(s)}")

def json_parse_write():
    start = time.perf_counter_ns()
    data = [{"id": i, "name": f"Item{i}"} for i in range(100_000)]
    json_data = json.dumps(data)
    parsed = json.loads(json_data)
    elapsed = (time.perf_counter_ns() - start) / 1000
    print(f"Python JSON parse/write took: {elapsed:.3f} µs, size={len(parsed)}")

def concurrency_test():
    start = time.perf_counter_ns()
    with concurrent.futures.ThreadPoolExecutor(max_workers=8) as executor:
        list(executor.map(lambda _: math.sqrt(math.random() * 1_000_000), range(1000)))
    elapsed = (time.perf_counter_ns() - start) / 1000
    print(f"Python concurrency took: {elapsed:.3f} µs")

if __name__ == "__main__":
    math_computation()
    string_concat()
    json_parse_write()
    concurrency_test()