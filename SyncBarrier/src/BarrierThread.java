import java.util.Random;

public class BarrierThread extends Thread {
    private Random random;
    private SynchronizedBarrier synchronizedBarrier;

     public BarrierThread (String name, SynchronizedBarrier sb) {
         super(name);
         this.random = new Random();
         this.synchronizedBarrier = sb;
     }

     @Override
     public void run() {
         try {
             //works
             sleep(2000 + random.nextInt(3000));
             //reaches barrier
             synchronizedBarrier.ultraWaiting(this);
             //wakes up
             System.out.println(getName() + " is working on a weekend like usual.");


         } catch (InterruptedException e) {
             interrupt();
         }
     }
}
