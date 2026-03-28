package task2;

public class Ofitsiant implements Runnable{
    private Restaurant restaurant;

    public Ofitsiant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
    @Override
    public void run() {
        for (int i = 0; i <10 ; i++) {
       restaurant.takeProduct();
        }

    }
}
