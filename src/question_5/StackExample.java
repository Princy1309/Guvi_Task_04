package question_5;

import java.util.Scanner;
import java.util.Stack;

public class StackExample {
    private Stack<Integer> stack = new Stack<>();

    public void pushElement(int element) {
        stack.push(element);
        System.out.println(element + " pushed to stack.");
    }

    public void popElement() {
        if (!stack.isEmpty()) {
            System.out.println(stack.pop() + " popped from stack.");
        } else {
            System.out.println("Stack is empty.");
        }
    }

    public void checkEmpty() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack is not empty.");
        }
    }

    public static void main(String[] args) {
        StackExample se = new StackExample();
        Scanner sc = new Scanner(System.in);

        se.pushElement(10);
        se.pushElement(20);
        se.checkEmpty();
        se.popElement();
        se.popElement();
        se.checkEmpty();

        sc.close();
    }
}

