package Multihreading;

public class myThread implements Runnable{

    @Override
    public void run() {
        System.out.println("Thread is running " + Thread.currentThread().getName());
    }
}
