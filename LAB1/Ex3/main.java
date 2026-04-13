public class main {
    public static void main(String[] args) {
        Transcript t = new Transcript();

        // Carefully crafted GPA < 2.2 but no failed courses
        t.addCourseResult(new CourseResult("A", 3, 5.5)); // 2.0
        t.addCourseResult(new CourseResult("B", 3, 5.5)); // 2.0

        // GPA = 2.0

        Student s = new RegularStudent(
            "S1", "Nguyen Van A", "K22", "CS", 90, t
        );

        StrictPolicy p = new StrictPolicy();
        System.out.println(p.classify(s));
    }
    }

