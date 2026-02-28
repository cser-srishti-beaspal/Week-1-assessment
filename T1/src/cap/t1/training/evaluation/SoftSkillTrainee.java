/**
 * 
 */
package cap.t1.training.evaluation;

/**
 * 
 */
public class SoftSkillTrainee extends Trainee {
	private int sessionsAttended;

    public SoftSkillTrainee(String id, String name, int sessionsAttended) {
        super(id, name, "Soft Skill");
        this.sessionsAttended = sessionsAttended;
    }

    @Override
    public double calculateProgressScore() {
        return sessionsAttended * 8;
    }
}
