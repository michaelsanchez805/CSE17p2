import java.util.ArrayList;

/**
 * Represents a student with ID, name, major, GPA, and enrolled courses.
 */
public class Student{
    private int id;
    private String name;
    private String major;
    private double gpa;
    private ArrayList<Course> courses;

    /** Constructor */
    public Student(int id, String name, String major, double gpa){
        this.id = id;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        this.courses = new ArrayList<>();
    }

    // Getters
    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getMajor(){ return major; }
    public double getGpa(){ return gpa; }
    public ArrayList<Course> getCourses(){ return courses; }

    // Setters
    public void setMajor(String major){ this.major = major; }
    public void setGpa(double gpa){ this.gpa = gpa; }

    /** Enrolls the student in a course if not already enrolled. */
    public boolean addCourse(Course c){
        if (courses.contains(c)) return false;
        courses.add(c);
        return true;
    }

    /** Drops a course if enrolled. */
    public boolean removeCourse(Course c){
        return courses.remove(c);
    }

    @Override
    public String toString(){
        // Match the expected output format (aligned columns)
        return String.format("%-16d %-31s %-15s %.2f",
                id, name, major, gpa);
    }

    @Override
    public boolean equals(Object o){
        if (!(o instanceof Student)) 
        return false;
        return ((Student)o).id == this.id;
    }
}