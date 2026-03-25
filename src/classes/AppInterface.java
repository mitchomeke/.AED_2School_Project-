package classes;
import java.io.Serializable;

import dataStructures.*;

/**
 * The {@code AppInterface} defines the contract for an application that manages
 * {@code Areas}, {@code Students}, and {@code Services}.
 * <p>
 * It supports adding and retrieving services and students, managing area information,
 * and performing actions such as moving students, saving/loading areas, and retrieving
 * ranked or filtered information.
 * </p>
 *
 * <p>This interface also includes a set of constants representing
 * service types, student types, sorting orders, and configuration parameters.</p>
 *
 * @author [Your Name]
 * @version 1.0
 */
public interface AppInterface extends Serializable {

  // ---------------------------------------------------------------
  // Constants
  // ---------------------------------------------------------------

  /** Constant representing an eating-type service. */
  String EATING = "EATING";

  /** Constant representing a leisure-type service. */
  String LEISURE = "LEISURE";

  /** Constant representing a lodging-type service. */
  String LODGING = "LODGING";

  /** Constant representing a bookish-type student. */
  String BOOKISH = "BOOKISH";

  /** Constant representing an outgoing-type student. */
  String OUTGOING = "OUTGOING";

  /** Constant representing a thrifty-type student. */
  String THRIFTY = "THRIFTY";

  /** Constant for sorting services from oldest to newest. */
  String OLDEST_TO_NEWEST = ">";

  /** Constant for sorting services from newest to oldest. */
  String NEWEST_TO_OLDEST = "<";

  /** Constant representing a standard list dimension (5). */
  int LIST_DIMENSION = 5;

  /** Integer constant 0. */
  int ZERO = 0;

  /** Integer constant 1. */
  int ONE = 1;

  /** Integer constant 2. */
  int TWO = 2;

  /** Integer constant 3. */
  int THREE = 3;

  /** Integer constant 4. */
  int FOUR = 4;

  /** Integer constant 5. */
  int FIVE = 5;

  /** Integer constant 100. */
  int HUNDRED = 100;

  /** File extension used for saving serialized areas. */
  String FILE_EXTENSION = ".ser";


  /**
   * Checks if the given insertion order is valid.
   *
   * @param insertionOrder The order symbol to validate ("<" or ">").
   * @return {@code true} if valid, otherwise {@code false}.
   */
  static boolean isValidInsertion(String insertionOrder) {
    return insertionOrder.equals(NEWEST_TO_OLDEST) || insertionOrder.equals(OLDEST_TO_NEWEST);
  }

  /**
   * Checks if the given service name is not valid.
   *
   * @param serviceName The service name to validate.
   * @return {@code true} if invalid, otherwise {@code false}.
   */
  static boolean isnotValidService(String serviceName) {
    return !serviceName.equals(EATING) && !serviceName.equals(LEISURE) && !serviceName.equals(LODGING);
  }

  /**
   * Checks if the given student type is not valid.
   *
   * @param studentType The student type to validate.
   * @return {@code true} if invalid, otherwise {@code false}.
   */
  static boolean isnotValidStudent(String studentType) {
    return !studentType.equals(BOOKISH) && !studentType.equals(OUTGOING) && !studentType.equals(THRIFTY);
  }

  /**
   * Checks if the given value is outside the range [0, 100].
   *
   * @param value The value to validate.
   * @return {@code true} if out of bounds, otherwise {@code false}.
   */
  static boolean outOfValueBounds(int value) {
    return value < ZERO || value > HUNDRED;
  }


  // ---------------------------------------------------------------
  // Core functional methods
  // ---------------------------------------------------------------

  /**
   * Adds a new service to the current area.
   *
   * @param serviceType  Type of the service (EATING, LEISURE, or LODGING).
   * @param latitude     Latitude of the service.
   * @param longitude    Longitude of the service.
   * @param servicePrice Price of the service.
   * @param serviceValue Value (rating) of the service.
   * @param serviceName  Name of the service.
   */
  void addService(String serviceType, long latitude, long longitude, int servicePrice, int serviceValue, String serviceName);

  /**
   * Creates a new area with the specified boundaries and name.
   *
   * @param TopLatitude     Top latitude boundary.
   * @param TopLongitude    Top longitude boundary.
   * @param BottomLatitude  Bottom latitude boundary.
   * @param BottomLongitude Bottom longitude boundary.
   * @param AreaName        Name of the area.
   * @return A new {@code AppInterface} instance representing the created area.
   */
  AppInterface createArea(long TopLatitude, long TopLongitude, long BottomLatitude, long BottomLongitude, String AreaName);

  /**
   * Checks if there is a currently active area.
   *
   * @return {@code true} if a current area exists, otherwise {@code false}.
   */
  boolean hasCurrentArea();

  /**
   * Adds a new student to the application.
   *
   * @param studentType Type of student (BOOKISH, OUTGOING, or THRIFTY).
   * @param studentName Name of the student.
   * @param Country     Student’s country of origin.
   * @param lodgingName Lodging service associated with the student.
   */
  void addStudent(String studentType, String studentName, String Country, String lodgingName);

  /**
   * Returns the name of the currently active area.
   *
   * @return Current area name.
   */
  String getCurrentAreaName();

  /**
   * Removes the specified student from the system.
   *
   * @param studentName Name of the student.
   * @return The {@code StudentInterface} object representing the removed student.
   */
  StudentInterface leave(String studentName);

  /**
   * Moves the student to a specific service.
   *
   * @param studentName Name of the student.
   * @param serviceName Name of the service.
   */
  void go(String studentName, String serviceName);

  /**
   * Moves the student to a specified lodging service.
   *
   * @param studentName Name of the student.
   * @param lodgingName Name of the lodging.
   */
  void moveStudent(String studentName, String lodgingName);

  /**
   * Returns the current location (service) of a student.
   *
   * @param studentName Name of the student.
   * @return A {@code ServicesInterface} object representing the student’s current service.
   */
  ServicesInterface where(String studentName);

  /**
   * Rates a service with a star value and comment.
   *
   * @param star        Star rating (1–5).
   * @param serviceName Name of the service.
   * @param description Optional text description or comment.
   */
  void starService(int star, String serviceName, String description);

  /**
   * Finds the most relevant service for a given student and service type.
   *
   * @param studentName Name of the student.
   * @param serviceType Type of the service.
   * @return Name of the most relevant service.
   */
  String findMostRelevantService(String studentName, String serviceType);

  /**
   * Splits the given area name into its component parts.
   *
   * @param AreaName Full name of the area.
   * @return Processed or split name string.
   */
  String splitName(String AreaName);

  /**
   * Splits and returns the current area name.
   *
   * @return Processed or split name string.
   */
  String splitAreaName();

  /**
   * Checks if a coordinate lies outside the bounding rectangle of the current area.
   *
   * @param latitude  Latitude coordinate.
   * @param longitude Longitude coordinate.
   * @return {@code true} if outside, otherwise {@code false}.
   */
  boolean outsideBoundingRectangle(long latitude, long longitude);

  /**
   * Saves the current area to a file.
   */
  void saveArea();

  /**
   * Checks if the current area has been saved.
   *
   * @return {@code true} if saved, otherwise {@code false}.
   */
  boolean isCurrentAreaSaved();

  /**
   * Returns an iterator for all services in the application.
   *
   * @return An {@code ArrayIterator} of {@code ServicesInterface}.
   */
  Iterator<ServicesInterface> allServices();

  /**
   * Returns the total number of services.
   *
   * @return Number of services.
   */
  int getNumberOfServices();

  /**
   * Returns the total number of students.
   *
   * @return Number of students.
   */
  int getNumberOfStudents();

  /**
   * Returns an iterator for all students.
   *
   * @return An {@code Iterator} of {@code StudentInterface}.
   */
  Iterator<StudentInterface> allStudents();

  /**
   * Returns the number of students from a given country.
   *
   * @param studentCountry The country to filter by.
   * @return Number of students from that country.
   */
  int getNumberOfStudentsFromCountry(String studentCountry);

  /**
   * Returns an iterator over all students from a given country.
   *
   * @param studentCountry The country to filter by.
   * @return A {@code FilterIterator} of {@code StudentInterface}.
   */
  Iterator<StudentInterface> allStudentsFromCountry(String studentCountry);

  /**
   * Returns a bidirectional iterator for users of a given service, ordered as specified.
   *
   * @param insertionOrder The order of traversal ("<" or ">").
   * @param serviceName    The name of the service.
   * @return A {@code TwoWayIterator} of {@code StudentInterface}.
   */
  TwoWayIterator<StudentInterface> users(String insertionOrder, String serviceName);

  /**
   * Returns an iterator over all services visited by a given student.
   *
   * @param StudentName The student’s name.
   * @return An {@code Iterator} of {@code ServicesInterface}.
   */
  Iterator<ServicesInterface> servicesByStudent(String StudentName);

  /**
   * Returns an iterator over services grouped by star rating.
   *
   * @return An {@code Iterator} of {@code ListInArray<ServicesInterface>}.
   */
  ListInArray<ServicesInterface>[] servicesByStar();

  /**
   * Returns an iterator for services closest to a given student's location.
   *
   * @param serviceType Type of service.
   * @param star        Star rating.
   * @param studentName Name of the student.
   * @return An {@code Iterator} of {@code ServicesInterface}.
   */
  Iterator<ServicesInterface> closerToRanking(String serviceType, int star, String studentName);

  /**
   * Returns an iterator for all services that have a given tag.
   *
   * @param tag Tag to filter services by.
   * @return An {@code Iterator} of {@code ServicesInterface}.
   */
  Iterator<ServicesInterface> servicesWithTag(String tag);
}


