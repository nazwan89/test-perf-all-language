#include <iostream>
#include <chrono>

int main() {
    auto start = std::chrono::high_resolution_clock::now();

    for (int i = 1; i <= 100000; ++i) {
        // loop body
    }

    auto end = std::chrono::high_resolution_clock::now();
    auto elapsed_us = std::chrono::duration_cast<std::chrono::microseconds>(end - start).count();

    std::cout << "C++ loop took: " << elapsed_us << " µs" << std::endl;
    return 0;
}

// run with: g++ -o loop c++/loop.cpp && ./loop