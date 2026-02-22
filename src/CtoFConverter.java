import java.util.Scanner;

public class CtoFConverter {
    static void main(String[] args) {

        double celcius = 0;
        double farenheit = 0;
        boolean done = false;
        Scanner in = new Scanner(System.in);
        String trash;
        do {
            System.out.print("Please enter celcius: ");
            if(in.hasNextDouble()) {


                celcius = in.nextDouble();
                in.nextLine();
                done = true;

            }else
            {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash + " please try again");
            }

        } while (!done);
        farenheit = (celcius * 9 / 5) + 32;
        System.out.println("The farenheit is " + farenheit);


    }
}