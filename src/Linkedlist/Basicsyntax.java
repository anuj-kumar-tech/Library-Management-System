package Linkedlist;

import java.util.LinkedList;


public class Basicsyntax {
    public static void main(String[] args) {
        LinkedList<String> a = new LinkedList<String>();

        a.add("anuj");
        a.add("aman");
        a.add("alok");
        a.add("abhi");
        System.out.println(a);
        a.remove("abhi");
        System.out.println(a);
    }
}
