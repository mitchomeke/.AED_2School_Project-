package classes;
import java.io.Serializable;

public interface ServicesInterface extends Serializable {

    /** Default star rating value for a service. */
    int DEFAULT_STAR = 4;

    /**
     * Returns the average evaluation (rating) of the service.
     *
     * @return the average star rating.
     */
    int getAverageEvaluation();

    /**
     * Returns the name of the service.
     *
     * @return the service name.
     */
    String getserviceName();

    /**
     * Returns the geographic location of the service.
     *
     * @return a {@code GeographicLocationClass} representing the location.
     */
    GeographicLocationClass getserviceLocation();

    /**
     * Checks if no students are currently associated with the service.
     *
     * @return {@code true} if there are no students, otherwise {@code false}.
     */
    boolean noStudents();

    /**
     * Adds an evaluation (rating and review) to the service.
     *
     * @param evaluation the {@code Evaluation} object to add.
     */
    void addEvaluaton(Evaluation evaluation);

    /**
     * Computes the average evaluation score for the service.
     */
    void computeEvaluation();

    /**
     * Sets the previous evaluation value for reference.
     *
     * @param eval the previous evaluation score.
     */
    void setOldEval(int eval);

    /**
     * Returns the previously stored evaluation score.
     *
     * @return the old evaluation value.
     */
    int getOldEval();

    /**
     * Checks whether the evaluation has changed since the last computation.
     *
     * @return {@code true} if the evaluation changed, otherwise {@code false}.
     */
    boolean hasEvalChanged();

    /**
     * Checks if the service contains a specific tag.
     *
     * @param tag the tag to look for.
     * @return {@code true} if the tag exists, otherwise {@code false}.
     */
    boolean hasTag(String tag);

    /**
     * Returns the price of the service.
     *
     * @return the price.
     */
    int getPrice();

    /**
     * Returns the type of the service (e.g., LODGING, EATING, LEISURE).
     *
     * @return the service type as a string.
     */
    String getServiceType();

    /**
     * Returns the number of evaluations the service has received.
     *
     * @return number of evaluations.
     */
    int getNumberOfEvaluations();
}

