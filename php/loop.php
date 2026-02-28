<?php
$start = microtime(true);

for ($i = 1; $i <= 100000; $i++) {
    // loop body
}

$elapsed_microseconds = (microtime(true) - $start) * 1_000_000;
printf("PHP loop took: %.3f µs\n", $elapsed_microseconds);

//run with: php php/loop.php