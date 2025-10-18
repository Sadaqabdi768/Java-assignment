
// # Name: Sadak Abdi Ali
// # ID:  c1230159



import java.util.Arrays;
import java.util.EmptyStackException;

class StringStack {
    private static final int DEFAULT_SIZE = 2;
    private int top;
    private String[] stack;

    public StringStack() {
        this(DEFAULT_SIZE);
    }

    public StringStack(int initialSize) {
        top = 0;
        stack = new String[initialSize];
    }

    public int size() {
        return top;
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public void push(String value) {
        if (size() == stack.length) expand();
        stack[top++] = value;
    }

    public String pop() {
        if (isEmpty()) throw new EmptyStackException();
        String removed = stack[--top];
        stack[top] = null;
        return removed;
    }

    public String peek() {
        if (isEmpty()) throw new EmptyStackException();
        return stack[top - 1];
    }

    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        System.out.println("Stack elements ku jiro waa:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i]);
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        StringStack stack = new StringStack();

        stack.push("Moos");
        stack.push("Cambo");
        stack.push("Liin");

        stack.display();

        System.out.println("Popped: " + stack.pop());
        System.out.println("Top element waa: " + stack.peek());
        System.out.println("Size ku waa : " + stack.size());
    }
}
