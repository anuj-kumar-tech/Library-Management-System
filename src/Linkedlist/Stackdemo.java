package Linkedlist;
import java.util.Stack;
public class Stackdemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(23);
        stack.push(45);
        stack.push(34);
        stack.push(67);

        System.out.println(stack);
        System.out.println(stack.search(67));
        System.out.println(stack.peek());
        System.out.println(stack.empty());
//        stack.pop();
//        System.out.println(stack);
//        System.out.println(stack.empty());
//        System.out.println(stack);
    }
}
