import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * MedicalRecord class holding a patient's medical visit record.
 */
public class MedicalRecord {
    private String id;
    private String patientID;
    private LocalDateTime visitDate;
    private String diagnosis;
    private String treatment;
    private String prescribedMedication;
    private String doctorName;

    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public MedicalRecord(String id, String patientID, LocalDateTime visitDate,
                         String diagnosis, String treatment, String prescribedMedication, String doctorName) {
        this.id = id;
        this.patientID = patientID;
        this.visitDate = visitDate;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.prescribedMedication = prescribedMedication;
        this.doctorName = doctorName;
    }

    // getters and setters
    public String getId() { return id; }
    public String getPatientID() { return patientID; }
    public LocalDateTime getVisitDate() { return visitDate; }
    public String getDiagnosis() { return diagnosis; }
    public String getTreatment() { return treatment; }
    public String getPrescribedMedication() { return prescribedMedication; }
    public String getDoctorName() { return doctorName; }

    public void setId(String id) { this.id = id; }
    public void setPatientID(String patientID) { this.patientID = patientID; }
    public void setVisitDate(LocalDateTime visitDate) { this.visitDate = visitDate; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public void setTreatment(String treatment) { this.treatment = treatment; }
    public void setPrescribedMedication(String prescribedMedication) { this.prescribedMedication = prescribedMedication; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    @Override
    public String toString() {
        return String.format("%s (Patient: %s) %s - Diagnosis: %s, Treatment: %s, Medication: %s, Doctor: %s",
                id, patientID, visitDate.format(DF), diagnosis, treatment, prescribedMedication, doctorName);
    }
}
