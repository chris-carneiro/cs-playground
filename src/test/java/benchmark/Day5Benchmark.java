package benchmark;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day5;

@State(Scope.Benchmark)
public class Day5Benchmark extends DailyBenchmark {
    @Param({"10", "100", "1000", "10000", "100000"})
    private int size;

    private String input;

    @Param({"0", "5", "10", "15", "20"})
    private int n;

    @Override
    @Setup
    public void setupBenchmark() {
        // Define the characters you want to include
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+ ";

        input = RandomUtils.generateString(size, characters);
    }

    @Benchmark
    public boolean isPalindrome(Blackhole blackhole) {
        return Day5.isPalindrome(input);
    }

    @Benchmark
    public boolean isPalindromeOptimized(Blackhole blackhole) {
        return Day5.isPalindromeOptimized(input);
    }

    @Benchmark
    public long factorial(Blackhole blackhole) {
        return Day5.factorial(n);
    }

    @Benchmark
    public long factorialOpti(Blackhole blackhole) {
        return Day5.factorialOpti(n);
    }


    public static void main(String[] args) throws RunnerException {
        run(Day5Benchmark.class);
    }

}
