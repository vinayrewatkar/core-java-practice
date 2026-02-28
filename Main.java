import Multihreading.SynchronousImpl;
import Multihreading.myThread;

public class Main{
    public static void main(String[] args) throws InterruptedException {
        SynchronousImpl s1 = new SynchronousImpl();
        SynchronousImpl s2 = new SynchronousImpl();

        int numberOfT = 100;
        int incr = 1000;
        Thread[] threads = new Thread[numberOfT];
        for(int i=0;i<numberOfT;i++){
                threads[i] = new Thread(() ->{
                    for (int j=0;j<incr;j++){
                        try {
                            s1.increment();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            );
                threads[i].start();
        }

        Thread[] threads2 = new Thread[numberOfT];
        for(int i=0;i<numberOfT;i++){
            threads2[i] = new Thread(() ->{
                for (int j=0;j<incr;j++){
                    try {
                        s2.increment();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            );
            threads2[i].start();
        }
        for (int i = 0; i < numberOfT; i++) {
            threads[i].join();
        }
        for (int i = 0; i < numberOfT; i++) {
            threads2[i].join();
        }

        System.out.println("Final Counter: " + s1.getCounter());
        System.out.println("Final Counter: " + s2.getCounter());
    }
}