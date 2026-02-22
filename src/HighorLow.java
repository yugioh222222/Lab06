import java.util.Random;
import java.util.Scanner;

public class HighorLow {
    static void main(String[] args) {


        boolean done = false;
        boolean done1 = false;
        Random generator = new Random();
        int val = generator.nextInt(10) + 1;
        Scanner in = new Scanner(System.in);
        int num = 0;
        String trash;

        do {
            System.out.print("Guess the number 1-10: ");
            if (in.hasNextInt()) {
                num = in.nextInt();
                in.nextLine();

                if (num <= 10 && num >=1)
                    done = true;
                else System.out.println("Try again");



            }else{
                trash = in.nextLine();
                System.out.println("Thats not a double! " + trash);
            }


        }while (!done);
        if (val == num){
            System.out.println("You were correct " + num + " & " + val + " are the same ");
        }
        else if (val  > num) {
            System.out.println("You were wrong " + num + " is less than " + val);
        }
        else if (val < num){
            System.out.println("You were wrong " + num + " is greater than " + val);
        }



    }
}