package If_else;

import java.util.Scanner;

public class Quadrant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of x : ");
        int x = sc.nextInt();
        System.out.print("Enter the value of y : ");
        int y = sc.nextInt();

        if(x>0 &&y>0)
        {
            System.out.println("The point (" + x + ", " + y + ") lies in 1st quadrant");

        }else if(x<0 && y>0)
        {
            System.out.println("The point (" + x + ", " + y + ") lies in 2nd quadrant");

        }
        else if(x<0 && y<0)
        {
            System.out.println("The point (" + x + "),(" + y + ") lies in 3rd quadrant");
        }
        else if(x>0 && y<0)
        {
            System.out.println("The point (" + x + ",(" + y + " lies in 4th quadrant");
        }else if(x==0 && y==0)
        {
            System.out.println("The point is in origin");
        }
        else if(x==0)
        {
            System.out.println("The point is in x-axis");
        }else {
            System.out.println("The point is in y-axis");
        }

    }
}
