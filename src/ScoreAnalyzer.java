import java.util.ArrayList;

/*
 * FRQ-STYLE PROMPT (5 points)
 * A Student has getName() and getScore(). A ScoreAnalyzer keeps its students
 * in an ArrayList<Student> named roster.
 *
 * Write the method averageOfPassing. It returns the average score, as a
 * double, of the students whose score is at least passing. If no student's
 * score is at least passing, the method returns 0.0.
 *
 * Precondition: roster is not null and contains no null elements.
 *
 * public double averageOfPassing(int passing)
 */
public class ScoreAnalyzer {
    private ArrayList<Student> roster;

    public ScoreAnalyzer() {
        roster = new ArrayList<Student>();
    }

    public void add(Student s) {
        roster.add(s);
    }

    public int size() {
        return roster.size();
    }
    // write countAtLeast, averageOfPassing, and removeBelow here

    public static void main(String[] args) {
        ScoreAnalyzer sa = new ScoreAnalyzer();
        // add five students, then call each method with 80
    }
}
