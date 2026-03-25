package classes;
import dataStructures.ClosedHashTable;
import dataStructures.Iterator;
import dataStructures.ListInArray;

import java.io.Serializable;

abstract class AbstractStudent implements StudentInterface , Serializable {
    /**
     * INSTANCE VARIABLES OF THE ABSTRACT CLASS.
     */
    protected String studentName;
    protected String country;
    protected LodgingService lodgingLocation;
    protected String currentLocation;
    protected ListInArray<ServicesInterface> visited;
    protected final ClosedHashTable<String,ServicesInterface> visitedServices;

    /**
     * DEFINES THE CONSTRUCTOR OF THE ABSTRACT CLASS
     * @param studentName - the name of the student.
     * @param country - the country of the student.
     * @param lodgingLocation - the lodging location of the student.
     */
    protected AbstractStudent(String studentName, String country, LodgingService lodgingLocation){
        this.studentName = studentName;
        this.country = country;
        this.lodgingLocation = lodgingLocation;
        visitedServices = new ClosedHashTable<>();
        visited = new ListInArray<>(AppInterface.LIST_DIMENSION);
    }

    /**
     * Adds a service to the student when the student has visited.
     * @param service - the instance of the service object we're adding.
     */
    public void addService(ServicesInterface service){
        if (!serviceExists(service)){
            visited.addLast(service);
            visitedServices.put(service.getserviceName().toLowerCase(),service);
        }
    }
    /**
     * Gets the name of the student.
     * @return studentName
     */
    @Override
    public String getStudentName() {
        return studentName;
    }

    /**
     * The country of the student.
     * @return country
     */
    @Override
    public String getStudentCountry() {
        return country;
    }

    /**
     * Gets the lodging Location of the student.
     * @return lodgingLocation
     */
    @Override
    public LodgingService getlodgingLocation() {
        return lodgingLocation;
    }

    /**
     * Sets the lodging Location of the student.
     * @param lodgingLocation - sets the Lodging Location parameter to this class's lodging location.
     */
    @Override
    public void setLodgingLocation(LodgingService lodgingLocation) {
        this.lodgingLocation = lodgingLocation;
    }

    /**
     * Gets the current Location of the student
     * @return currentLocation
     */
    @Override
    public String getCurrentLocation() {
        return currentLocation;
    }

    /**
     * Sets the current Location of the student.
     * @param serviceName - the new currentLocation of the student.
     */
    @Override
    public void setCurrentLocation(String serviceName) {
        currentLocation = serviceName;
    }

    /**
     * Checks if the particular service exists in the list of visited services.
     * @param service - the instance of the service we're checking.
     * @return true if the service exists in the student's visited services.
     */
    public boolean serviceExists(ServicesInterface service) {
        return visitedServices.get(service.getserviceName().toLowerCase()) != null;
    }
    /**
     * Checks if the visited list is empty.
     * @return true if the visited is empty, false if not.
     */
    public boolean noVisitedLocations() {
        return visited.isEmpty();
    }

    /**
     * Returns an iterator of all the services visited by the outgoing student.
     * @return visited.iterator();
     */
    public Iterator<ServicesInterface> visitedServices() {
        return visited.iterator();
    }
}
