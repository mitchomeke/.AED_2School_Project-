package classes;
import java.io.Serializable;

import dataStructures.ArrayIterator;
import dataStructures.FilterIterator;
import dataStructures.Iterator;
import dataStructures.Iterator;

public interface AreaInterface extends Serializable {

    /**
     * Checks if this area’s name matches the specified name.
     *
     * @param name the name to compare with.
     * @return {@code true} if the names are equal, otherwise {@code false}.
     */
    boolean equalsName(String name);

    /**
     * Returns the name of the area.
     *
     * @return the area name.
     */
    String getAreaName();

    /**
     * Returns the geographic location of the area.
     *
     * @return a {@code GeographicLocationClass} representing the area boundaries.
     */
    GeographicLocationClass getAreaLocation();
}
