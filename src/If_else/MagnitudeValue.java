package If_else;

import java.util.Scanner;

public class MagnitudeValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value : ");
        int n = sc.nextInt();
        if(Math.abs(n) < 69)
        {
            System.out.println("The number is less than 69");
        }
        else
        {
            System.out.println("Sorry the number is greater than 69");
        }
    }
}
