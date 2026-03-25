package dataStructures;
import dataStructures.exceptions.NoSuchElementException;

import java.io.Serializable;

/**
 * Implementation of Two Way Iterator for DLList 
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */
class DoublyIterator<E> implements Iterator<E>, Serializable {
    /**
     * Node with the first element in the iteration.
     */
    private final DoublyListNode<E> firstNode;

    /**
     * Node with the next element in the iteration.
     */
    DoublyListNode<E> nextToReturn;


    /**
     * DoublyIterator constructor
     *
     * @param first - Node with the first element of the iteration
     */
    public DoublyIterator(DoublyListNode<E> first) {
        firstNode = first;
        nextToReturn = firstNode;
    }
    /**
     * Returns the next element in the iteration.
     * Time-Complexity: O(1).
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    public E next(){
        if (hasNext()){
            DoublyListNode<E> current = nextToReturn;
            nextToReturn = current.getNext();
            return current.getElement();
        }
        else {
            throw new NoSuchElementException();
        }
    }
    /**
     * Time-Complexity: O(1).
     * Restart the iterator
     */
    public void rewind() {
        nextToReturn = firstNode;
    }
    /**
     * Time-Complexity: O(1).
     * Returns true if next would return an element
     * rather than throwing an exception.
     * @return true iff the iteration has more elements
     */
    public boolean hasNext( ) {
        return nextToReturn != null;
    }


}
