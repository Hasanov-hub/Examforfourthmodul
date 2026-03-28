package task1;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Counter {
    Lock lock = new ReentrantLock();
    int num = 1;


    public void count() {
        num++;
    } //shu yerda race condition muommosi bo'lishi mumkin

    public void counter() {
        lock.lock();
        try {
            num++;
            System.out.println(Thread.currentThread().getName() + " | " + num);
        } finally {
            lock.unlock();
        }

    }

}
