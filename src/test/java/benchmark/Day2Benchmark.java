package benchmark;


import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day2;

@State(Scope.Benchmark)
public class Day2Benchmark extends DailyBenchmark {

    @Param({"10", "100", "1000", "10000", "100000"})
    private int size;

    private String input;

    @Override
    @Setup
    public void setupBenchmark() {
        // Define the characters you want to include
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+ ";

        input = RandomUtils.generateString(size, characters);
    }

    @Benchmark
    public String reverse(Blackhole blackhole) {
        return Day2.reverse(input);
    }

    @Benchmark
    public String reverseInPlace(Blackhole blackhole) {
        return Day2.reverseInPlace(input);
    }

    @Benchmark
    public String reverseUsingBuilder(Blackhole blackhole) {
        return Day2.reverseUsesStringBuilder(input);
    }

    public static void main(String[] args) throws RunnerException {
        run(Day2Benchmark.class);
    }
}
