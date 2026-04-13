import java.util.*;

public class ReportingService {
    private StudentRepository repo;

    public ReportingService(StudentRepository repo){
        this.repo = repo;
    }

    public Map<Classification, List<Student>> groupByClassification(ClassificationPolicy policy){
        Map<Classification, List<Student>> result = new HashMap<>();

        for (Student s : repo.findAll()) {
            Classification c = policy.classify(s);

            result.computeIfAbsent(c, k -> new ArrayList<>());

            result.get(c).add(s);
        }

        return result;
    }

    public List<Student> topKByGpa(int k) {
        List<Student> list = new ArrayList<>(repo.findAll());

        list.sort((a, b) -> {
            int cmp = Double.compare(b.getGpa4(), a.getGpa4());
            if (cmp != 0) return cmp;

            cmp = Integer.compare(b.getDisciplineScore(), a.getDisciplineScore());
            if (cmp != 0) return cmp;

            cmp = Integer.compare(a.failedCount(), b.failedCount());
            if (cmp != 0) return cmp;

            return b.getEnglishName().compareTo(a.getEnglishName());
        });

        return list.subList(0, Math.min(k, list.size()));
    }
}
