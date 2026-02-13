import java.util.Scanner;

public class TheatherKioskLab5 {
    static void main(String[] args) {

        {
            int age = 0;
            Scanner in = new Scanner(System.in);
            System.out.print("\nPlease enter your age as a number. ");
            if ( in.hasNextInt())
            {
                age = in.nextInt();
                if (age >= 21)
                    System.out.println("You get a wrist band");
                else{

                    System.exit(0);
                }
            }
            else{

                System.exit(0);

            }
        }
    }
}