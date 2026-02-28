package Multihreading;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class SynchronousImpl {
    private int counter = 0;

    ReentrantLock lock = new ReentrantLock();
    public void increment() throws InterruptedException {
        if(lock.tryLock(5, TimeUnit.SECONDS)){
            try {
                counter++;
            }
            finally {
                lock.unlock();
            }
        }
    }
    public int getCounter() {
        return counter;
    }
}


