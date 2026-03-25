package dataStructures;
/**
 * SepChain Hash Table Iterator
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
import dataStructures.exceptions.NoSuchElementException;

import java.io.Serializable;

class SepChainHashTableIterator<K,V> implements Iterator<Map.Entry<K,V>>, Serializable {

    MapSinglyList<K,V>[] table;
    int bucketIndex;
    Iterator<Map.Entry<K,V>> bucketIterator;

    public SepChainHashTableIterator(MapSinglyList<K,V>[] table) {
        this.table = table;
        bucketIndex = -1;
        bucketIterator = null;
        advanceToNonEmptyBucket();
    }

    private void advanceToNonEmptyBucket() {
        bucketIterator = null;
        bucketIndex++;
        while (bucketIndex < table.length) {
            MapSinglyList<K,V> bucket = table[bucketIndex];
            if (bucket != null && !bucket.isEmpty()) {
                bucketIterator = bucket.iterator();
                if (bucketIterator.hasNext()) {
                    return;
                }
            }
            bucketIndex++;
        }
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * @return true iff the iteration has more elements
     */
    public boolean hasNext() {
       return bucketIterator != null && bucketIterator.hasNext();
    }

    /**
     * Returns the next element in the iteration.
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */

    public Map.Entry<K,V> next() {
        if (!hasNext()){
            throw new NoSuchElementException();
        }
        Map.Entry<K,V> curr = bucketIterator.next();
        if (!bucketIterator.hasNext()){
            advanceToNonEmptyBucket();
        }
        return curr;
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     */
    public void rewind() {
        bucketIndex = -1;
        bucketIterator = null;
        advanceToNonEmptyBucket();
    }
}

