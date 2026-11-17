package idusw.dsa.Reo261112;

public class LinkedStack <E> implements StackInterface<E>{
    private Node<E> topNode;

    public LinkedStack() {
        topNode = null;
    }

    public void push(E newItem){
        topNode = new Node<>(newItem, topNode);

    }

    public E pop(){
        if (topNode == null) {
            return null;
        } else {
            E item = topNode.data;
            topNode = topNode.next;
            return item;
        }
    }

    public E top(){
        if (topNode == null) {
            return null;
        } else {
            return topNode.data;
        }
    }

    public boolean isEmpty(){
        return topNode == null;
    }

    public void popAll() {
        topNode = null;
    }
}
