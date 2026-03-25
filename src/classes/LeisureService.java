package classes;
import java.io.Serializable;

public class LeisureService extends AbstractServices implements Serializable {
    /**
     * THE CONSTRUCTOR OF THE LEISURE SERVICE.
     * @param latitude - the latitude of the leisure service.
     * @param longitude - the longitude of the leisure service.
     * @param price - the price of the leisure service.
     * @param value - the discount of the leisure service.
     * @param serviceName - the name of the leisure service.
     * @param serviceType - the type of the leisure service.
     */
    public LeisureService(long latitude, long longitude, int price, int value, String serviceName, String serviceType) {
        super(latitude, longitude, price, value, serviceName,serviceType);
    }

    /**
     * Gets the ticket price of the leisure service
     * @return price
     */
    public int getTicketPrice(){
        if (getDiscount() > AppInterface.ZERO){
            price = price - (price * (getDiscount()/AppInterface.HUNDRED));
            return price;
        }

        return price;
    }

    /**
     * Gets the discount of the leisure service
     * @return value
     */
    public int getDiscount(){
        return value;
    }

    /**
     * True if there are no students in the leisure service.
     * @return true if no students in the leisure service, false if not.
     */
    @Override
    public boolean noStudents() {
        return true;
    }

    /**
     * Gets the Ticket price of the leisure service.
     * @return getTicketPrice();
     */
    @Override
    public int getPrice() {
        return getTicketPrice();
    }


}
