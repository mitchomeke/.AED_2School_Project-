package classes;
import dataStructures.Iterator;

import java.io.Serializable;

public interface StudentInterface extends Serializable {

   /**
    * Returns the name of the student.
    *
    * @return the student’s name.
    */
   String getStudentName();

   /**
    * Returns the country of the student.
    *
    * @return the student’s country.
    */
   String getStudentCountry();

   /**
    * Returns the lodging location of the student.
    *
    * @return a {@code LodgingService} representing the student’s lodging.
    */
   LodgingService getlodgingLocation();

   /**
    * Sets the lodging location for the student.
    *
    * @param lodgingLocation the {@code LodgingService} to assign as lodging.
    */
   void setLodgingLocation(LodgingService lodgingLocation);

   /**
    * Returns the name of the current location (service) where the student is.
    *
    * @return the name of the current service.
    */
   String getCurrentLocation();

   /**
    * Updates the current location (service) of the student.
    *
    * @param serviceName the name of the service to set as current location.
    */
   void setCurrentLocation(String serviceName);

   /**
    * Returns an iterator over all services the student has visited.
    *
    * @return an {@code Iterator} of {@code ServicesInterface}.
    */
   Iterator<ServicesInterface> visitedServices();

   /**
    * Checks if the student has no visited locations.
    *
    * @return {@code true} if no locations have been visited, otherwise {@code false}.
    */
   boolean noVisitedLocations();

   /**
    * Adds a service to the list of visited services.
    *
    * @param service the {@code ServicesInterface} to add.
    */
   void addService(ServicesInterface service);

   /**
    * Checks if the specified service has already been visited.
    *
    * @param service the {@code ServicesInterface} to check.
    * @return {@code true} if the service exists in the visited list, otherwise {@code false}.
    */
   boolean serviceExists(ServicesInterface service);
}