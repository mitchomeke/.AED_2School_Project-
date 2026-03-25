package dataStructures;

import java.io.Serializable;

/**
 * AVL Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLSortedMap <K extends Comparable<K>,V> extends AdvancedBSTree<K,V> implements Serializable {
    /**
     *
     * @param key
     * @param value
     * Time Complexity: O(log n)
     * @return
     */
    public V put(K key, V value) {
        Entry<K,V> entry = new Entry<>(key, value);
        if (isEmpty()) {
            root = new AVLNode<>(entry);
            currentSize++;
            return null;
        }
        return recPut((AVLNode<Entry<K,V>>) root, entry);
    }

    /**
     * Time Complexity: O(log n)
     * @param node
     * @param entry
     * @return
     */
    private V recPut(AVLNode<Entry<K,V>> node, Entry<K,V> entry){
        int comparison = node.getElement().key().compareTo(entry.key());
        if (comparison == 0) {
            V oldValue = node.getElement().value();
            node.setElement(entry);
            return oldValue;
        }
        if (comparison < 0) {
            if (node.getRightChild() == null) {
                AVLNode<Entry<K,V>> AddedNode = new AVLNode<>(entry);
                node.setRightChild(AddedNode);
                currentSize++;
                rebalance(AddedNode);
                return null;
            }
            return recPut((AVLNode<Entry<K,V>>) node.getRightChild(), entry);
        } else {
            if (node.getLeftChild() == null) {
                AVLNode<Entry<K,V>> AddedNode = new AVLNode<>(entry);
                node.setLeftChild(AddedNode);
                currentSize++;
                rebalance(AddedNode);
                return null;
            }
            return recPut((AVLNode<Entry<K,V>>) node.getLeftChild(), entry);
        }
    }

    /**
     * Time Complexity: O(log n)
     * @param addedNode
     */

    private void rebalance(AVLNode<Entry<K,V>> addedNode) {
        if (addedNode != null){
            addedNode.updateHeight();
        }
        AVLNode<Entry<K,V>> parent = (AVLNode<Entry<K, V>>) addedNode.getParent();
        AVLNode<Entry<K,V>> y;
        AVLNode<Entry<K,V>> x;
        while (parent != null && parent.isBalanced()){
            parent = (AVLNode<Entry<K, V>>) parent.getParent();
            if (parent != null){
                parent.updateHeight();
            }
        }
        if (parent != null){
            y = parent.HighestSubChild();
            x = y.HighestSubChild();
           AVLNode<Entry<K,V>> newRoot = (AVLNode<Entry<K, V>>) restructure(x);
           if (newRoot.getLeftChild() != null){
               ((AVLNode<Entry<K,V>>) newRoot.getLeftChild()).updateHeight();
           }
           if (newRoot.getRightChild() != null){
               ((AVLNode<Entry<K,V>>) newRoot.getRightChild()).updateHeight();
           }
           newRoot.updateHeight();
           if (newRoot.getParent() == null){
               root = newRoot;
           }
        }
    }

    /**
     * Time Complexity: O(log n)
     * @param node
     * @param key
     * @return
     */
    private AVLNode<Entry<K,V>> getNode(AVLNode<Entry<K,V>> node, K key) {
        if (node == null) return null;
        K currentKey = node.getElement().key();
        int cmp = key.compareTo(currentKey);
        if (cmp == 0) {
            return node;
        } else if (cmp < 0) {
            return getNode((AVLNode<Entry<K,V>>) node.getLeftChild(), key);
        } else {
            return getNode((AVLNode<Entry<K,V>>) node.getRightChild(), key);
        }
    }

    /**
     *
     * @param key whose entry is to be removed from the map
     * @return
     * Time Complexity: O(log n)
     */
    public V remove(K key) {
        AVLNode<Entry<K,V>> node = getNode((AVLNode<Entry<K,V>>) root, key);
        if (node == null) return null;
        V value = node.getElement().value();
        root = recRemove((AVLNode<Entry<K,V>>) root, key);
        return value;
    }

    /**
     * Time Complexity: O(log n)
     * @param node
     * @param key
     * @return
     */

    private AVLNode<Entry<K,V>> recRemove(AVLNode<Entry<K,V>> node, K key) {
        if (node == null) return null;
        int cmp = key.compareTo(node.getElement().key());

        if (cmp < 0) {
            AVLNode<Entry<K,V>> newLeft = recRemove((AVLNode<Entry<K,V>>) node.getLeftChild(), key);
            node.setLeftChild(newLeft);
            if (newLeft != null){
                newLeft.setParent(node);
            }
        } else if (cmp > 0) {
            AVLNode<Entry<K,V>> newRight = recRemove((AVLNode<Entry<K,V>>) node.getRightChild(), key);
            node.setRightChild(newRight);
            if (newRight != null){
                newRight.setParent(node);
            }
        } else {
            // Found node
            if (node.isLeaf()) {
                currentSize--;
                return null;
            } else if (node.getLeftChild() == null) {
                currentSize--;
                AVLNode<Entry<K,V>> child = (AVLNode<Entry<K, V>>) node.getRightChild();
                child.setParent(node.getParent());
                return child;
            } else if (node.getRightChild() == null) {
                currentSize--;
                AVLNode<Entry<K,V>> child = (AVLNode<Entry<K, V>>) node.getLeftChild();
                child.setParent(node.getParent());
                return child;
            } else {
                AVLNode<Entry<K,V>> successor = getMin((AVLNode<Entry<K,V>>) node.getRightChild());
                node.setElement(successor.getElement());
                AVLNode<Entry<K,V>> newRight = recRemove((AVLNode<Entry<K,V>>) node.getRightChild(),
                        successor.getElement().key());
                node.setRightChild(newRight);
                if (newRight != null){
                    newRight.setParent(node);
                }
            }
        }
        node.updateHeight();
        if (!node.isBalanced()){
            return (AVLNode<Entry<K, V>>) restructure(node.HighestSubChild().HighestSubChild());
        }
        return node;
    }

    /**
     * Time Complexity: O(log n)
     * @param node
     * @return
     */
    private AVLNode<Entry<K,V>> getMin(AVLNode<Entry<K,V>> node) {
        while (node.getLeftChild() != null) {
            node = (AVLNode<Entry<K,V>>) node.getLeftChild();
        }
        return node;
    }

}
