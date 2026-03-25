package dataStructures;

import dataStructures.exceptions.EmptyMapException;

import java.io.Serializable;

/**
 * Binary Search Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class BSTSortedMap<K extends Comparable<K>,V> extends BTree<Map.Entry<K,V>> implements SortedMap<K,V>, Serializable {

    /**
     * Constructor
     */
    public BSTSortedMap(){
        super();
    }
    /**
     * Returns the entry with the smallest key in the dictionary.
     * Time Complexity: O(n)
     * @return
     * @throws EmptyMapException
     */
    @Override
    public Entry<K, V> minEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherLeftElement().getElement();
    }

    /**
     * Returns the entry with the largest key in the dictionary.
     * Time Complexity: O(n)
     * @return
     * @throws EmptyMapException
     */
    @Override
    public Entry<K, V> maxEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherRightElement().getElement();
    }


    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     * Time Complexity: O(n)
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    @Override
    public V get(K key) {
        Node<Entry<K,V>> node=getNode((BTNode<Entry<K,V>>)root,key);
        if (node!=null)
            return node.getElement().value();
        return null;
    }

    /**
     * Time Complexity: O(n)
     * @param node
     * @param key
     * @return
     */
    @SuppressWarnings("unchecked")
    protected BTNode<Entry<K,V>> getNode(BTNode<Entry<K,V>> node, K key) {
        if (node == null){
            return null;
        }
        K currentKey = node.getElement().key();
        int cmp = key.compareTo(currentKey);
        if (cmp == 0){
            return node;
        }
        else if (cmp < 0){
            return getNode((BTNode<Entry<K, V>>) node.getLeftChild(),key);
        }
        else {
            return getNode((BTNode<Entry<K, V>>) node.getRightChild(),key);
        }
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     * Time Complexity: O(n)
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with key,
     * or null if the dictionary does not have an entry with that key
     */
    @Override
    public V put(K key, V value){
        Entry<K,V> entry = new Entry<>(key,value);
        if (isEmpty()){
            root = new BTNode<>(entry);
            currentSize++;
            return null;
        }
        return recPut((BTNode<Entry<K,V>>)root,entry);
    }

    /**
     * Time Complexity: O(n)
     * @param node
     * @param entry
     * @return
     */
    private V recPut(BTNode<Entry<K,V>> node, Entry<K,V> entry) {
        int comparison = node.getElement().key().compareTo(entry.key());
        if (comparison == 0){
            V value = node.getElement().value();
            node.setElement(entry);
            return value;
        }
        if (comparison < 0){
            if (node.getRightChild() == null){
                node.setRightChild(new BTNode<>(entry));
                currentSize++;
                return null;
            }
            return recPut((BTNode<Entry<K, V>>) node.getRightChild(),entry);
        }
        else {
            if (node.getLeftChild() == null){
                node.setLeftChild(new BTNode<>(entry));
                currentSize++;
                return null;
            }
            return recPut((BTNode<Entry<K, V>>) node.getLeftChild(),entry);
        }
    }


    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     * Time Complexity: O(n)
     * @param key whose entry is to be removed from the map
     * @return previous value associated with key,
     * or null if the dictionary does not an entry with that key
     */
    @Override
    public V remove(K key) {
        BTNode<Entry<K,V>> node = getNode((BTNode<Entry<K,V>>) root, key);
        if (node == null) return null;
        V value = node.getElement().value();
        root = recRemove((BTNode<Entry<K,V>>) root, key);
        return value;
    }

    /**
     * Time Complexity: O(n)
     * @param node
     * @param key
     * @return
     */
    private BTNode<Entry<K,V>> recRemove(BTNode<Entry<K,V>> node, K key) {
        if (node == null) return null;
        int cmp = key.compareTo(node.getElement().key());

        if (cmp < 0) {
            node.setLeftChild(recRemove((BTNode<Entry<K,V>>) node.getLeftChild(), key));
        } else if (cmp > 0) {
            node.setRightChild(recRemove((BTNode<Entry<K,V>>) node.getRightChild(), key));
        } else {
            // Found node
            if (node.isLeaf()) {
                currentSize--;
                return null;
            } else if (node.getLeftChild() == null) {
                currentSize--;
                return (BTNode<Entry<K,V>>) node.getRightChild();
            } else if (node.getRightChild() == null) {
                currentSize--;
                return (BTNode<Entry<K,V>>) node.getLeftChild();
            } else {
                BTNode<Entry<K,V>> successor = getMin((BTNode<Entry<K,V>>) node.getRightChild());
                node.setElement(successor.getElement());
                node.setRightChild(recRemove((BTNode<Entry<K,V>>) node.getRightChild(),
                        successor.getElement().key()));
            }
        }
        return node;
    }

    /**
     * Time Complexity: O(n)
     * @param node
     * @return
     */
    private BTNode<Entry<K,V>> getMin(BTNode<Entry<K,V>> node) {
        while (node.getLeftChild() != null) {
            node = (BTNode<Entry<K,V>>) node.getLeftChild();
        }
        return node;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator<>((BTNode<Entry<K,V>>) root);
    }

    /**
     * Returns an iterator of the values in the dictionary.
     *
     * @return iterator of the values in the dictionary
     */
    @Override
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<V> values() {
        return new ValuesIterator(iterator());
    }

    /**
     * Returns an iterator of the keys in the dictionary.
     *
     * @return iterator of the keys in the dictionary
     */
    @Override
@SuppressWarnings({"unchecked","rawtypes"})
    public Iterator<K> keys() {
        return new KeysIterator(iterator());
    }
}
