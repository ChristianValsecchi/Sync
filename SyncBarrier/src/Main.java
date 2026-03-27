import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final int maxThreads = 10;
        ArrayList<BarrierThread> threads = new ArrayList<>();

        SynchronizedBarrier synchronizedBarrier = new SynchronizedBarrier(maxThreads);

        for (int i = 0; i < maxThreads; i++)
            threads.add(new BarrierThread("T-"+(i+1), synchronizedBarrier));

        for (BarrierThread t : threads) t.start();
        for (BarrierThread t : threads) t.join();
    }
}
