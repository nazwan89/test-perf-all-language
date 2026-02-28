package main

import (
	"fmt"
	"time"
)

func main() {
	start := time.Now()

	for i := 1; i <= 100000; i++ {
		// loop body
	}

	elapsed := time.Since(start)
	fmt.Printf("Go loop took: %v\n", elapsed)
}

//run with: go run golang/loop.go
