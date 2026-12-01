public class Stack {

    private int[] elements;
    private int size;

    public Stack() {
        elements = new int[5];
        size = 0;
    }

    public void push(int value) {

        if (size == elements.length) {
            throw new IllegalStateException("Stack is full");
        }

        elements[size] = value;
        size++;
    }

    public int pop() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        size--;
        return elements[size];
    }

    public int peek() {

        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }

        return elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}