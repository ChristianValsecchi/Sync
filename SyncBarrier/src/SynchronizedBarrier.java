public class SynchronizedBarrier {
    private final int THRESHOLD;
    private int workingThreads;

    public SynchronizedBarrier (int threshold) {
        this.THRESHOLD = threshold;
    }

    public synchronized void ultraWaiting(BarrierThread bt) throws InterruptedException {
        workingThreads++;
        while (workingThreads < THRESHOLD) {
            System.out.println(bt.getName() + " is waiting...");
            wait();
        }
        notifyAll();
    }


}
