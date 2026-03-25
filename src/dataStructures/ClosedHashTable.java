package dataStructures;

import java.io.Serializable;

/**
 * Closed Hash Table
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class ClosedHashTable<K,V> extends HashTable<K,V> implements Serializable {

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.5f;
    static final float MAX_LOAD_FACTOR =0.8f;
    static final int NOT_FOUND=-1;

    // removed cell
    static final Entry<?,?> REMOVED_CELL = new Entry<>(null,null);

    // The array of entries.
    private Entry<K,V>[] table;

    /**
     * Constructors
     */

    public ClosedHashTable( ){
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ClosedHashTable( int capacity ){
        super(capacity);
        int arraySize = HashTable.nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        // Compiler gives a warning.
        table = (Entry<K,V>[]) new Entry[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            table[i] = null;
        maxSize = (int)(arraySize * MAX_LOAD_FACTOR);
    }

    //Methods for handling collisions.
    // Returns the hash value of the specified key.

    /**
     * Time Complexity: O(1)
     * @param key
     * @param i
     * @return
     */
    int hash( K key, int i ){
        return Math.abs( key.hashCode() + i) % table.length;
    }
    /**
     * Linear Proving
     * @param key to search
     * Time Complexity: O(n)
     * @return the index of the table, where is the entry with the specified key, or null
     */
    int searchLinearProving(K key) {
        for (int i = 0; i < table.length;i++){
            int index = hash(key,i);
            Entry<K,V> element = table[index];
            if (element == null){
                return NOT_FOUND;
            }
            if (element != REMOVED_CELL && element.key().equals(key)){
                return index;
            }
        }
        return NOT_FOUND; 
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
        int index = searchLinearProving(key);
        if (index == NOT_FOUND){
            return null;
        }
        return table[index].value();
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
    public V put(K key, V value) {
        if (isFull()){
            rehash();
        }
        for (int i = 0; i < table.length;i++){
            int index = hash(key,i);
            Entry<K,V> element = table[index];
            if (element == REMOVED_CELL || element == null){
                table[index] = new Entry<>(key,value);
                return null;
            }
            if (element.key().equals(key)){
                V old = element.value();
                table[index] = new Entry<>(key,value);
                return old;
            }
        }
        return null;
    }

    /**
     * Time Complexity: O(n)
     */
    @SuppressWarnings("unchecked")
     private void rehash(){
         int arraySize = nextPrime((int) ((table.length * 2)/IDEAL_LOAD_FACTOR));
         Entry<K,V>[] oldTable = table;

         table = (Entry<K, V>[]) new Entry[arraySize];
         currentSize = 0;

         for (Entry<K,V> list : oldTable){
             if (list != null && list != REMOVED_CELL){
                 put(list.key(), list.value());
             }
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
    @SuppressWarnings("unchecked")
    public V remove(K key) {
        for (int i = 0; i < table.length;i++){
            int index = hash(key,i);
            Entry<K,V> element = table[index];
            if (element == null){
                return null;
            }
            if (element == REMOVED_CELL){
                continue;
            }
            if (element.key().equals(key)){
                V old = element.value();
                table[index] = (Entry<K, V>) REMOVED_CELL;
                return old;
            }

        }
        return null;
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * @return iterator of the entries in the dictionary
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
         return new FilterIterator<>(new ArrayIterator<>(table,table.length-1),m -> m != null && m != REMOVED_CELL);
    }

}
