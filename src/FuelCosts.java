import java.util.Scanner;

public class FuelCosts {
    public static void main(String[]args){


        Scanner in = new Scanner(System.in);
        double mpg = 0.0;
        double costPerGallon = 0;
        double tankSize = 0;
        boolean done = false;
        double hundMile = 0.0;
        double maxDistincePerTank = 0.0;
        String trash = null;


        do {
            System.out.print("Please input the your tank size: ");
            if (in.hasNextInt()) {
                tankSize = in.nextInt();
                in.nextLine();

                if (tankSize>=0)
                    done = true;
                else System.out.println("Try again");



            }else{
                trash = in.nextLine();
                System.out.println("Thats not a double! " + trash);
            }


        }while (!done);

        do {
            done = false;
            System.out.print("Now please input how far in miles a gallon of gas will get you: ");
            if (in.hasNextInt()) {
                mpg = in.nextInt();
                in.nextLine();

                if (mpg>=0)
                    done = true;
                else System.out.println("Try again");
            }else{
                trash = in.nextLine();
                System.out.println("Thats not a double! " + trash);
            }
        }while (!done);
        do {
            done = false;
            System.out.print("Now finally how much it cost per gallon: ");
            if (in.hasNextInt()) {
                costPerGallon = in.nextInt();
                in.nextLine();

                if (costPerGallon>=0)
                    done = true;
                else System.out.println("Try again");



            }else{
                trash = in.nextLine();
                System.out.println("Thats not a double! " + trash);
            }


        }while (!done);



        hundMile = costPerGallon * 100;
        maxDistincePerTank = tankSize * mpg;


        System.out.println("It will cost $ " + hundMile + " to go 100 miles" );
        System.out.println("Ok your car can go " + maxDistincePerTank + " miles on a full tank of gas");


    }





}

