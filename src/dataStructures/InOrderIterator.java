package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

import java.io.Serializable;

/**
 * In-order Binary Tree iterator
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
public class InOrderIterator<E> implements Iterator<E>, Serializable {

    /**
     * Node with the current element
     */
    private BTNode<E> next;

    /**
     * Root Node
     */
    private BTNode<E> root;

    /**
     *
     * @param root
     */
    public InOrderIterator(BTNode<E> root) {
        this.root=root;
        rewind();
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     * Time Complexity: O(1)
     * @return true iff the iteration has more elements
     */
    @Override
    public boolean hasNext() {
        return next!=null;
    }

    /**
     * Returns the next element in the iteration.
     * Time Complexity: O(log n)
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    @Override
    public E next() {
        if (!hasNext())
            throw new NoSuchElementException();
        E elem=next.getElement();
        advance();
        return elem;
    }

    /**
     * Time Complexity: O(log n)
     */

    private void advance() {
        if (next == null) return;

        // Case: has right subtree → go to its leftmost node
        if (next.getRightChild() != null) {
            BTNode<E> node = (BTNode<E>) next.getRightChild();
            while (node.getLeftChild() != null) {
                node = (BTNode<E>) node.getLeftChild();
            }
            next = node;
        }
        // Case: no right subtree → go up until we come from a left child
        else {
            BTNode<E> parent = (BTNode<E>) next.getParent();
            BTNode<E> child = next;
            while (parent != null && child == parent.getRightChild()) {
                child = parent;
                parent = (BTNode<E>) parent.getParent();
            }
            next = parent;
        }
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     * Time Complexity: O(log n)
     */
    public void rewind() {
        if (root == null) {
            next = null;
        } else {
            BTNode<E> node = root;
            while (node.getLeftChild() != null) {
                node = (BTNode<E>) node.getLeftChild();
            }
            next = node;
        }
    }

    }
