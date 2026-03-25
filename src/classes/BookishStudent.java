package classes;
import dataStructures.Iterator;
import dataStructures.ListInArray;

import java.io.Serializable;

public class BookishStudent extends AbstractStudent implements Serializable {

    /**
     * THE CONSTRUCTOR OF THE BOOKISH STUDENT
     * @param studentName - the name of the bookish student.
     * @param country - the country of the bookish student.
     * @param lodgingLocation - the lodging location of the bookish student.
     */
    public BookishStudent(String studentName, String country, LodgingService lodgingLocation){
        super(studentName,country,lodgingLocation);
    }
}
