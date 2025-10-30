import java.util.ArrayList;
import java.util.Collections;

/**
 * Manages students and courses using ListRepository.
 */
public class StudentManagement {
    private ListRepository<Integer, Student> students;
    private ListRepository<String, Course> courses; // course IDs are strings (e.g., "MATH021")

    /** Constructor: initializes empty repositories. */
    public StudentManagement() {
        students = new ListRepository<>();
        courses = new ListRepository<>();
    }

    /** O(n) - Adds a student if ID not already used. */
    public boolean addStudent(Student s) {
        return students.add(s.getId(), s);
    }

    /** O(n) - Adds a course if number not already used. */
    public boolean addCourse(Course c) {
        return courses.add(c.getNumber(), c);
    }

    /** O(n) - Finds student by ID. */
    public Student findStudent(int id) {
        return students.find(id);
    }

    /** O(n) - Finds course by number. */
    public Course findCourse(String number) {
        return courses.find(number);
    }

    /** 
     * O(n²)
     * Removes a student and drops them from all enrolled courses.
     */
    public Student removeStudent(int id) {
        Student s = students.remove(id);
        if (s == null) return null;

        // remove from every course
        for (Course c : courses.all()) {
            c.removeStudent(s);
        }
        return s;
    }

    /**
     * O(n + m)
     * Removes a course from the repository. Also removes the course from every student's
     * enrolled course list who was registered in that course.
     *
     * @param number the course number (String)
     * @return the removed Course instance, or null if not found
     */
    public Course removeCourse(String number) {
        Course removed = courses.remove(number);
        if (removed == null) return null;

        // Remove the course reference from every student enrolled in it,
        // but DO NOT clear the course’s own student list (needed for testing output).
        ArrayList<Student> enrolled = new ArrayList<>(removed.getStudents());
        for (Student s : enrolled) {
            s.removeCourse(removed);
        }

        // Keep removed.getStudents() intact so test prints correct enrollment count
        return removed;
    }

    /** O(n) - Enrolls a student in a course. */
    public int enrollStudent(int studentId, String courseNumber) {
        Course c = courses.find(courseNumber);
        if (c == null) return -1;
        Student s = students.find(studentId);
        if (s == null) return -2;
        if (c.getStudents().contains(s)) return 0;

        c.addStudent(s);
        s.addCourse(c);
        return 1;
    }

    /** O(n) - Drops a student from a course. */
    public int dropStudent(int studentId, String courseNumber) {
        Course c = courses.find(courseNumber);
        if (c == null) return -1;
        Student s = students.find(studentId);
        if (s == null) return -2;
        if (!c.getStudents().contains(s)) return 0;

        c.removeStudent(s);
        s.removeCourse(c);
        return 1;
    }

    /** O(1) - Returns total number of students. */
    public int getStudentCount() {
        return students.count();
    }

    /** O(1) - Returns total number of courses. */
    public int getCourseCount() {
        return courses.count();
    }

    /** 
     * O(n log n)
     * Returns sorted list of course numbers a student is enrolled in.
     * Returns null if student not found.
     */
    public ArrayList<String> getStudentCourses(int id){
        Student s = students.find(id);
        if (s == null) return null;

        ArrayList<String> list = new ArrayList<>();
        for (Course c : s.getCourses()) list.add(c.getNumber().trim());
            Collections.sort(list);
        return list;
    }

    /** O(n) - Filters students by major. */
    public ArrayList<Student> filterStudentsByMajor(String major){
        ArrayList<Student> list = new ArrayList<>();
        for (Student s : students.all())
            if (s.getMajor().equalsIgnoreCase(major))
                list.add(s);
        return list;
    }

    /** 
     * O(n log n)
     * Returns the top n students by GPA.
     * Returns an empty list if there are no students.
     */
    public ArrayList<Student> getTopStudents(int n){
        if (students.count() == 0) return new ArrayList<>();

        ArrayList<Student> list = new ArrayList<>(students.all());
        Collections.sort(list, new CompareByGPA());

        if (n > list.size()) return list;
        return new ArrayList<>(list.subList(0, n));
    }

    /** 
     * O(n log n)
     * Returns students with GPA greater than the given floor value.
     */
    public ArrayList<Student> getStudentsAboveGPA(double floor){
        ArrayList<Student> list = new ArrayList<>();
        for (Student s : students.all())
            if (s.getGpa() > floor)
                list.add(s);
        Collections.sort(list, new CompareByGPA());
        return list;
    }

    /** 
     * O(n)
     * Returns list of courses with enrollment less than number.
     */
    public ArrayList<Course> getSmallCourses(int number){
        ArrayList<Course> list = new ArrayList<>();
        for (Course c : courses.all())
            if (c.count() < number)
                list.add(c);
        return list;
    }

    /** 
     * O(n)
     * Returns list of courses with enrollment >= number.
     */
    public ArrayList<Course> getLargeCourses(int number){
        ArrayList<Course> list = new ArrayList<>();
        for (Course c : courses.all())
            if (c.count() >= number)
                list.add(c);
        return list;
    }

    /** 
     * O(n log n)
     * Returns all courses sorted by enrollment count (ascending).
     * Note: method name matches the test file exactly ("by" lowercase).
     */
    public ArrayList<Course> getCoursesSortedbyEnrollment(){
        ArrayList<Course> list = new ArrayList<>(courses.all());
        Collections.sort(list, new CompareByEnrollment());
        return list;
    }
}