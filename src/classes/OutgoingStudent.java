package classes;
import dataStructures.BSTSortedMap;
import dataStructures.ClosedHashTable;
import dataStructures.Iterator;
import dataStructures.ListInArray;

import java.io.Serializable;

public class OutgoingStudent extends AbstractStudent implements Serializable {
    /**
     * THE CONSTRUCTOR OF THE OUTGOING STUDENT
     * @param studentName - the name of the outgoing student.
     * @param country - the country of the outgoing student.
     * @param lodgingLocation - the lodging location of the outgoing student.
     */
    public OutgoingStudent(String studentName, String country, LodgingService lodgingLocation){
        super(studentName,country,lodgingLocation);
    }


}
