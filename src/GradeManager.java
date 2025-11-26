import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GradeManager {
    private final List<Double> grades = new ArrayList<>();
    private final List<String> students = new ArrayList<>();

    // Add a new student with score
    public void addRecord(String studentName, double score) {
        students.add(studentName);
        grades.add(score);
       

    }

    // Remove record by index (0-based)
    public boolean removeRecord(int index) {
        if (index >= 0 && index < grades.size()) {
            grades.remove(index);
            students.remove(index);
            return true;
        }
        return false;
    }

    public int size() {
        return grades.size();
    }

    public double average() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.size();
    }

    public double highest() {
        if (grades.isEmpty()) return 0;
        return Collections.max(grades);
    }

    public double lowest() {
        if (grades.isEmpty()) return 0;
        return Collections.min(grades);
    }

    // Create a printable summary report
    public String report() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student Grade Report\n");
        sb.append("--------------------\n");
        for (int i = 0; i < grades.size(); i++) {
            sb.append(String.format("%d. %s - %.2f\n", i + 1, students.get(i), grades.get(i)));
        }
        sb.append("\n");
        sb.append(String.format("Count: %d\n", size()));
        sb.append(String.format("Average: %.2f\n", average()));
        sb.append(String.format("Highest: %.2f\n", highest()));
        sb.append(String.format("Lowest: %.2f\n", lowest()));
        return sb.toString();
    }
}
