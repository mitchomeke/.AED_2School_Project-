package classes;
import java.io.Serializable;

public interface GeographicLocation extends Serializable {

    /**
     * Returns the latitude of the point.
     *
     * @return latitude value.
     */
    long getLatitude();

    /**
     * Returns the longitude of the point.
     *
     * @return longitude value.
     */
    long getLongitude();

    /**
     * Returns the top boundary latitude.
     *
     * @return top latitude.
     */
    long getTopLatitude();

    /**
     * Returns the left boundary longitude.
     *
     * @return left longitude.
     */
    long getLeftLongitude();

    /**
     * Returns the bottom boundary latitude.
     *
     * @return bottom latitude.
     */
    long getBottomLatitude();

    /**
     * Returns the right boundary longitude.
     *
     * @return right longitude.
     */
    long getRightLongitude();
}

