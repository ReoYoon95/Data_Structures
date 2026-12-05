package idusw.dsa.Reo261204_exam_ex;

public class ArrayStack<E> implements StackInterface<E> {
    private E[] stack;
    private int topIndex;
    private static final int DEFAULT_CAPACITY = 64;

    public ArrayStack(int n) {  // 생성자 1
        stack = (E[]) new Object[n];
        topIndex = -1;
    }
    public ArrayStack() { // 생성자 2
        stack = (E[]) new Object[DEFAULT_CAPACITY];
        topIndex = -1;
    }

    @Override
    public void push(E newItem) {
        if (isFull()) { /*에러 처리*/ }
        else stack[++topIndex] = newItem;

    }

    @Override
    public E pop() {
        if (isEmpty()) {
            return null;/*에러 처리*/
        } else
            return stack[topIndex--];
    }

    @Override
    public E top() {
        if (isEmpty()) {
            return null;
        /*에러 처리*/ }
        else
            return stack[topIndex];
    }

    @Override
    public boolean isEmpty() {
        return (topIndex < 0);
    }

    @Override
    public void popAll() {
        stack = (E[]) new Object[stack.length];
        topIndex = -1;

    }

    private boolean isFull() {
        return (topIndex == stack.length-1);
    }

}
