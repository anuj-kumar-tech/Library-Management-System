package Linkedlist;
import java.util.HashMap;
import java.util.Scanner;

public class Multipleduplicate {
    public static boolean isDuplicate(int []nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num:nums)
        {
            if(map.containsKey(num)) map.put(num,map.get(num)+1);
            else map.put(num,1);
        }
        for (int label : map.keySet()) {
            if (map.get(label) > 1) return true;   // duplicate found

        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {1,2,2,3,3,4,4,4};
        if(isDuplicate(arr)) System.out.println("Duplicate elements exists");
        else System.out.println("No duplicate elements.");


    }
}
