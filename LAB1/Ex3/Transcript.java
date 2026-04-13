import java.util.*;

public class Transcript{
    private List<CourseResult> results;

    public Transcript(){
        results = new ArrayList<>();
    }

    public void addCourseResult(CourseResult r){
        if (r == null) {return;}
        results.add(r);
    }

    public double gpa4(){
        double totalScore = 0.0;
        int totalCredits = 0;
        for(CourseResult result : results){
            double r = result.getScore();
            double single;
            if (r >= 8.5) {single = 4.0;}
            else if (r >= 7.0) {single = 3.0;}
            else if (r >= 5.5) {single = 2.0;}
            else if (r >= 4.0) {single = 1.0;}
            else {single = 0.0;}
            totalScore += single * result.getCredits();

            totalCredits += result.getCredits();
        }
        if(totalCredits == 0) {return 0.0;}
        double GPA = totalScore / totalCredits;
        GPA = Math.round(GPA * 10.0) / 10.0;
        return GPA;
    }

    public int failedCount(){
        int count = 0;
        for (CourseResult result : results){
            if (result.getScore() < 5){
                count++;
            }
        }
        return count;
    }

    public List<CourseResult> getResults(){
        return Collections.unmodifiableList(results);
    }    
}