const start = process.hrtime.bigint();

for (let i = 1; i <= 100000; i++) {
  // loop body
}

const end = process.hrtime.bigint();
const elapsedMicroseconds = Number(end - start) / 1000; // ✅ 1 microsecond = 1000 nanoseconds

console.log(`TypeScript loop took: ${elapsedMicroseconds.toFixed(3)} µs`);