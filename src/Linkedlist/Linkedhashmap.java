package Linkedlist;

import java.util.LinkedHashMap;

public class Linkedhashmap {
    static LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
    public  static void insert(int key, String value){
        map.put(key,value);
    }
    public  static void getValue(int key)
    {
        if(map.containsKey(key)) System.out.println("Value at "+key+ " = " +map.get(key));
        else System.out.println("Key not found.");
    }
    public static void removeValue(int key)
    {
        map.remove(key);
    }
    public static void display()
    {
        System.out.println(map);
    }
    public static void main(String[] args) {

        insert(105, "Aman");
        insert(102, "Rohit");
        insert(103, "Anuj");

        // get() method → Get value using key

        System.out.println("Before removing elements is : ");
        display();
        getValue(102);
        removeValue(103);
        System.out.println("After removing the updated elements is : ");
        display();

    }
}

