package idusw.dsa.Reo261119;

//29 30  페이지

public interface QueueInterface<E> {
    public void enqueue(E newItem);
    public E dequeue();
    public E front();
    public boolean isEmpty();
    public void dequeueAll();
}
