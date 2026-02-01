package Linkedlist;
import java.util.TreeSet;
public class Treeset {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(12);
        set.add(34);
        set.add(21);
        set.add(10);
        System.out.println(set);
       ;
        set.remove(12);
        System.out.println("Updated array is : ");
        System.out.println(set);
    }
}
