package idusw.dsa.Reo261204_exam_ex;

public class Node<E> { // E : String, Integer, .... item은 원소 값
    public E item;
    public Node<E> next; // 다음 참조, 링크
    public Node(E newItem) {
        item = newItem;
        next = null;
    }
    public Node(E newItem, Node<E> nextNode) {
        item = newItem;
        next = nextNode;
    }
}

