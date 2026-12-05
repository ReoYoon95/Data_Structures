package idusw.dsa.Reo261204_exam_ex;

public class LinkedStack<E> implements StackInterface<E> {
    private Node<E> topNode;
    public LinkedStack() {  // 생성자
        topNode = null;
    }
    public void push(E newItem) {
        topNode = new Node<>(newItem, topNode);
    }
    public E pop() {
        if (isEmpty()) { return null;/*에러 처리*/ }
        else {
            Node<E> temp = topNode;
            topNode = topNode.next;
            return temp.item;
        }
    }
    public E top() {
        if (isEmpty()) { return null;/*에러 처리*/ }
        else return topNode.item;
    }
    public boolean isEmpty() {
        return (topNode == null);
    }
    public void popAll() {
        topNode = null;
    }
}
