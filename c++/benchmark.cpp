#include <iostream>
#include <cmath>
#include <chrono>
#include <thread>
#include <vector>
#include <string>
#include <nlohmann/json.hpp>

using namespace std;
using json = nlohmann::json;

void mathComputation() {
    auto start = chrono::high_resolution_clock::now();
    double sum = 0;
    for (int i = 1; i <= 10000000; ++i)
        sum += sqrt(i) * sin(i);
    auto elapsed = chrono::duration_cast<chrono::microseconds>(
        chrono::high_resolution_clock::now() - start).count();
    cout << "C++ Math took: " << elapsed << " µs, result=" << sum << endl;
}

void stringConcat() {
    auto start = chrono::high_resolution_clock::now();
    string s;
    for (int i = 0; i < 1000000; ++i)
        s += "a";
    auto elapsed = chrono::duration_cast<chrono::microseconds>(
        chrono::high_resolution_clock::now() - start).count();
    cout << "C++ String concat took: " << elapsed << " µs, length=" << s.length() << endl;
}

void jsonParseWrite() {
    auto start = chrono::high_resolution_clock::now();
    json data = json::array();
    for (int i = 0; i < 100000; ++i)
        data.push_back({{"id", i}, {"name", "Item" + to_string(i)}});
    string dump = data.dump();
    auto parsed = json::parse(dump);
    auto elapsed = chrono::duration_cast<chrono::microseconds>(
        chrono::high_resolution_clock::now() - start).count();
    cout << "C++ JSON parse/write took: " << elapsed << " µs, size=" << parsed.size() << endl;
}

void concurrencyTest() {
    auto start = chrono::high_resolution_clock::now();
    vector<thread> threads;
    for (int i = 0; i < 1000; ++i)
        threads.emplace_back([](){ sqrt(rand() % 1000000); });
    for (auto &t : threads) t.join();
    auto elapsed = chrono::duration_cast<chrono::microseconds>(
        chrono::high_resolution_clock::now() - start).count();
    cout << "C++ concurrency took: " << elapsed << " µs" << endl;
}

int main() {
    mathComputation();
    stringConcat();
    jsonParseWrite();
    concurrencyTest();
}