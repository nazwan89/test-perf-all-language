use Time::HiRes qw(gettimeofday tv_interval);

my $start = [gettimeofday];

for (1..100000) {
    # loop body
}

my $elapsed = tv_interval($start) * 1_000_000;
printf("Perl loop took: %.3f µs\n", $elapsed);