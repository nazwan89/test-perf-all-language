import { performance } from "perf_hooks";

function mathComputation() {
  const start = performance.now();
  let sum = 0;
  for (let i = 1; i <= 10_000_000; i++) {
    sum += Math.sqrt(i) * Math.sin(i);
  }
  console.log(`Node Math took: ${(performance.now() - start) * 1000} µs, result=${sum}`);
}

function stringConcat() {
  const start = performance.now();
  let s = "";
  for (let i = 0; i < 1_000_000; i++) {
    s += "a";
  }
  console.log(`Node String concat took: ${(performance.now() - start) * 1000} µs, length=${s.length}`);
}

function jsonParseWrite() {
  const start = performance.now();
  const data = Array.from({ length: 100_000 }, (_, i) => ({ id: i, name: `Item${i}` }));
  const json = JSON.stringify(data);
  const parsed = JSON.parse(json);
  console.log(`Node JSON parse/write took: ${(performance.now() - start) * 1000} µs, size=${parsed.length}`);
}

async function concurrencyTest() {
  const start = performance.now();
  await Promise.all(
    Array.from({ length: 1000 }, async () => Math.sqrt(Math.random() * 1_000_000))
  );
  console.log(`Node concurrency took: ${(performance.now() - start) * 1000} µs`);
}

(async () => {
  mathComputation();
  stringConcat();
  jsonParseWrite();
  await concurrencyTest();
})();