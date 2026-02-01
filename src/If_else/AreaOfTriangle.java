package If_else;
import java.sql.SQLOutput;
import java.util.Scanner;
public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Base : ");
        int l = sc.nextInt();
        System.out.print("Enter Height : ");
        int b = sc.nextInt();
        int area = l * b;
        int par = 2*(l+b);
        if(area > par)
        {
            System.out.println("Area is greater");
        }
        else
        {
            System.out.println("Parameter is greater.");
        }
    }
}
