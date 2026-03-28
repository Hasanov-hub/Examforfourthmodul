package task4;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Task4 {
    static Scanner scanner = new Scanner(System.in);

    static void main(String[] args) {
        User user = new User("Ali", 1234, Status.ACTIVE);
        int count = 0;
        LocalDateTime localDateTime = null;
        while (true) {
            if (user.getStatus().equals(Status.BLOCK)) {
                if (LocalDateTime.now().isBefore(localDateTime)) {
                   return;
                } else {
                    user.setStatus(Status.ACTIVE);
                    count = 0;
                }
            }
            System.out.print("Enter password: ");
            int password = scanner.nextInt();
            if(user.getPassword()==password){
                System.out.println("Welcome "+ user.getName());
                break;
            }
            else {
                System.out.println("Try again");
                count++;
            }
            if(count==3){
                user.setStatus(Status.BLOCK);
                localDateTime=LocalDateTime.now().plusHours(1);
                System.out.println("You are blocked until "+ localDateTime);
            }
        }

    }
}
