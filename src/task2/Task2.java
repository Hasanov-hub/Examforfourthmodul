package task2;

public class Task2 {
    static void main(String[] args) {
        Restaurant restaurant=new Restaurant();
        Oshpaz oshpaz=new Oshpaz(restaurant,"Somsa");
        Ofitsiant ofitsiant=new Ofitsiant(restaurant);
        Thread thread=new Thread(ofitsiant,"Ofitsiant");
        Thread thread1=new Thread(oshpaz,"Oshpaz");
        thread1.start();
        thread.start();
    }
}
