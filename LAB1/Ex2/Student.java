import java.util.Arrays;

public abstract class Student {
    protected String id;
    protected String fullName;
    protected String cohort;
    protected String major;
    protected int disciplineScore;
    protected Transcript transcript;

    protected Student(String id, String fullName, String cohort, String major, int disciplineScore, Transcript transcript) {

        if (id == null || id.isEmpty())
            throw new IllegalArgumentException("id cannot be empty");

        if (fullName == null || fullName.isEmpty())
            throw new IllegalArgumentException("fullName cannot be empty");

        if (cohort == null || cohort.isEmpty())
            throw new IllegalArgumentException("cohort cannot be empty");

        if (major == null || major.isEmpty())
            throw new IllegalArgumentException("major cannot be empty");

        if (disciplineScore < 0 || disciplineScore > 100)
            throw new IllegalArgumentException("disciplineScore must be 0–100");

        if (transcript == null)
            throw new IllegalArgumentException("transcript cannot be null");

        this.id = id;
        this.fullName = fullName;
        this.cohort = cohort;
        this.major = major;
        this.disciplineScore = disciplineScore;
        this.transcript = transcript;
    }

    public String getId(){
        return this.id;
    }

    public String getFullName(){
        return this.fullName;
    }

    public String getCohort(){
        return this.cohort;
    }

    public String getMajor(){
        return this.major;
    }

    public int getDisciplineScore(){
        return this.disciplineScore;
    }

    protected Transcript getTranscipt(){
        return this.transcript;
    }

    public void setCohort(String cohort){
        this.cohort = cohort;
    }


    public void setMajor(String major){
        this.major = major;
    }

    public void setDisciplineScore(int score){
        this.disciplineScore = score;
    }

    public String getEnglishName(){
        String[] parts = fullName.trim().split("\\s+");
        String familyName = parts[0];
        String middleNames = String.join("-", Arrays.copyOfRange(parts, 1, parts.length));
        return middleNames + " " + familyName;
    }

    public double getGpa4(){
        return this.transcript.gpa4();
    }

    public int failedCount(){
        return this.transcript.failedCount();
    }

    public abstract double tuitionDiscountRate();
}
