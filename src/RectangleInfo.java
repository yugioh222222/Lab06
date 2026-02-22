import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        double width = 0;
        double length = 0;
        boolean done = false;
        double area = 0.0;
        double perimeter = 0.0;
        double hypotenuse = 0.0;
        String trash = null;


        do {
            System.out.print("Please input the length of the rectangle: ");
            if (in.hasNextInt()) {
                length = in.nextInt();
                in.nextLine();

                if (length >= 0)
                    done = true;
                else System.out.println("Try again");


            } else {
                trash = in.nextLine();
                System.out.println("Thats not a double! " + trash);
            }


        } while (!done);
        do {
            done = false;
            System.out.print("Please input the width of the rectangle: ");
            if (in.hasNextInt()) {
                width = in.nextInt();
                in.nextLine();

                if (width >= 0)
                    done = true;
                else System.out.println("Try again");


            } else {
                trash = in.nextLine();
                System.out.println("Thats not a double! " + trash);
            }


        } while (!done);
        area = width * length;
        perimeter = width + length + width + length;
        hypotenuse = Math.sqrt(width * width + length * length);

        System.out.println("The area of the rectangle is " + area);
        System.out.println("The perimeter of the rectangle is " + perimeter);
        System.out.println("The hypotenuse of the rectangle is " + hypotenuse);

    }
}
