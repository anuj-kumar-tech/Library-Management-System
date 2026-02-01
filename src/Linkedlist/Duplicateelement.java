package Linkedlist;

import java.util.HashMap;

public class Duplicateelement {
    public static boolean isDuplicate(int [] currency){
        HashMap<Integer, Integer> locker = new HashMap<>();
        for(int curr: currency){
            if(locker.containsKey(curr)) return true;
            locker.put(curr, 1);
        }
        return false;
    }
    public static void main(String[] args) {
        int [] currency = {22,34,22,11};
        boolean hasDuplicate = isDuplicate(currency);
        System.out.println(hasDuplicate);
    }
}
