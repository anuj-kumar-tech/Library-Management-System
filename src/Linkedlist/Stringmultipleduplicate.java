package Linkedlist;
import java.util.HashMap;

public class Stringmultipleduplicate {

    public static boolean isDuplicate(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }

        for (char key : map.keySet()) {
            if (map.get(key) > 1) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "programming";

        if (isDuplicate(s))
            System.out.println("Duplicate characters exist");
        else
            System.out.println("No duplicate characters");
    }
}
