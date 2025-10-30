import java.util.ArrayList;

/**
 * Represents a course with a course number, title, and enrolled students.
 */
public class Course{
    private String number;
    private String title;
    private int credits;
    private ArrayList<Student> students;

    /** Constructor */
    public Course(String number, String title, int credits){
        this.number = number;
        this.title = title;
        this.credits = credits;
        this.students = new ArrayList<>();
    }

    // Getters
    public String getNumber(){ return number; }
    public String getTitle(){ return title; }
    public int getCredits(){ return credits; }
    public ArrayList<Student> getStudents() { return students; }

    /** Adds a student if not already enrolled. */
    public boolean addStudent(Student s){
        if (students.contains(s)) return false;
        students.add(s);
        return true;
    }

    /** Removes a student if enrolled. */
    public boolean removeStudent(Student s){
        return students.remove(s);
    }

    /** Returns enrollment count. */
    public int count(){ return students.size(); }

    /** Nicely formatted output for tests. */
    @Override
    public String toString(){
        // Match spacing in output.reference file
        return String.format("%-15s %-45s %-7d %d",
                number, title, credits, count());
    }

    @Override
    public boolean equals(Object o){
        if (!(o instanceof Course)) return false;
        return ((Course) o).number.equals(this.number);
    }
}