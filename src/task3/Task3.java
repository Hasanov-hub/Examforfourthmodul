package task3;

public class Task3 {
    static void main(String[] args) {
        DeadlockExample deadlockExample=new DeadlockExample(10000,5000);


        Thread thread=new Thread(()->{
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            deadlockExample.balance();});
        Thread thread1=new Thread(()->{ try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
            deadlockExample.balance();});
        Thread thread2=new Thread(()->{ try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
            deadlockExample.balance();});
        Thread thread3=new Thread(()->{ try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
            deadlockExample.balance();});
        Thread thread4=new Thread(()->{ try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
            deadlockExample.balance();});
        thread2.start();
        thread1.start();
        thread3.start();
        thread4.start();
        thread.start();

    }

}
