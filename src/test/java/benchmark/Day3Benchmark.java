package benchmark;

import java.util.Map;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day3;

@State(Scope.Thread)
public class Day3Benchmark extends DailyBenchmark {

    @Param({"10", "100", "1000"})
    private int taskCount;

    @Param({"100", "1000", "10000"})
    private int operationsPerTask;

    @Param({"1", "2", "4", "8"})
    private int poolSize;

    @Override
    public void setupBenchmark() {
//        no op
    }

    @Benchmark
    public Map<Integer, Integer> fillHashMapParallel(Blackhole blackhole) throws InterruptedException {
        return Day3.safeConccurentHashMap(poolSize, taskCount, operationsPerTask);
    }

    public static void main(String[] args) throws RunnerException {
        run(Day3Benchmark.class);
    }
}
