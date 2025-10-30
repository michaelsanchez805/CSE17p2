import java.util.Comparator;

/**
 * Comparator for sorting students by GPA (descending).
 */
public class CompareByGPA implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getGpa(), s1.getGpa());
    }
}