import java.util.Stack;

public class SortStackRecursion {

    public static void sort(Stack<Integer> stack) {
        if (stack.isEmpty()) return;
        int top = stack.pop();
        sort(stack);
        insertSorted(stack, top);
    }

    private static void insertSorted(Stack<Integer> stack, int x) {
        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);
            return;
        }
        int temp = stack.pop();
        insertSorted(stack, x);
        stack.push(temp);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        int[] data = {34, 3, 31, 98, 92, 23};
        for (int v : data) stack.push(v);

        System.out.println("Before: " + stack);
        sort(stack);
        System.out.println("After (bottom -> top, ascending): " + stack);
    }
}