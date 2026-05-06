import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Student extends User implements Serializable {
    private String className;
    private String parentName;
    private Map<String, Double> results; // Subject -> Grade

    public Student(String name, String password, String className, String parentName) {
        super(name, password, "student");
        this.className = className;
        this.parentName = parentName;
        this.results = new HashMap<>();
    }

    // CRUD methods for results
    public void addResult(String subject, double grade) {
        results.put(subject, grade);
    }

    public void updateResult(String subject, double newGrade) {
        if (results.containsKey(subject)) {
            results.put(subject, newGrade);
        } else {
            throw new IllegalArgumentException("Subject not found");
        }
    }

    public void deleteResult(String subject) {
        if (!results.containsKey(subject)) {
            throw new IllegalArgumentException("Subject not found");
        }
        results.remove(subject);
    }

    public Map<String, Double> viewAllResults() {
        return new HashMap<>(results);
    }

    public Double viewResult(String subject) {
        if (!results.containsKey(subject)) {
            throw new IllegalArgumentException("Subject not found");
        }
        return results.get(subject);
    }

    // Getters and setters
    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }
}
