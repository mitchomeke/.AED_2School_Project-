package dataStructures;

import java.io.Serializable;

/**
 * Advanced Binary Search Tree
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
abstract class AdvancedBSTree <K extends Comparable<K>,V> extends BSTSortedMap<K,V> implements Serializable {
    /**
     * Performs a single left rotation rooted at z node.
     * Node y was a  right  child  of z before the  rotation,
     * then z becomes the left child of y after the rotation.
     * @param z - root of the rotation
     * @pre: z has a right child
     * Time Complexity: O(1)
     */
    protected void rotateLeft( BTNode<Entry<K,V>> z){
        BTNode<Entry<K,V>> rightChild = (BTNode<Entry<K, V>>) z.getRightChild();
        BTNode<Entry<K,V>> rightChildsLeft = (BTNode<Entry<K, V>>) rightChild.getLeftChild();
        z.setRightChild(rightChildsLeft);
        rightChild.setLeftChild(z);

        BTNode<Entry<K,V>> parent = (BTNode<Entry<K, V>>) z.getParent();
        rightChild.setParent(parent);

        if (parent != null){
            if (parent.getLeftChild() == z){
                parent.setLeftChild(rightChild);
            }
            else {
                parent.setRightChild(rightChild);
            }
            rightChild.setLeftChild(z);
            z.setParent(rightChild);
            z.setRightChild(rightChildsLeft);
            if (rightChildsLeft != null){
                rightChildsLeft.setParent(z);
            }
        }
    }

    /**
     * Performs a single right rotation rooted at z node.
     * Node y was a left  child  of z before the  rotation,
     * then z becomes the right child of y after the rotation.
     * @param z - root of the rotation
     * @pre: z has a left child
     * Time Complexity: O(1)
     */
    protected void rotateRight( BTNode<Entry<K,V>> z){
        BTNode<Entry<K,V>> leftChild = (BTNode<Entry<K, V>>) z.getLeftChild();
        BTNode<Entry<K,V>> leftChildsRight = (BTNode<Entry<K, V>>) leftChild.getRightChild();
        z.setLeftChild(leftChildsRight);
        leftChild.setRightChild(z);

        BTNode<Entry<K,V>> parent = (BTNode<Entry<K, V>>) z.getParent();
        if (parent != null){
            leftChild.setParent(parent);
            if (parent.getRightChild() == z){
                parent.setRightChild(leftChild);
            } else {
                parent.setLeftChild(leftChild);
            }
            leftChild.setParent(parent);
            leftChild.setRightChild(z);
            z.setParent(leftChild);
            if (leftChildsRight != null){
                leftChildsRight.setParent(z);
            }
        }
    }

    /**
     * Performs a tri-node restructuring (a single or double rotation rooted at X node).
     * Assumes the nodes are in one of following configurations:
     *
     * @param x - root of the rotation
     * <pre>
     *          z=c       z=c        z=a         z=a
     *          /  \      /  \       /  \        /  \
     *        y=b  t4   y=a  t4    t1  y=c     t1  y=b
     *       /  \      /  \           /  \         /  \
     *     x=a  t3    t1 x=b        x=b  t4       t2 x=c
     *    /  \          /  \       /  \             /  \
     *   t1  t2        t2  t3     t2  t3           t3  t4
     * </pre>
     * @return the new root of the restructured subtree
     * Time Complexity: O(1)
     */
    protected BTNode<Entry<K,V>> restructure (BTNode<Entry<K,V>> x) {
        BTNode<Entry<K,V>> y = (BTNode<Entry<K, V>>) x.getParent();
        BTNode<Entry<K,V>> z = (BTNode<Entry<K, V>>) y.getParent();

        if (z.getLeftChild() == y && y.getLeftChild() == x){
            rotateRight(z);
            return y;
        }
        if (z.getRightChild() == y && y.getRightChild() == x){
            rotateLeft(z);
            return y;
        }
        if (z.getLeftChild() == y && y.getRightChild() == x){
            rotateLeft(y);
            rotateRight(z);
            return x;
        }
        if (z.getRightChild() == y && y.getLeftChild() == x){
            rotateRight(y);
            rotateLeft(z);
            return x;
        }
        return null;
    }
}
