package task3;

import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class APP {
    Lock lock=new ReentrantLock();
    public void dead(){
      lock.unlock();
      if(new Random().nextBoolean()){
          lock.unlock();
      }
        System.out.println("Hello");


    }}
