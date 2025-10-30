import java.util.Comparator;

/**
 * Comparator for sorting courses by enrollment count (ascending).
 */
public class CompareByEnrollment implements Comparator<Course>{
    @Override
    public int compare(Course c1, Course c2) {
        return Integer.compare(c1.count(), c2.count());
    }
}