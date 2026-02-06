package benchmark;

import java.util.stream.IntStream;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day1;

@State(Scope.Benchmark)
public class Day1Benchmark extends DailyBenchmark {

    // Fields for our test data
    @Param({"10", "100", "1000", "10000", "100000"})
    private int size;

    private int[] array;

    @Setup
    @Override
    public void setupBenchmark() {
        array = RandomUtils.generateArray(size);
    }

    // Implementation 1: Stream with AtomicInteger
    @Benchmark
    public int maxStream(Blackhole blackhole) {
        return Day1.max(array);
    }

    // Implementation 2: Basic loop
    @Benchmark
    public int maxBasic(Blackhole blackhole) {
        return Day1.maxBasic(array);
    }

    // Implementation 3: Optimized loop
    @Benchmark
    public int maxOptimized(Blackhole blackhole) {
        return Day1.maxBasicOpti(array);
    }

    @Benchmark
    public int maxBuiltIn(Blackhole blackhole) {
        return IntStream.of(array).max().orElseThrow(() ->
                new IllegalArgumentException("Empty array"));
    }

    public static void main(String[] args) throws RunnerException {
        run(Day1Benchmark.class);
    }
}