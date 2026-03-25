package dataStructures;

import java.io.Serializable;

/**
 * SepChain Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class SepChainHashTable<K,V> extends HashTable<K,V> implements Serializable {

    //Load factors
    static final float IDEAL_LOAD_FACTOR = 0.75f;
    static final float MAX_LOAD_FACTOR = 0.9f;

    // The array of Map with singly linked list.
    private MapSinglyList<K,V>[] table;

    @SuppressWarnings("unchecked")
    public SepChainHashTable() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public SepChainHashTable(int capacity) {
        super(capacity);
        int arraySize = nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        table = (MapSinglyList<K,V>[]) new MapSinglyList[arraySize];
        for (int i = 0; i < arraySize; i++) {
            table[i] = null;
        }

        maxSize = (int) (arraySize * MAX_LOAD_FACTOR);

    }

    // Returns the hash value of the specified key.

    /**
     * Time Complexity: O(1)
     * @param key
     * @return
     */
    protected int hash(K key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     * Time Complexity: O(n)
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    public V get(K key) {
        int index = hash(key);
        MapSinglyList<K, V> list = table[index];
        if (list != null) {
            return list.get(key);
        } else {
            return null;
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
    public V put(K key, V value) {
        if (isFull()){
            rehash();
        }
        int index = hash(key);
        MapSinglyList<K,V> list = table[index];
        if (list != null){
            Iterator<K> keysIterator = list.keys();
            while (keysIterator.hasNext()){
                K keys = keysIterator.next();
                if (keys.equals(key)){
                    V oldValue = list.get(key);
                    list.put(key,value);
                    return oldValue;
                }
            }
        } else {
            list = new MapSinglyList<>();
            table[index] = list;
        }
        list.put(key,value);
        currentSize++;
        return null;
}
     @SuppressWarnings("unchecked")
     /**
      * Time Complexity: O(n)
      */
    private void rehash() {
        int arraySize = nextPrime((int) ((table.length * 2)/IDEAL_LOAD_FACTOR));
        MapSinglyList<K,V>[] oldTable = table;
        table = (MapSinglyList<K, V>[]) new MapSinglyList[arraySize];
        currentSize = 0;

        for (MapSinglyList<K,V> list : oldTable){
            if (list!= null){
                Iterator<Map.Entry<K,V>> it = list.iterator();
                while (it.hasNext()){
                    Map.Entry<K,V> entry = it.next();
                    put(entry.key(),entry.value());
                }
            }
        }
        maxSize = (int) (arraySize * MAX_LOAD_FACTOR);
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
    public V remove(K key) {
        int index = hash(key);
        MapSinglyList<K,V> list = table[index];
        if (list != null){
            V removed = list.remove(key);
            if (removed != null){
                currentSize--;
            }
            return removed;
            }
        else {
            return null;
        }
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    public Iterator<Entry<K, V>> iterator() {
        return new SepChainHashTableIterator<>(table);
    }


}
