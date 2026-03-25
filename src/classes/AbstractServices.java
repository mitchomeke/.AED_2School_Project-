package classes;
import dataStructures.ListInArray;
import java.io.Serializable;


abstract class AbstractServices implements ServicesInterface, Serializable{
    /**
    ABSTRACT INSTANCE VARIABLES
     */
    protected int value;
    protected int price;
    protected String serviceName;
    protected GeographicLocationClass serviceLocation;
    protected int averageEvaluation;
    protected ListInArray<Evaluation> evaluations;
    protected int oldAverageEval;
    protected String serviceType;

    /**
     * ABSTRACT CLASS CONSTRUCTOR
     * @param latitude - the latitude of the service.
     * @param longitude - the longitude of the service.
     * @param price - the price of the service.
     * @param value - the value of the service.
     * @param serviceName - the name of the service.
     * @param serviceType - the type of the service.
     */
    public AbstractServices(long latitude, long longitude, int price, int value, String serviceName, String serviceType){
        this.price = price;
        this.value = value;
        this.serviceName = serviceName;
        serviceLocation = new GeographicLocationClass(latitude,longitude);
        averageEvaluation = DEFAULT_STAR;
        evaluations = new ListInArray<>(AppInterface.LIST_DIMENSION);
        evaluations.addLast(new Evaluation("DEFAULT",DEFAULT_STAR));
        oldAverageEval = DEFAULT_STAR;
        this.serviceType = serviceType;
    }

    /**
     * Gets the name of the service Type
     * @return serviceType
     */
    public String getServiceType(){
        return serviceType;
    }

    /**
     * Checks if the evaluations in a service has a certain String "tag".
     * @param tag - the tag we're checking.
     * @return true if an evaluation in a service contains the string "tag", false if not.
     */
    public boolean hasTag(String tag) {
        for (int i = 0; i < getNumberOfEvaluations(); i++) {
            String desc = evaluations.get(i).getDescription();
            String current = "";

            for (int j = 0; j < desc.length(); j++) {
                char c = desc.charAt(j);

                if (c == ' ') {
                    if (current.equalsIgnoreCase(tag)) {
                        return true;
                    }
                    current = "";
                } else {
                    current += c;
                }
            }
            if (current.equalsIgnoreCase(tag)) {
                return true;
            }
        }
        return false;
    }


    /**
     * gets the integer average of the evaluations.
     * @return averageEvaluation.
     */
    @Override
    public int getAverageEvaluation() {
        computeEvaluation();
        return averageEvaluation;
    }
    /**
     * gets the service name of a certain service.
     * @return serviceName
     */
    @Override
    public String getserviceName() {
        return serviceName;
    }

    /**
     * gets the Location object of a certain service.
     * @return serviceLocation
     */
    @Override
    public GeographicLocationClass getserviceLocation() {
        return serviceLocation;
    }

    /**
     * Helps compute the average of the evaluations of a service.
     */
    @Override
    public void computeEvaluation() {
        float average = 0;
        for (int i = 0; i < evaluations.size();i++){
            average = average + evaluations.get(i).getStars();
        }
        averageEvaluation = Math.round(average/evaluations.size());
    }

    /**
     * Sets the old evaluation.
     * @param eval - the old evaluation.
     */
    @Override
    public void setOldEval(int eval) {
        oldAverageEval = eval;

    }

    /**
     * gets the old evaluation
     * @return oldAverageEval
     */
    @Override
    public int getOldEval() {
        return oldAverageEval;
    }

    /**
     * Checks if the old evaluation has changed from the old eval to the new one.
     * @return true if there's a difference between the old eval and new one, false if not.
     */
    @Override
    public boolean hasEvalChanged() {
        return oldAverageEval != getAverageEvaluation();
    }

    /**
     * Adds an evaulation object class to the system.
     * @param evaluation - the evaluation instance passed as a parameter that we're adding to our list of evaluations.
     */
    @Override
    public void addEvaluaton(Evaluation evaluation) {
        evaluations.addLast(evaluation);
    }

    /**
     * Gets the number of evaluations a service has.
     * @return evaluations.size();
     */
    @Override
    public int getNumberOfEvaluations(){
        return evaluations.size();
    }

}
