package classes;
import dataStructures.ArrayIterator;
import dataStructures.ListInArray;

import java.io.Serializable;

public class AreaClass implements AreaInterface, Serializable {
    /**
     * INSTANCE VARRIABLES
     */
    private final GeographicLocationClass AreaLocation;
    private final String areaName;

    /**
     * THE CONSTRUCTOR OF THE AREA CLASS
     * @param name - the name of the area.
     * @param topLatitude - the top Latitude of the area.
     * @param leftLongitude - the left longitude of the area.
     * @param bottomLatitude - the bottom latitude of the area.
     * @param rightLongitude - the right longitude of the area.
     */
    public AreaClass(String name, long topLatitude, long leftLongitude, long bottomLatitude, long rightLongitude){
        this.areaName = name;
        AreaLocation = new GeographicLocationClass(topLatitude,leftLongitude,bottomLatitude,rightLongitude);
    }
    @Override
    public boolean equalsName(String name) {
        return areaName.equals(name);
    }

    /**
     * Gets the area name of this area.
     * @return areaName
     */
    @Override
    public String getAreaName() {
        return areaName;
    }

    /**
     * gets the area location of this Area
     * @return AreaLocation
     */
    @Override
    public GeographicLocationClass getAreaLocation() {
        return AreaLocation;
    }


}
