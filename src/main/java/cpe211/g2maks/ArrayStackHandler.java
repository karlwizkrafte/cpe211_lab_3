package cpe211.g2maks;

/*
 * Some of the stack operations were adapted from:
 *   Laboratory Exercise 3, pp. 12–13.
 */

public class ArrayStackHandler {
    private String[] stack;
    private int top;
    private final int maxSize;

    public ArrayStackHandler(int size) {
        this.maxSize = size;
        this.stack = new String[maxSize];
        this.top = -1; // -1 ilhanan if walay stack
    }
    
    public boolean push(String item) {
        if (isFull()) {
            return false; // Stack overflow
        }
        stack[++top] = item;
        return true;
    }
    
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String item = stack[top];
        stack[top--] = null;
        return item;
    }
    
    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return stack[top];
    }
    
    public boolean isEmpty() {
        return top == -1;
    }
    
    public boolean isFull() {
        return top == maxSize - 1;
    }

    public int size() {
        return top + 1;
    }
    
    public int getMaxSize() {
        return maxSize;
    }
    
    public String[] getStackContents() {
        String[] contents = new String[size()];
        for (int i = 0; i < size(); i++) {
            contents[i] = stack[i];
        }
        return contents;
    }
    
    public void clear() {
        for (int i = 0; i <= top; i++) {
            stack[i] = null;
        }
        top = -1;
    }
    
    @Override
    public String toString() {
        if (isEmpty()) {
            return "Stack is empty";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Stack contents (bottom to top): [");
        for (int i = 0; i <= top; i++) {
            sb.append(stack[i]);
            if (i < top) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}