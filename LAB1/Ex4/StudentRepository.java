import java.util.*;

public class StudentRepository{
    private List<Student> students = new ArrayList<>();

    public void add(Student s){
        if(s == null) {return;}
        students.add(s);
    }

    public List<Student> findAll(){
        return Collections.unmodifiableList(students);
    }
}