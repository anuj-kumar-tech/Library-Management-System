package If_else;

import java.util.Scanner;

public class Greatestofthree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st No : ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd No : ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd No : ");
        int c = sc.nextInt();

//        if(a>=b && a>=c) System.out.println(a);
//        else if(b>=a && b>=c) System.out.println(b);
//        else  System.out.println(c);
        if(a>b) // iska matlab b max nhi hoga
        {
            if(a>c) System.out.println(a);
            else System.out.println(c);
        }
        else { //b>a iska matlab a max nhi hoga
            if(b>c) System.out.println(b);
            else System.out.println(c);
        }
    }
}
