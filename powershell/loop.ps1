$start = [DateTime]::UtcNow

for ($i = 1; $i -le 100000; $i++) {
    # loop body
}

$elapsed = ([DateTime]::UtcNow - $start).TotalMilliseconds * 1000
Write-Output ("PowerShell loop took: {0:N3} µs" -f $elapsed)