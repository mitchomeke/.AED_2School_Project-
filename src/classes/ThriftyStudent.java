package classes;
import dataStructures.BSTSortedMap;
import dataStructures.Iterator;
import dataStructures.ListInArray;
import dataStructures.SepChainHashTable;

import java.io.Serializable;

public class ThriftyStudent extends AbstractStudent implements Serializable {
    private final SepChainHashTable<String, BSTSortedMap<Integer,ServicesInterface>> servicesWithPrice;
    /**
     * INSTANCE VARIABLE
     *
     */
    /**
     * THE CONSTRUCTOR OF THE OUTGOING STUDENT
     * @param studentName - the name of the thrifty student.
     * @param country - the country of the thrifty student.
     * @param lodgingLocation - the lodging location of the thrifty student.
     */
    public ThriftyStudent(String studentName, String country, LodgingService lodgingLocation){
        super(studentName,country,lodgingLocation);
        servicesWithPrice = new SepChainHashTable<>(AppInterface.HUNDRED);
    }
    /**
     * Adds a service to the services visited by the thrifty student.
     * @param service - the instance of the service object we're adding.
     */
    public void addService(ServicesInterface service){
        if (!serviceExists(service)){
            visited.addLast(service);
            visitedServices.put(service.getserviceName().toLowerCase(),service);
            BSTSortedMap<Integer,ServicesInterface> services = servicesWithPrice.get(service.getServiceType());
            if (services == null){
                services = new BSTSortedMap<>();
                servicesWithPrice.put(service.getServiceType(),services);
            }
            services.put(service.getPrice(),service);
        }
    }
    /**
     * Gets the price of the least expensive eating service visited by the thrifty student.
     * @return Price of Least Expensive Eating Service.
     */
    public int leastExpensive(){
        if (servicesWithPrice.get(AppInterface.EATING) == null) {
            return Integer.MAX_VALUE;
        }
        return servicesWithPrice.get(AppInterface.EATING).minEntry().key();
    }
}
