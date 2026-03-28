package task1;

public class Main {
    static void main(String[] args) {

        //1-variant//
        // Task-1//
        Counter counter=new Counter();



        Thread runnable1= new Thread(()->{
            for (int i = 0; i <10000 ; i++) {
                counter.counter();
            }
        });
        Thread runnable2= new Thread(()->{
            for (int i = 0; i < 10000; i++) {
                counter.counter();
            }
        });
        runnable2.start();
        runnable1.start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(counter.num);


    }
}