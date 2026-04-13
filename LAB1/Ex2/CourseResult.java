public class CourseResult implements GradedItem{
    private String courseID;
    private int credits;
    private double score;

    public CourseResult(String cID, int creds, double scr) {
        if (cID == null || cID.isEmpty()) {
            throw new IllegalArgumentException("courseID cannot be empty");
        }
        if (creds <= 0) {
            throw new IllegalArgumentException("credits must be > 0");
        }
        if (scr < 0 || scr > 10) {
            throw new IllegalArgumentException("score must be 0–10");
        }

        this.courseID = cID;
        this.credits = creds;
        this.score = scr;
    }

    public String getCourseID(){
        return courseID;
    }

    @Override
    public int getCredits(){
        return credits;
    }

    @Override
    public double getScore(){
        return score;
    }
}