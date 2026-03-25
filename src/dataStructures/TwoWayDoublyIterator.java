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
class TwoWayDoublyIterator<E> extends DoublyIterator<E>
        implements TwoWayIterator<E>, Serializable {

    /**
     * Node with the first element in the iteration.
     */
    private DoublyListNode<E> lastNode;
    /**
     * Node with the previous element in the iteration.
     */
    private DoublyListNode<E> prevToReturn;

    /**
     * DoublyLLIterator constructor
     *
     * @param first - Node with the first element of the iteration
     * @param last  - Node with the last element of the iteration
     */
    public TwoWayDoublyIterator(DoublyListNode<E> first, DoublyListNode<E> last) {
        super(first);
        lastNode = last;
        prevToReturn = last;
    }

    /**
     * Returns true if previous would return an element
     * rather than throwing an exception.
     * @return true iff the iteration has more elements in the reverse direction
     * Time-Complexity: O(1).
     */
    public boolean hasPrevious( ) {
        return prevToReturn != null;
    }


    /**
     * Returns the next element in the iteration.
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     * Time-Complexity: O(1).
     */
    public E next( ) {
        if (super.hasNext()) {
            E element = super.next();
            if (hasPrevious()) {
                prevToReturn = prevToReturn.getNext();
            }
            return element;
        }
        throw new NoSuchElementException();
    }

    /**
     * Returns the previous element in the iteration.
     * @return previous element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     * Time-Complexity: O(1).
     */
    public E previous( ) {
        if (hasPrevious()){
            E previous = prevToReturn.getElement();
            prevToReturn = prevToReturn.getPrevious();
            return previous;
        }
        throw new NoSuchElementException();
    }

    /**
     * Restarts the iteration in the reverse direction.
     * After fullForward, if iteration is not empty,
     * previous will return the last element
     * Time-Complexity: O(1).
     */

    public void fullForward() {
        prevToReturn = lastNode;

    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     * Time-Complexity: O(1).
     */
    public void rewind() {
        super.rewind();
        prevToReturn = lastNode;
    }
}
