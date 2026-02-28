package Multihreading;

import java.sql.SQLOutput;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLocks {
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private Map<Integer,Integer> map = new HashMap<>();

    public void getele(int k){
        lock.readLock().lock();
        try{
            System.out.println(map.get(k));
        }
        finally {
            lock.readLock().unlock();
        }
    }
    public void putele(int k, int v){
        lock.writeLock().lock();
        try{
            if(map.containsKey(k)){
                map.put(map.get(k),v);
            }
            else{
                map.put(k,v);
            }
        }
        finally {
            lock.writeLock().unlock();
        }
    }
}
