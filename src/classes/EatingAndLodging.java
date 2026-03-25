package classes;

import dataStructures.ClosedHashTable;
import dataStructures.DoublyLinkedList;
import dataStructures.SepChainHashTable;
import dataStructures.TwoWayIterator;

public abstract class EatingAndLodging extends AbstractServices {
    /**
     * ABSTRACT CLASS CONSTRUCTOR
     *
     * @param latitude    - the latitude of the service.
     * @param longitude   - the longitude of the service.
     * @param price       - the price of the service.
     * @param value       - the value of the service.
     * @param serviceName - the name of the service.
     * @param serviceType - the type of the service.
     */
    protected DoublyLinkedList<StudentInterface> students;
    protected SepChainHashTable<String,StudentInterface> studentsWithName;
    public EatingAndLodging(long latitude, long longitude, int price, int value, String serviceName, String serviceType) {
        super(latitude, longitude, price, value, serviceName, serviceType);
        students = new DoublyLinkedList<>();
        studentsWithName = new SepChainHashTable<>(AppInterface.HUNDRED);
    }

    /**
     * Gets the Menu price of the eating service.
     * @return price
     */
    /**
     * Checks if there's no students in the list of students.
     * @return true if there's no students in the system, false if not.
     */
    @Override
    public boolean noStudents() {
        return students.isEmpty();
    }

    /**
     * Gets the price of the Menu
     * @return getMenuPrice();
     */

    @Override
    public int getPrice() {
        return price;
    }

    /**
     * Checks if the Eating Service has reached it's maximum limit.
     * @return if the size of the list is equal to it's maximum.
     */

    public boolean isFull(){
        return students.size() == value;
    }

    /**
     * Adds a student to the Eating Service, if it hasn't reached it's maximum.
     * @param student - the student being added to the eating service.
     */
    public void addStudent(StudentInterface student){
        if (!isFull()){
            students.addLast(student);
            studentsWithName.put(student.getStudentName(),student);
        }
    }

    /**
     * Removes a student from the eating service only if the student is in the Eating Service.
     * @param student - the student being removed from the eating service.
     */
    public void removeStudent(StudentInterface student){
        if (hasStudent(student)){
            int studentIndex = students.indexOf(student);
            students.remove(studentIndex);
            studentsWithName.remove(student.getStudentName());
        }
    }

    /**
     * Checks if the student exists in the Eating Service.
     * @param student - Checks if the student passed in the parameter exists in the eating service.
     * @return true if the student exists in the Eating Service, false if not.
     */
    public boolean hasStudent(StudentInterface student){
        return studentsWithName.get(student.getStudentName()) != null;
    }

    /**
     * Returns a twoway iterator of the students in the eating service.
     * @return students.twoWayiterator();
     */
    public TwoWayIterator<StudentInterface> studentsInOrder(){
        return students.twoWayiterator();
    }
}

