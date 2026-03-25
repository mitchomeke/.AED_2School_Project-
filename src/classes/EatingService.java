package classes;
import dataStructures.DoublyLinkedList;
import dataStructures.TwoWayIterator;

import java.io.Serializable;

public class EatingService extends EatingAndLodging implements Serializable {
    /**
     * THE CONSTRUCTOR OF THE EATING SERVICE.
     * @param latitude - the latitude of the Eating Service.
     * @param longitude - the longitude of the Eating Service.
     * @param price - the price of the Eating Service.
     * @param value - the value of the Eating Service.
     * @param serviceName - the name of the Eating Service.
     * @param serviceType - the Type of the Eating Service.
     */
    public EatingService(long latitude, long longitude, int price, int value, String serviceName, String serviceType){
        super(latitude,longitude,price,value,serviceName,serviceType);
    }
}
