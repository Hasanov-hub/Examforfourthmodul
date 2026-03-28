package task3;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadlockExample {
    private int from ;
    private int to ;
    private int amount=-1;

    public DeadlockExample(int from, int to) {
        this.from = from;
        this.to = to;
    }

    Lock lock = new ReentrantLock();
    Condition condition = lock.newCondition();

    public void balance() {
        lock.lock();
        while (from - to < 0) {
            try {
                condition.await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        amount = from - to;
        System.out.println(Thread.currentThread().getName() + " | " + amount);
        lock.unlock();
//unlockni finallyda yozmasak deadlock hosil bo'lishi mumkin


    }


}
