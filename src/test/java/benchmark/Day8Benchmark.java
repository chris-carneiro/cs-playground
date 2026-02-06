package benchmark;

import java.util.Arrays;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day8;

@State(Scope.Benchmark)
public class Day8Benchmark extends DailyBenchmark {

    @Param({"10", "100", "1000", "10000"})
    private int size;

    private int target;


    private int[] array;


    @Setup
    @Override
    public void setupBenchmark() {
        array = RandomUtils.generateArray(size);
        Arrays.sort(array);
        target = RandomUtils.randomInteger();
    }

    @Benchmark
    public boolean hasPairTargetSumBruteForce(Blackhole blackhole) {
        return Day8.hasPairForTargetSumBruteForce(array, target);
    }

    @Benchmark
    public boolean hasPairTargetSumTwoPointers(Blackhole blackhole) {
        return Day8.hasPairForTargetSum(array, target);
    }


    public static void main(String[] args) throws RunnerException {
        run(Day8Benchmark.class);
    }
}
