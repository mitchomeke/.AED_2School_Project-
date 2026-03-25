package classes;
import java.io.Serializable;

public class GeographicLocationClass implements GeographicLocation, Serializable {
    /**
     * INSTANCE VARIABLES
     */
   private long topLatitude;
   private long leftLongitude;
   private long bottomLatitude;
   private long rightLongitude;
   private long longitude;
   private long latitude;

    /**
     * THE FIRST CONSTRUCTOR OF THE GEOGRAPHIC LOCATION CLASS
     * @param topLatitude - the top latitude of the location class.
     * @param leftLongitude - the left longitude of the location class.
     * @param bottomLatitude - the bottom latitude of the location class.
     * @param rightLongitude - the right longitude of the location class.
     */
    public GeographicLocationClass(long topLatitude, long leftLongitude, long bottomLatitude, long rightLongitude){
        this.topLatitude = topLatitude;
        this.leftLongitude = leftLongitude;
        this.bottomLatitude = bottomLatitude;
        this.rightLongitude = rightLongitude;
    }

    /**
     * THE SECOND CONSTRUCTOR OF THE GEOGRAPHIC LOCATION CLASS
     * @param latitude - the latitude of the location class.
     * @param longitude - the longitude of the location class.
     */
    public GeographicLocationClass(long latitude, long longitude){
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Gets the latitude of the Location class.
     * @return latitude
     */
    @Override
    public long getLatitude() {
        return latitude;
    }

    /**
     * Gets the longitude of the Location Class
     * @return longitude
     */

    @Override
    public long getLongitude() {
        return longitude;
    }

    /**
     * Gets the top Latitude of the Location Class.
     * @return topLatitude;
     */
    @Override
    public long getTopLatitude() {
        return topLatitude;
    }

    /**
     * Gets the left Longitude of the Location Class
     * @return leftLongitude
     */
    @Override
    public long getLeftLongitude() {
        return leftLongitude;
    }

    /**
     * Gets the bottom Latitude of the Location Class
     * @return bottom latitude
     */
    @Override
    public long getBottomLatitude() {
        return bottomLatitude;
    }

    /**
     * Gets the right longitude of the Location Class
     * @return rightLongitude
     */
    @Override
    public long getRightLongitude() {
        return rightLongitude;
    }
}
