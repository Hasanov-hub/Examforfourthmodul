package task2;

public class Oshpaz implements Runnable {
    private Restaurant restaurant;
    private String taom;

    public Oshpaz(Restaurant restaurant,String taom) {
        this.restaurant = restaurant;
        this.taom=taom;
    }


    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            restaurant.addProduct(taom);
        }
    }
}
