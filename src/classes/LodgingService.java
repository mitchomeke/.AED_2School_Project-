package classes;
import dataStructures.DoublyLinkedList;
import dataStructures.ListInArray;
import dataStructures.TwoWayIterator;

import java.io.Serializable;

public class LodgingService extends EatingAndLodging implements Serializable {

    /**
     * THE CONSTRUCTOR OF THE LEISURE SERVICE.
     * @param latitude - the latitude of the lodging service.
     * @param longitude - the longitude of the lodging service.
     * @param price - the price of the lodging service.
     * @param value - the discount of the lodging service.
     * @param serviceName - the name of the lodging service.
     * @param serviceType - the type of the lodging service.
     */
    public LodgingService(long latitude, long longitude, int price, int value, String serviceName, String serviceType) {
        super(latitude, longitude, price, value, serviceName,serviceType);
    }
    /**
     * Gets the capacity of the lodging service
     * @return value
     */
    public int getCapacity(){
        return value;
    }

    /**
     * Checks if there's space to add a student in the lodging.
     * @return true if allStudents.size() < getCapacity(); false if not.
     */

    public boolean canAddStudent(){
       return students.size() < getCapacity();
    }

}
