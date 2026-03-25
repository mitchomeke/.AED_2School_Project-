package dataStructures;

import dataStructures.exceptions.*;

import java.io.Serializable;

public class QueueInList<E> implements Queue<E>, Serializable {

    // Memory of the queue: a list.
    private SinglyLinkedList<E> list;

    public QueueInList( ){
        list = new SinglyLinkedList<E>();
    }

    /**
     * Returns true iff the queue contains no elements.
     * Time Complexity: O(1)
     * @return
     */
    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns the number of elements in the queue.
     * Time Complexity: O(1)
     * @return
     */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Inserts the specified element at the rear of the queue.
     * Time Complexity: O(1)
     * @param element
     */
    @Override
    public void enqueue(E element) {
        list.addLast(element);
    }

    /**
     * Removes and returns the element at the front of the queue.
     * Time Complexity: O(1)
     * @return
     * @throws EmptyQueueException
     */
    @Override
    public E dequeue() {
        if (isEmpty()){
            throw new EmptyQueueException();
        }
        return list.removeFirst();
    }
    /**
     * Returns the element at the front of the queue.
     * Time Complexity: O(1)
     * @return
     * @throws EmptyQueueException
     */
    @Override
    public E peek() {
        if (this.isEmpty()){
            throw new EmptyQueueException();
        }
        else {
            return list.getFirst();
        }
    }
}
