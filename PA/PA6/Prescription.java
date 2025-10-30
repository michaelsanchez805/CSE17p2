import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Prescription class representing a prescribed medication.
 */
public class Prescription {
    private String id;
    private String patientID;
    private String patientName;
    private String medication;
    private String dosage;
    private LocalDateTime issuedTime;
    private boolean filled;

    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Prescription(String id, String patientID, String patientName, String medication, String dosage) {
        this.id = id;
        this.patientID = patientID;
        this.patientName = patientName;
        this.medication = medication;
        this.dosage = dosage;
        this.issuedTime = LocalDateTime.now();
        this.filled = false;
    }

    // getters and setters
    public String getId() { return id; }
    public String getPatientID() { return patientID; }
    public String getPatientName() { return patientName; }
    public String getMedication() { return medication; }
    public String getDosage() { return dosage; }
    public LocalDateTime getIssuedTime() { return issuedTime; }
    public boolean isFilled() { return filled; }
    public void setFilled(boolean f) { this.filled = f; }

    @Override
    public String toString() {
        return String.format("%s (Patient: %s - %s) Medication: %s, Dosage: %s, Issued: %s, Filled: %b",
                id, patientID, patientName, medication, dosage, issuedTime.format(DF), filled);
    }
}