package benchmark;

import java.util.Arrays;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day9;

@State(Scope.Benchmark)
public class Day9Benchmark extends DailyBenchmark {

    @Param({"10", "100", "1000", "10000"})
    private int size;

    private int[] sortedArray;

    @Setup
    @Override
    public void setupBenchmark() {
        sortedArray = RandomUtils.generateArray(size);
        Arrays.sort(sortedArray);
    }

    @Benchmark
    public int removeDuplicatesFirstTry(Blackhole blackhole) {
        return Day9.removeDuplicatesFirstTry(sortedArray);
    }

    @Benchmark
    public int removeDuplicates(Blackhole blackhole) {
        return Day9.removeDuplicates(sortedArray);
    }

    @Benchmark
    public int removeDuplicatesReview(Blackhole blackhole) {
        return Day9.removeDuplicatesReview(sortedArray);
    }

    public static void main(String[] args) throws RunnerException {
        run(Day9Benchmark.class);
    }
}
