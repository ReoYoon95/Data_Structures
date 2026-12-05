package idusw.dsa.Reo261204_exam_ex;

public class LinkedQueue<E> implements QueueInterface<E> {
    private Node<E> tail;
    public LinkedQueue() {
        tail = null;
    }
    public void enqueue(E newItem) {
        Node<E> newNode = new Node<>(newItem);
        if (isEmpty()) {
            newNode.next = newNode;
            tail = newNode;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }

    }
    public E dequeue() {
        if (isEmpty()) { return null; /* 에러 처리 */ }
        else {
            E tmp = tail.next.item;
            if (tail.next == tail) { // 원소가 하나뿐
                tail = null;
            } else { // 2개 이상의 원소
                tail.next = tail.next.next;
            }
            return tmp;
        }
    }
    public E front() {
        if (isEmpty()) { return null;/* 에러 처리 */ }
        else return tail.next.item;  // tail.next: front
    }
    public boolean isEmpty() {
        return (tail == null);
    }
    public void dequeueAll() {
        tail = null;
    }
} // End LinkedQueue<>

