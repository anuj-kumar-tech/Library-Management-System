package If_else;

import java.util.Scanner;

public class StudentsForm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = sc.nextInt();

        if(n%5==0 && n%3==0)
        {
            System.out.println("Anuj");
        }
        else if(n%5==0)
        {
            System.out.println("Abhi");
        }
        else if(n%3==0)
        {
            System.out.println("Aman");
        }
        else
        {
            System.out.println("Error");
        }
    }
}
