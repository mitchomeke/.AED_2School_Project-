package dataStructures;

import java.io.Serializable;

/**
 * Binary Tree Node
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class BTNode<E> implements Node<E>, Serializable {
    // Element stored in the node.
    private E element;

    // (Pointer to) the father.
    private Node<E> parent;

    // (Pointer to) the left child.
    private Node<E> leftChild;

    // (Pointer to) the right child.
    private Node<E> rightChild;

    /**
     * Constructor
     * @param elem
     */
    BTNode(E elem){
        this(elem,null,null,null);
    }

    /**
     * Constructor
     * @param elem
     * @param parent
     */
    BTNode(E elem, BTNode<E> parent) {
        this(elem,parent,null,null);
    }
    /**
     * Constructor
     * @param elem
     * @param parent
     * @param leftChild
     * @param rightChild
     */
    BTNode(E elem, BTNode<E> parent, BTNode<E> leftChild, BTNode<E> rightChild){
        this.element = elem;
        this.parent = parent;
        this.leftChild = leftChild;
        this.rightChild = rightChild;

        if (leftChild != null) leftChild.setParent(this);
        if (rightChild != null) rightChild.setParent(this);
    }

    /**
     *  Returns the element of the node
     * @return
     */
    public E getElement() {
        return element;
    }
    /**
     * Returns the left son of node
     * @return
     */
    public Node<E> getLeftChild(){
        return leftChild;
    }
    /**
     * Returns the right son of node
     * @return
     */
    public Node<E> getRightChild(){
        return rightChild;
    }
    /**
     * Returns the parent of node
     * @return
     */
    public Node<E> getParent(){
        return parent;
    }

    /**
     * Returns true if node n does not have any children.
     * @return
     */
    boolean isLeaf() {
        return getLeftChild()== null && getRightChild()==null;
    }

    /**
     * Update the element
     * @param elem
     */
    public void setElement(E elem) {
        element=elem;
    }

    /**
     * Update the left child
     * @param node
     */
    public void setLeftChild(BTNode<E> node) {
        leftChild = node;
        if (node != null) {
            node.setParent(this);
        }
    }

    public void setRightChild(BTNode<E> node) {
        rightChild = node;
        if (node != null) {
            node.setParent(this);
        }
    }

    /**
     * Update the parent
     * @param node
     */
    public void setParent(Node<E> node) {
        parent=node;
    }

    /**
     * Returns true if is the root
     */
    boolean isRoot() {
        return getParent()==null;
    }

    /**
     * Returns the height of the subtree rooted at this node.
     * Time Complexity: O(n)
     */

    @SuppressWarnings("unchecked")
    public int getHeight() {
        return height(this);
    }

    private int height(BTNode<E> node) {
        if (node == null) return -1;
        if (node.isLeaf()) return 0;

        return 1 + Math.max(height((BTNode<E>) node.getLeftChild()), height((BTNode<E>) node.getRightChild()));
    }

    /**
     * Time Complexity: O(n)
     * @return
     */
    BTNode<E> furtherLeftElement() {
        BTNode<E> node = this;
        while (node.getLeftChild() != null) {
            node = (BTNode<E>) node.getLeftChild();
        }
        return node;
    }

    /**
     * Time Complexity: O(n)
     * @return
     */

    BTNode<E> furtherRightElement() {
        BTNode<E> node = this;
        while (node.getRightChild() != null) {
            node = (BTNode<E>) node.getRightChild();
        }
        return node;
    }


    //new methods: Left as an exercise.
}
