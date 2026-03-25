package dataStructures;

import java.io.Serializable;

/**
 * Array Iterator
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */
public class ArrayIterator<E> implements Iterator<E>, Serializable {

    /** The array containing the elements to iterate over. */
    private E[] elems;

    /** The total number of valid elements in the array. */
    private int counter;

    /** The index of the current element being accessed. */
    private int current;

    /**
     * Constructs an ArrayIterator for the given array and element count.
     *
     * @param elems   the array of elements to iterate over
     * @param counter the number of valid elements in the array
     *
     * Time Complexity: O(1)
     */
    public ArrayIterator(E[] elems, int counter) {
        this.elems = elems;
        this.counter = counter;
        rewind();
    }

    /**
     * Resets the iterator to the beginning of the array.
     * Time Complexity: O(1)
     */
    @Override
    public void rewind() {
        current = 0;
    }

    /**
     * Checks whether there are more elements to iterate over.
     *
     * @return  true if there are remaining elements, false otherwise
     *
     * Time Complexity:O(1)
     */
    @Override
    public boolean hasNext() {
        return current < counter;
    }

    /**
     * Returns the next element in the iteration and advances the cursor.
     *
     * @return the next element in the array
     * @throws java.util.NoSuchElementException if no more elements exist
     *
     * Time Complexity: O(1)
     */
    @Override
    public E next() {
        return elems[current++];
    }

}
