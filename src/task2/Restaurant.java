package task2;

import java.util.Collections;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Restaurant {
    private   String taom;
    private boolean buffer=false;
    Lock lock=new ReentrantLock();
    Condition condition=lock.newCondition();
    public void addProduct(String dish){
      lock.lock();
        try {
            Thread.sleep(1000);
            while (buffer){
                condition.await();
            }
            taom=dish;
            buffer=true;
            condition.signalAll();
            System.out.println(Thread.currentThread().getName()+ " | Added:  "+dish);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }

    public void takeProduct(){
        lock.lock();
        try {
            Thread.sleep(1000);
            while (!buffer){
                condition.await();
            }
            String res=taom;
            buffer=false;
            condition.signalAll();
            System.out.println(Thread.currentThread().getName()+ " | Taked: "+res);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }



    }
}
