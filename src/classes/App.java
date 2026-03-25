package classes;
import dataStructures.*;
import classes.exceptions.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;


public class App implements AppInterface, Serializable {
    /**
     * INSTANCE VARIABLES IN THE SYSTEM.
     */
    private AreaClass currentArea;
    private boolean currentAreaSaved;
    private final ListInArray<ServicesInterface> allServices;
    private final ListInArray<StudentInterface> allStudents;
    private StudentInterface currentStudent;
    private ServicesInterface currentService;
    private final SortedDoublyLinkedList<StudentInterface> sortedStudents;
    private final ListInArray<ServicesInterface>[] rankingServices;
    private final SepChainHashTable<String,ServicesInterface> TableOfServices;
    private final SepChainHashTable<String,StudentInterface> TableOfStudents;
    private final ClosedHashTable<String,ListInArray<ServicesInterface>> typeOfServiceToService;
    private final ClosedHashTable<String,ListInArray<StudentInterface>> countryToStudents;
    @SuppressWarnings("unchecked")
    public App() {
        /**
         * INITIALIZING THE INSTANCE VARIABLES IN THE SYSTEM
         */
        allServices = new ListInArray<>(LIST_DIMENSION);
        allStudents = new ListInArray<>(LIST_DIMENSION);
        Comparator<StudentInterface> comparator = (s1, s2) -> s1.getStudentName().compareTo(s2.getStudentName());
        sortedStudents = new SortedDoublyLinkedList<>(comparator);




        rankingServices = new ListInArray[6];
        for (int i = 1; i <= 5; i++) {
            rankingServices[i] = new ListInArray<>(LIST_DIMENSION);
        }

        TableOfServices = new SepChainHashTable<>(HUNDRED);
        TableOfStudents = new SepChainHashTable<>(HUNDRED);
        typeOfServiceToService = new ClosedHashTable<>(LIST_DIMENSION);
        countryToStudents = new ClosedHashTable<>(LIST_DIMENSION);
    }
    private boolean serviceExists(String serviceName){
        currentService = TableOfServices.get(serviceName.toLowerCase());
        return currentService != null;
    }

    private boolean studentExists(String studentName) {
        currentStudent = TableOfStudents.get(studentName.toLowerCase());
        return currentStudent != null;
    }

    /**
     * RETURNS THE CURRENT AREA IN THE SYSTEM.
     * @return - currentArea
     */
    public AreaClass getCurrentArea() {
        return currentArea;
    }

    /**
     * SETS THE CURRENT AREA IN THE SYSTEM TO THE ONE GIVEN IN THE PARAMETER.
     * @param currentArea - new current area.
     */
    public void setCurrentArea(AreaClass currentArea) {
        this.currentArea = currentArea;
    }

    private boolean boundsCheck(long topLatitude, long leftLongitude, long bottomLatitude, long rightLongitude) {
        return topLatitude > bottomLatitude && leftLongitude < rightLongitude;
    }

    private boolean existingCheck(String areaName) {
        if (!hasCurrentArea()) {
            return false;
        } else return getCurrentArea().getAreaName().equalsIgnoreCase(areaName);
    }

    /**
     * Adds as service to the system.
     * @param serviceType - the instance of the service; whether Leisure, Lodging, Eating.
     * @param latitude - the latitude of the service.
     * @param longitude - the longitude of the service.
     * @param servicePrice - the price of the service.
     * @param serviceValue - the value of the service.
     * @param serviceName - the name of the service.
     */
    @Override
    public void addService(String serviceType, long latitude, long longitude, int servicePrice, int serviceValue, String serviceName) {
        if (AppInterface.isnotValidService(serviceType)) {
            throw new InvalidServiceTypeException();
        } else if (outsideBoundingRectangle(latitude, longitude)) {
            throw new OutsideRectangleException();
        } else if (servicePrice <= ZERO && serviceType.equals(LODGING)) {
            throw new InvalidRoomException();
        } else if (servicePrice <= ZERO && serviceType.equals(EATING)) {
            throw new InvalidMenuPriceException();
        } else if (servicePrice <= ZERO && serviceType.equals(LEISURE)) {
            throw new InvalidTicketPriceException();
        } else if ((AppInterface.outOfValueBounds(serviceValue)) && serviceType.equals(LEISURE)) {
            throw new InvalidDiscountException();
        } else if ((serviceValue <= ZERO) && ((serviceType.equals(LODGING)) || serviceType.equals(EATING))) {
            throw new InvalidCapacityException();
        } else if (serviceExists(serviceName)) {
            throw new ServiceExistsException();
        } else {
            addServiceofType(serviceType, latitude, longitude, servicePrice, serviceValue, serviceName);
        }
    }

    private void addServiceofType(String serviceType, long latitude, long longitude, int servicePrice, int serviceValue, String serviceName) {
        if (serviceType.equals(LODGING)) {
            LodgingService service = new LodgingService(latitude, longitude, servicePrice, serviceValue, serviceName,serviceType);
            InitializeService(service,serviceName,serviceType);
        } else if (serviceType.equals(EATING)) {
            EatingService service = new EatingService(latitude, longitude, servicePrice, serviceValue, serviceName,serviceType);
            InitializeService(service,serviceName,serviceType);
        } else {
            LeisureService service = new LeisureService(latitude, longitude, servicePrice, serviceValue, serviceName,serviceType);
            InitializeService(service,serviceName,serviceType);
        }
    }

    private void InitializeService(ServicesInterface service, String serviceName, String serviceType) {
        allServices.addLast(service);
        rankingServices[FOUR].addLast(service);
        TableOfServices.put(serviceName.toLowerCase(),service);

        ListInArray<ServicesInterface> ServicesofType = typeOfServiceToService.get(serviceType);
        if (ServicesofType == null){
            ServicesofType = new ListInArray<>(LIST_DIMENSION);
            typeOfServiceToService.put(serviceType,ServicesofType);
        }
        ServicesofType.addLast(service);
    }

    /**
     *
     * @param Name - the name of the service to be found.
     * @return currentService - which is the Object of the service found.
     */

    public ServicesInterface getServiceByName(String Name) {
        if (serviceExists(Name)) {
            return currentService;
        }
        return null;
    }

    /**
     * Creates a new Area in the system, if successful.
     * @param TopLatitude - the top latitude of the area.
     * @param leftLongitude - the left longitude of the area.
     * @param BottomLatitude - the bottom latitude of the area.
     * @param rightLongitude - the right longitude of the area.
     * @param AreaName - the name of the area.
     * @return - returns the new and Current System created if successful.
     */
    @Override
    public AppInterface createArea(long TopLatitude, long leftLongitude, long BottomLatitude, long rightLongitude, String AreaName) {
        if (existingCheck(AreaName) || !filenotFound(splitName(AreaName))) {
            throw new AreaAlreadyExistsException();
        } else if (!boundsCheck(TopLatitude, leftLongitude, BottomLatitude, rightLongitude)) {
            throw new InvalidBoundsException();
        } else {
            return createNewArea(AreaName,TopLatitude,leftLongitude,BottomLatitude,rightLongitude);

        }
    }
    private AppInterface createNewArea(String areaName, long TopLatitude, long leftLongitude, long bottomLatitude, long rightLongitude){
        App app = new App();
        AreaClass area = new AreaClass(areaName, TopLatitude, leftLongitude,bottomLatitude, rightLongitude);
        app.setCurrentArea(area);
        app.unSaveArea();
        return app;
    }

    /**
     * checks if the system has a current area.
     * @return true if currentArea != null, false if not.
     */
    @Override
    public boolean hasCurrentArea() {
        return currentArea != null;
    }

    /**
     * Adds a student to the system
     * @param studentType - the instance of the student, whether Bookish, Outgoing, Thrifty.
     * @param studentName - the name of the student.
     * @param Country - the student's country
     * @param lodgingName - the student's lodging name.
     */
    @Override
    public void addStudent(String studentType, String studentName, String Country, String lodgingName) {
        if (AppInterface.isnotValidStudent(studentType.toUpperCase())) {
            throw new InvalidStudentTypeException();
        }
        ServicesInterface service = getServiceByName(lodgingName);
        if (!(service instanceof LodgingService)) {
            throw new LodgingDoesntExistException();
        } else if (!((LodgingService)service).canAddStudent()) {
            throw new LodgingFullException();
        } else if (studentExists(studentName)) {
            throw new studentExistsException();
        } else {
            addStudentByType(studentType, studentName, Country, (LodgingService) service);
        }

    }

    private void addStudentByType(String studentType, String studentName, String Country, LodgingService lodging) {
        if (studentType.equalsIgnoreCase(BOOKISH)) {
            BookishStudent student = new BookishStudent(studentName, Country, lodging);
            addStudentToSystem(student,lodging);
        } else if (studentType.equalsIgnoreCase(OUTGOING)) {
            OutgoingStudent student = new OutgoingStudent(studentName, Country, lodging);
            addStudentToSystem(student,lodging);
            student.addService(lodging);
        } else {
            ThriftyStudent student = new ThriftyStudent(studentName, Country, lodging);
            addStudentToSystem(student,lodging);
            student.addService(lodging);
        }
    }
    private void addStudentToSystem(StudentInterface student, LodgingService lodging){
        student.setCurrentLocation(lodging.getserviceName());
        lodging.addStudent(student);
        allStudents.addLast(student);
        sortedStudents.add(student);
        TableOfStudents.put(student.getStudentName().toLowerCase(),student);

        String country = student.getStudentCountry().toLowerCase();
        ListInArray<StudentInterface> studentsOfCountry = countryToStudents.get(country);

        if (studentsOfCountry == null) {
            studentsOfCountry = new ListInArray<>(LIST_DIMENSION);
            countryToStudents.put(country, studentsOfCountry);
        }

        studentsOfCountry.addLast(student);

    }

    /**
     * gets the name of the current Area in the system.
     * @return - the current Area's name.
     */
    @Override
    public String getCurrentAreaName() {
        return currentArea.getAreaName();
    }

    /**
     * Removes a student from the system.
     * @param studentName - the name of the student being removed.
     * @return - the student being removed.
     */
    @Override
    public StudentInterface leave(String studentName) {
        if (!studentExists(studentName)) {
            throw new StudentDoesNotExistsException();
        } else {
            StudentInterface student = getStudentByName(studentName);
            LodgingService location = student.getlodgingLocation();
            location.removeStudent(student);

            int studentIndex = allStudents.indexOf(student);
            allStudents.remove(studentIndex);

            sortedStudents.remove(student);

            removeStudentInEating0rLodging(student);

            TableOfStudents.remove(studentName.toLowerCase());

            String country = student.getStudentCountry().toLowerCase();
            int countryToStudentIndex = countryToStudents.get(country).indexOf(student);

            countryToStudents.get(country).remove(countryToStudentIndex);

            return student;
        }
    }

    private void removeStudentInEating0rLodging(StudentInterface student) {
        int i = ZERO;
        ListInArray<ServicesInterface> eatingServices = typeOfServiceToService.get(EATING);
        ListInArray<ServicesInterface> lodgingServices = typeOfServiceToService.get(LODGING);
        while (i < eatingServices.size()) {
            EatingService service = (EatingService) eatingServices.get(i);
            if (service.hasStudent(student)){
                service.removeStudent(student);
            }
            i++;
        }
        int w = ZERO;
        while (w < lodgingServices.size()) {
            LodgingService service = (LodgingService) lodgingServices.get(w);
            if (service.hasStudent(student)){
                service.removeStudent(student);
            }
            w++;
        }
    }

    /**
     * returns the student with that particular name in the system.
     * @param studentName - name of student we're looking for
     * @return StudentInterface currentStudent
     */
    public StudentInterface getStudentByName(String studentName) {
        if (studentExists(studentName)) {
            return currentStudent;
        }
        return null;
    }

    /**
     * if succcessful, sets the students current location to the particular student.
     * @param studentName - the name of the student.
     * @param serviceName - the name if the service that will be the student's current location.
     */
    @Override
    public void go(String studentName, String serviceName) {
        ServicesInterface service = getServiceByName(serviceName);
        StudentInterface student = getStudentByName(studentName);
        if (service == null) {
            throw new UnknownLocationException();
        } else if (student == null) {
            throw new StudentDoesNotExistsException();
        } else if (service instanceof LodgingService) {
            throw new ServiceNotValidException();
        } else if (student.getCurrentLocation().equals(service.getserviceName())) {
            throw new StudentAlreadyThereException();
        } else if (service instanceof EatingService && ((EatingService) service).isFull()) {
            throw new EatingServiceIsFullException();
        } else if (student instanceof ThriftyStudent && service instanceof EatingService && ((EatingService) service).getPrice() > ((ThriftyStudent) student).leastExpensive()) {
            student.setCurrentLocation(service.getserviceName());
            student.addService(service);
            ((EatingService) service).addStudent(student);
            throw new StudentisDistractedException();
        } else {
            changeStudentLocation(service, student);
        }

    }

    private void changeStudentLocation(ServicesInterface service, StudentInterface student) {
        if (student instanceof BookishStudent && service instanceof LeisureService) {
            ((BookishStudent) student).addService((LeisureService) service);
        } else if (student instanceof ThriftyStudent || student instanceof OutgoingStudent) {
            student.addService(service);
        }
        student.setCurrentLocation(service.getserviceName());
        if (service instanceof EatingService) {
            ((EatingService) service).addStudent(student);
        }
    }

    private boolean filenotFound(String Name) {
        App app = null;
        String FullName = Name.toUpperCase()+FILE_EXTENSION;
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(FullName))) {
            app = (App) stream.readObject();
            if (app != null) {
                return false;
            }
        } catch (IOException | ClassNotFoundException e) {
            return true;
        }
        return false;
    }

    /**
     * Changes the students lodging Location to the service with the lodgingName.
     * @param studentName - the name of the student who's lodging is being changed.
     * @param lodgingName - the name of the lodging location.
     */
    @Override
    public void moveStudent(String studentName, String lodgingName) {
        LodgingService service = (LodgingService) getServiceByName(lodgingName);
        StudentInterface student = getStudentByName(studentName);
        if (service == null) {
            throw new LodgingDoesntExistException();
        } else if (student == null) {
            throw new StudentDoesNotExistsException();
        } else if (student.getlodgingLocation().equals(service)) {
            throw new AlreadyHomeException();
        } else if (!service.canAddStudent()) {
            throw new LodgingFullException();
        } else if (student instanceof ThriftyStudent && service.getPrice() >= student.getlodgingLocation().getPrice()) {
            throw new MoveNotAcceptableException();
        } else {
            moveCurrentStudent(student,service);
        }
    }
    private void moveCurrentStudent(StudentInterface student, LodgingService service){
        service.addStudent(student);

        LodgingService oldLodging = student.getlodgingLocation();
        oldLodging.removeStudent(student);

        ServicesInterface oldService = getServiceByName(student.getCurrentLocation());
        if (oldService instanceof EatingService) {
            ((EatingService) oldService).removeStudent(student);
        }
        if (oldService instanceof LodgingService) {
            ((LodgingService) oldService).removeStudent(student);
        }

        changeStudentLocation(service, student);
        student.setLodgingLocation(service);
    }

    /**
     * Indicates where a particular student is.
     * @param studentName - the name of the student.
     * @return - the service that indicates the student's current location.
     */
    @Override
    public ServicesInterface where(String studentName) {
        StudentInterface student = getStudentByName(studentName);
        if (student == null) {
            throw new StudentDoesNotExistsException();
        } else {
            return getServiceByName(student.getCurrentLocation());
        }
    }

    /**
     * Rates a particular service in the system.
     * @param star - the amount of stars this particular evaluation has.
     * @param serviceName - the service name we're evaluating.
     * @param description - the description of the evaluation.
     */
    @Override
    public void starService(int star, String serviceName, String description) {
        if (star < ONE || star > FIVE) {
            throw new InvalidEvaluationException();
        }
        ServicesInterface service = getServiceByName(serviceName);
        if (service == null) {
            throw new ServiceExistsException();
        } else {
            Evaluation evaluation = new Evaluation(description, star);
            service.addEvaluaton(evaluation);
            if (service.hasEvalChanged()) {
                addToRank(service.getAverageEvaluation(), service);
                removeFromRank(service.getOldEval(), service);
                service.setOldEval(service.getAverageEvaluation());
            }
        }
    }
    private void removeFromRank(int oldEval, ServicesInterface service) {
        int indexOfService = rankingServices[oldEval].indexOf(service);
        rankingServices[oldEval].remove(indexOfService);
    }
    private void addToRank(int star, ServicesInterface service) {
        rankingServices[star].addLast(service);
    }

/**
 * Gets the most Relevant Service to a particular student in the system.
 * @param studentName - the name of the student in the system.
 * @param serviceType - the type of the service that's relevant to the student.
 * @return String of the most relevant service to the student.
 */
@Override

public String findMostRelevantService(String studentName, String serviceType) {
    if (AppInterface.isnotValidService(serviceType)){
        throw new InvalidServiceTypeException();
    }
    StudentInterface student = getStudentByName(studentName);
    if (student == null){
        throw new StudentDoesNotExistsException();
    }
    else if (!hasServiceOfType(serviceType)){
        throw new NoServiceOfTypeException();
    }
    else {
        return getMostRelevantService(student, serviceType).getserviceName();
    }
}
private ListInArray<ServicesInterface> getServicesOfType(String serviceType){
    return typeOfServiceToService.get(serviceType.toUpperCase());
}
private int minPrice(ListInArray<ServicesInterface> services){
    BSTSortedMap<Integer,ServicesInterface> servicesMap = new BSTSortedMap<>();
    for (int i = 0; i < services.size();i++){
        servicesMap.put(services.get(i).getPrice(),services.get(i));
    }
    return servicesMap.minEntry().key();
}
private int bestAverage(ListInArray<ServicesInterface> services){
    BSTSortedMap<Integer,ServicesInterface> servicesMap = new BSTSortedMap<>();
    for (int i = 0; i < services.size();i++){
        servicesMap.put(services.get(i).getAverageEvaluation(),services.get(i));
    }
    return servicesMap.maxEntry().key();
}

private ServicesInterface getMostRelevantService(StudentInterface student, String serviceType) {
    ListInArray<ServicesInterface> servicesOfType = getServicesOfType(serviceType);
    if (student instanceof BookishStudent || student instanceof OutgoingStudent){
        return getServiceInRank(bestAverage(servicesOfType),serviceType);
    }
    else {
        int minimumPrice = minPrice(servicesOfType);
        ServicesInterface serviceWithMinPrice = null;
        int w = ZERO;
        while (w < servicesOfType.size()){
            if (servicesOfType.get(w).getPrice() == minimumPrice){
                serviceWithMinPrice = servicesOfType.get(w);
                return serviceWithMinPrice;
            }
            w++;
        }
    }
    return null;
}

private ServicesInterface getServiceInRank(int bestAverage, String serviceType) {
    return mostTimeInRank(rankingServices[bestAverage],serviceType);
}
private ServicesInterface mostTimeInRank(ListInArray<ServicesInterface> rank, String serviceType){
    if (!rank.isEmpty()){
        int i = ZERO;
        while (i < rank.size()){
            if (rank.get(i).getServiceType().equalsIgnoreCase(serviceType)){
                return rank.get(i);
            }
            i++;
        }
    }
    return null;
}

/**
 * Splits the name given in the parameter
 * @param AreaName - the name of the area we're splitting.
 * @return The string of the split area.
 */
@Override
public String splitName(String AreaName) {
    return String.join("_", AreaName.split(" "));
}

/**
 * Splits the current area name in the system.
 * @return The string of the already split name.
 */
@Override
public String splitAreaName() {
    return splitName(getCurrentAreaName());
}

/**
 * Checks if the parameters given are in bounds with the current area's bounds in the system.
 * @param latitude - the latitude of the current area in the system.
 * @param longitude - the longitude of the current area in the system.
 * @return true if the parameters are in bounds of the current area in the system.
 */
@Override
public boolean outsideBoundingRectangle(long latitude, long longitude) {
    if(hasCurrentArea()){
        boolean insideLatitude = latitude <= getCurrentArea().getAreaLocation().getTopLatitude() && latitude >= getCurrentArea().getAreaLocation().getBottomLatitude();
        boolean insideLongitude = longitude >= getCurrentArea().getAreaLocation().getLeftLongitude() && longitude <= getCurrentArea().getAreaLocation().getRightLongitude();
        return !(insideLatitude && insideLongitude);
    }
    return false;
}

/**
 * negates the status of the area if its saved.
 */
public void unSaveArea() {
    currentAreaSaved = false;
}

/**
 * saves the current area in the system.
 */
@Override
public void saveArea() {
    currentAreaSaved = true;
}

/**
 * checks the status of if the current area is saved.
 * @return true if the current area is saved, false if not.
 */
@Override
public boolean isCurrentAreaSaved() {
    return currentAreaSaved;
}



/**
 * returns the iterator of all the services in the system.
 */
@Override
public Iterator<ServicesInterface> allServices() {
    return allServices.iterator();
}

/**
 * gets the number of all services in the system.
 * @return allservices.size();
 */
@Override
public int getNumberOfServices() {
    return allServices.size();
}

/**
 * Returns the number of students in the system.
 * @return allStudents.size();
 */
@Override
public int getNumberOfStudents() {
    return allStudents.size();
}

/**
 * Returns the iterator of all the sorted students in the system.
 * @return sortedStudents.iterator();
 */
@Override
public Iterator<StudentInterface> allStudents() {
    return sortedStudents.iterator();
}

/**
 * Gets the number of students from a particular country in the system.
 * @param studentCountry - String of the student Country
 * @return number of students with getStudentCountry().equals(studentCountry)
 */
@Override
public int getNumberOfStudentsFromCountry(String studentCountry) {
    String country = studentCountry.toLowerCase();
    if (countryToStudents.get(country) == null){
        return ZERO;
    } else {
        return countryToStudents.get(country).size();
    }
}

/**
 * Returns a filter iterator of students who have a particular country.
 * @param studentCountry - the string of the student country we're looking for
 * @return FilterIterator of the students
 */
@Override
public Iterator<StudentInterface> allStudentsFromCountry(String studentCountry) {
    String country = studentCountry.toLowerCase();
    return countryToStudents.get(country).iterator();
}

/**
 * Returns an iterator of the students in a particular service.
 * @param insertionOrder - the particular insertion order, whether it be newest to oldest or oldest to newest.
 * @param serviceName - the name of the service we're looking for.
 * @return a TwoWayIterator of the students in the service.
 */
@Override
public TwoWayIterator<StudentInterface> users(String insertionOrder, String serviceName) {
    ServicesInterface service = getServiceByName(serviceName);
    if (!AppInterface.isValidInsertion(insertionOrder)) {
        throw new InvalidInsertionException();
    } else if (service == null) {
        throw new ServiceExistsException();
    } else if (!(service instanceof EatingService) && !(service instanceof LodgingService)) {
        throw new InvalidServiceTypeException();
    } else if (service.noStudents()) {
        throw new NoStudentsException();
    } else {
        if (service instanceof EatingService) {
            return ((EatingService) service).studentsInOrder();
        }
        return ((LodgingService) service).studentsInOrder();
    }
}

/**
 * Returns an iterator of the services visited by the student.
 * @param StudentName - the name of the student who's services visited we're looking for
 * @return Iterator of services.
 */
@Override
public Iterator<ServicesInterface> servicesByStudent(String StudentName) {
    StudentInterface student = getStudentByName(StudentName);
    if (student == null) {
        throw new StudentDoesNotExistsException();
    } else if (student instanceof ThriftyStudent) {
        throw new ThriftyStudentException();
    } else if (student.noVisitedLocations()) {
        throw new NoVisitedLocations();
    } else {
        return student.visitedServices();
    }
}

/**
 * Returns an iterator of all services with their average evaluation.
 * @return Iterator of Lists of Services.
 */
@Override
public ListInArray<ServicesInterface>[] servicesByStar() {
    if (getNumberOfServices() == ZERO) {
        throw new NoStudentsException();
    } else {
        return rankingServices;
    }
}

/**
 * Returns an iterator of services who's distance is closest to the student name with a certain average evaluation and
 * service Type.
 * @param serviceType - the instance of the service (or services) we're looking for.
 * @param star - the rank of the certain services we're looking for.
 * @param studentName - the name of the student.
 * @return Iterator of services closest to the student.
 */
@Override
public Iterator<ServicesInterface> closerToRanking(String serviceType, int star, String studentName) {
    if (star > FIVE || star < ONE) {
        throw new InvalidEvaluationException();
    }
    StudentInterface student = getStudentByName(studentName);
    if (student == null) {
        throw new StudentDoesNotExistsException();
    } else if (AppInterface.isnotValidService(serviceType.toUpperCase())) {
        throw new InvalidServiceTypeException();
    } else if (!hasServiceOfType(serviceType)) {
        throw new NoServiceOfTypeException();
    } else if (!hasServiceOfTypeandStar(serviceType, star)) {
        throw new NoServiceOfTypeAndStar();
    } else {
        return getCloserService(serviceType, star, student.getCurrentLocation());
    }

}


/**
 * Returns an iterator of all the services that contain a certain tag.
 * @param tag the word (or string) that a particular services evaluation description may contain.
 * @return Iterator of services that contain a certain tag.
 */
@Override
public Iterator<ServicesInterface> servicesWithTag(String tag) {
    ListInArray<ServicesInterface> servicesWithTag = new ListInArray<>(LIST_DIMENSION);
    for (int i = ZERO; i < getNumberOfServices();i++){
        if (allServices.get(i).hasTag(tag)){
            ServicesInterface service = allServices.get(i);
            servicesWithTag.addLast(service);
        }
    }
    if (servicesWithTag.isEmpty()){
        throw new NoServicesWithTag();
    }
    return servicesWithTag.iterator();
}
private Iterator<ServicesInterface> getCloserService(String serviceType, int star, String currentLocation) {
    ServicesInterface location = getServiceByName(currentLocation);
    return servicesOfTypeAndStar(location,serviceType,rankingServices[star]);
}

private Iterator<ServicesInterface> servicesOfTypeAndStar(ServicesInterface location, String serviceType, ListInArray<ServicesInterface> rank) {

    long latitude = location.getserviceLocation().getLatitude();
    long longitude = location.getserviceLocation().getLongitude();

    ListInArray<ServicesInterface> best = new ListInArray<>(LIST_DIMENSION);
    long minDist = Long.MAX_VALUE;

    for (int i = 0; i < rank.size(); i++) {
        ServicesInterface s = rank.get(i);
        if (!serviceType.equalsIgnoreCase(s.getServiceType()))
            continue;

        long dLat = s.getserviceLocation().getLatitude() - latitude;
        long dLon = s.getserviceLocation().getLongitude() - longitude;
        long dist = Math.abs(dLat) + Math.abs(dLon);

        if (dist < minDist) {
            minDist = dist;
            best = new ListInArray<>(LIST_DIMENSION);
            best.addLast(s);
        } else if (dist == minDist) {
            best.addLast(s);
        }
    }
    return best.iterator();
}



private boolean hasServiceOfType(String serviceType) {
    return typeOfServiceToService.get(serviceType.toUpperCase()) != null;
}

private boolean hasServiceOfTypeandStar(String serviceType, int star) {
    if (!hasServiceOfType(serviceType)){
        return false;
    }
    int i = ZERO;
    ListInArray<ServicesInterface> services = typeOfServiceToService.get(serviceType.toUpperCase());
    while (i < services.size()){
        if (services.get(i).getAverageEvaluation() == star){
            return true;
        }
        i++;
    }
    return false;
}
}
