package classes;
import java.io.Serializable;

public class Evaluation implements Serializable {
    /**
     * INSTANCE VARIABLES
     */
   private String description;
   private final float stars;

    /**
     * THE CONSTRUCTOR OF THE EVALUATION CLASS
     * @param description - the description of the evaluation
     * @param stars - the stars of the evaluation
     */
    public Evaluation(String description, int stars){
        this.description = description;
        this.stars = stars;
    }

    /**
     * Gets the description of the Evaluation.
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of this evaluation
     * @param description - the new description being set.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the stars the evaluation has.
     * @return stars.
     */
    public float getStars() {
        return stars;
    }
}
