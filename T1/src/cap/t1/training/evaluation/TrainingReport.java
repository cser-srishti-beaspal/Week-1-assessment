/**
 * 
 */
package cap.t1.training.evaluation;
import java.util.ArrayList;
import java.util.List;


/**
 * 
 */
public class TrainingReport {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		List<Trainee> trainees = new ArrayList<>();

        // Adding trainees (Polymorphism)
        trainees.add(new TechnicalTrainee("T01", "Amit", 12));
        trainees.add(new SoftSkillTrainee("T02", "Neha", 15));
        trainees.add(new TechnicalTrainee("T03", "Rohit", 9));
        trainees.add(new SoftSkillTrainee("T04", "Sneha", 20));

        System.out.println("Trainee Details:");

        Trainee topPerformer = null;
        double highestScore = 0;

        for (Trainee t : trainees) {

            t.displayDetails();
            double score = t.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highestScore) {
                highestScore = score;
                topPerformer = t;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(topPerformer.name + " with a score of " + highestScore);

	}

}
