public class main {
    public static void main(String[] args) {
CohortStats stats = rs.statsByCohort("K22", new StrictPolicy());

System.out.println(stats.getTotalStudents());
System.out.println(stats.getClassificationCounts());
System.out.println(stats.getRegularCount());
System.out.println(stats.getHonorsCount());
    }
    }

