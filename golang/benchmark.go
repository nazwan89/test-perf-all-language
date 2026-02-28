package main

import (
	"encoding/json"
	"fmt"
	"math"
	"sync"
	"time"
)

func main() {
	mathComputation()
	stringConcat()
	jsonParseWrite()
	concurrencyTest()
}

func mathComputation() {
	start := time.Now()
	sum := 0.0
	for i := 1; i <= 10_000_000; i++ {
		sum += math.Sqrt(float64(i)) * math.Sin(float64(i))
	}
	fmt.Printf("Go Math took: %d µs, result=%f\n", time.Since(start).Microseconds(), sum)
}

func stringConcat() {
	start := time.Now()
	s := ""
	for i := 0; i < 1_000_000; i++ {
		s += "a"
	}
	fmt.Printf("Go String concat took: %d µs, length=%d\n", time.Since(start).Microseconds(), len(s))
}

func jsonParseWrite() {
	start := time.Now()
	data := make([]map[string]interface{}, 100_000)
	for i := 0; i < 100_000; i++ {
		data[i] = map[string]interface{}{"id": i, "name": fmt.Sprintf("Item%d", i)}
	}
	jsonBytes, _ := json.Marshal(data)
	var parsed []map[string]interface{}
	_ = json.Unmarshal(jsonBytes, &parsed)
	fmt.Printf("Go JSON parse/write took: %d µs, size=%d\n", time.Since(start).Microseconds(), len(parsed))
}

func concurrencyTest() {
	start := time.Now()
	var wg sync.WaitGroup
	for i := 0; i < 1000; i++ {
		wg.Add(1)
		go func() {
			math.Sqrt(float64(time.Now().UnixNano()))
			wg.Done()
		}()
	}
	wg.Wait()
	fmt.Printf("Go concurrency took: %d µs\n", time.Since(start).Microseconds())
}
