package dataStructures;

import java.io.Serializable;

/**
 * AVL Tree Node
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class AVLNode<E> extends BTNode<E> implements Serializable {
    // Height of the node
    protected int height;

    public AVLNode(E elem) {
        super(elem);
        height=0;
    }

    public AVLNode( E element, AVLNode<E> parent, AVLNode<E> left, AVLNode<E> right ){
        super(element,parent,left,right);
    }
    public AVLNode( E element, AVLNode<E> parent){
        super(element, parent,null, null);
        height= 0;
    }

    private int height(AVLNode<E> no) {
        if (no==null)	return -1;
        return no.getHeight();
    }
    public int getHeight() {
        return height;
    }

    /**
     * Update the left child and height
     * @param node
     * Time Complexity: O(1)
     */
    public void setLeftChild(AVLNode<E> node) {
        super.setLeftChild(node);
        if (node != null){
            node.setParent(this);
        }
        updateHeight();
    }

    /**
     * Time Complexity: 0(1)
     */

    public void updateHeight() {
        int leftHeight;
        int rightHeight;
        if (getLeftChild() == null){
            leftHeight = -1;
        }
        else {
            AVLNode<E> leftChild = (AVLNode<E>) getLeftChild();
            leftHeight = leftChild.height;
        }
        if (getRightChild() == null){
            rightHeight = -1;
        }
        else {
            AVLNode<E> rightChild = (AVLNode<E>) getRightChild();
            rightHeight = rightChild.height;
        }
        height = 1 + Math.max(leftHeight,rightHeight);
    }

    /**
     * Update the right child and height
     * @param node
     * Time Complexity: O(1)
     */
    public void setRightChild(AVLNode<E> node) {
        super.setRightChild(node);
        if (node != null){
            node.setParent(this);
        }
        updateHeight();
    }

    /**
     * Time Complexity: O(1)
     * @return
     */
    public boolean isBalanced(){
        int leftHeight;
        int rightHeight;
        if (getLeftChild() == null){
            leftHeight = -1;
        }
        else {
            AVLNode<E> leftChild = (AVLNode<E>) getLeftChild();
            leftHeight = leftChild.height;
        }
        if (getRightChild() == null){
            rightHeight = -1;
        }
        else {
            AVLNode<E> rightChild = (AVLNode<E>) getRightChild();
            rightHeight = rightChild.height;
        }
        return Math.abs(leftHeight - rightHeight) <= 1;
    }

    /**
     * Time Complexity: O(1)
     * @return
     */
    public AVLNode<E> HighestSubChild(){
        if (getLeftChild() != null && getRightChild() != null){
            AVLNode<E> rightChild = (AVLNode<E>) getRightChild();
            AVLNode<E> leftChild = (AVLNode<E>) getLeftChild();
            if (rightChild.height > leftChild.height){
                return rightChild;
            }
            else return leftChild;
        }
        else if (getRightChild() != null){
            return (AVLNode<E>) getRightChild();
        }
        else if (getLeftChild() != null){
            return (AVLNode<E>) getLeftChild();
        }
        return null;
    }

    /**
     * Time Complexity: O(n)
     * @return
     */
    AVLNode<E> furtherLeftElement() {
        AVLNode<E> node = this;
        while (node.getLeftChild() != null){
            node = (AVLNode<E>) node.getLeftChild();
        }
        return node;
    }
    /**
     * Time Complexity: O(n)
     * @return
     */
    AVLNode<E> furtherRightElement() {
        AVLNode<E> node = this;
        while (node.getRightChild() != null){
            node = (AVLNode<E>) node.getRightChild();
        }
        return node;
    }



}
