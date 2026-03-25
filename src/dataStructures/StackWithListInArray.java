package dataStructures;

import dataStructures.exceptions.*;

import java.io.Serializable;

/**
 * Stack in Array
 *
 * @author AED team
 * @version 1.0
 *
 * @param <E> Generic Element
 */
public class StackWithListInArray<E> implements Stack<E>, Serializable {

    // Default capacity of the stack.
    static final int DEFAULT_CAPACITY = 1000;
    // Top of the empty stack.
    static final int EMPTY = -1;

    // Memory of the stack: a list in array.
    private List<E> array;
    // capacity
    private int capacity;

    public StackWithListInArray( int capacity ) {
        array =  new ListInArray<E>(capacity);
	this.capacity=capacity;
    }

    public StackWithListInArray( ) {
        this(DEFAULT_CAPACITY);
    }
    /**
     * Returns true iff the stack contains no
     * elements.
     * Time Complexity: O(1)
     * @return true iff the stack contains no
     * elements, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    /**
     * Returns the number of elements in the stack.
     * Time Complexity: O(1)
     * @return number of elements in the stack
     */
    @Override
    public int size() {
	return array.size();
    }

    /**
     * Returns the element at the top of the stack.
     * Requires
     * Time Complexity: O(1)
     * @return element at top of stack
     * @throws EmptyStackException when size = 0
     */
    @Override
    public E top() {
        if (isEmpty()){
            throw new EmptyStackException();
        }
        else {
            return array.getLast();
        }
    }

    /**
     * Inserts the specified <code>element</code> onto
     * the top of the stack.
     * Time Complexity: O(1)
     * @param element element to be inserted onto the stack
     * @throws FullStackException when size = capacity
     */
    @Override
    public void push(E element) {
        array.addLast(element);
        capacity++;
    }

    
    /**
     * Removes and returns the element at the top of the
     * stack.
     * Time Complexity: O(1)
     * @return element removed from top of stack
     * @throws EmptyStackException when size = 0
     */
    @Override
    public E pop() {
        E element = array.getLast();
        capacity--;
        return element;
    }
}
