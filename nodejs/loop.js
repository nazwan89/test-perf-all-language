const start = process.hrtime.bigint();

for (let i = 1; i <= 100000; i++) {
  // loop body
}

const end = process.hrtime.bigint();
const elapsedMicroseconds = Number(end - start) / 1000; // ns → µs

console.log(`Node.js loop took: ${elapsedMicroseconds.toFixed(3)} µs`);

//run with: node nodejs/loop.js