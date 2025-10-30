public class Stack<T> {
    private int stackPointer;
    private Object[] theStack = null;

    public Stack(int stackSize) {
        theStack = new Object[stackSize];
        stackPointer = 0;
    }

    public void push(T object) {
        theStack[stackPointer] = object;
        stackPointer++;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (stackPointer == 0) {
            return null;
        } else {
            Object saveReference = theStack[stackPointer - 1];
            theStack[stackPointer - 1] = null;
            stackPointer--;
            return (T) saveReference;
        }
    }

    public void empty() {
        while (stackPointer != 0) {
            pop();
        }
    }
}
