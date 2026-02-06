package benchmark;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.RunnerException;

import io.days.Day11;
import io.days.lib.tree.SinglyLinkedList;

@State(Scope.Benchmark)
public class Day11Benchmark extends DailyBenchmark {

    @Param({"10", "100", "1000", "10000"})
    private int size;

    private SinglyLinkedList list;

    @Setup(Level.Trial)
    @Override
    public void setupBenchmark() {
        list = new SinglyLinkedList();
        int[] array = RandomUtils.generateArray(size);
        for (int val : array) {
            list.append(val);
        }
    }

    @Benchmark
    public SinglyLinkedList.Node findMiddle(Blackhole blackhole) {
        return Day11.findMiddleNode(list);
    }

    @Benchmark
    public SinglyLinkedList.Node findMiddleSlowFast(Blackhole blackhole) {
        return Day11.findMiddleNodeSlowFast(list);
    }

    public static void main(String[] args) throws RunnerException {
        run(Day11Benchmark.class);
    }
}
