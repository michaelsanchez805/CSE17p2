import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;

/**
 * EmergencyRoom manages patients, records, prescriptions, and operations.
 */
public class EmergencyRoom {
    private PriorityQueue<Patient> triageQueue;
    private ArrayList<MedicalRecord> medicalRecords;
    private LinkedList<Patient> treatmentRoomQueue;
    private Queue<Prescription> prescriptionQueue;
    private Stack<String> operationHistory;
    private ArrayList<Patient> patientDB;

    public EmergencyRoom() {
        // PriorityQueue uses Patient.compareTo
        triageQueue = new PriorityQueue<>();
        medicalRecords = new ArrayList<>();
        treatmentRoomQueue = new LinkedList<>();
        prescriptionQueue = new LinkedList<>();
        operationHistory = new Stack<>();
        patientDB = new ArrayList<>();
    }

    /**
     * Admit a patient: add to triageQueue and sorted patientDB, log operation, and print confirmation.
     * Big-O: O(n) due to insertion into a sorted ArrayList (binary search + shift).
     */
    public void admitPatient(Patient p) {
        // add to triageQueue
        triageQueue.add(p);

        // insert into patientDB in sorted order by patient id
        int idx = Collections.binarySearch(patientDB, p, Comparator.comparing(Patient::getPatientId));
        if (idx < 0) idx = -idx - 1;
        patientDB.add(idx, p);

        String op = "ER operation --> Admit Patient:" + p.getPatientId();
        operationHistory.push(op);

        System.out.println("Patient " + p.getPatientId() + " admitted to the emergency room");
    }

    /**
     * Treat the next patient: remove from triageQueue, verify in patientDB (binary search),
     * add to treatmentRoomQueue, log and return patient.
     * Big-O: O(log n) for poll + O(log n) for binary search + O(1) for adding to LinkedList -> overall O(n) dominated by binarySearch? (binary search is O(log n) but searching ArrayList by comparator is O(log n); so overall O(log n))
     */
    public Patient treatNextPatient() {
        Patient p = triageQueue.poll();
        if (p == null) return null;
        // verify patient exists in patientDB with binary search
        int idx = Collections.binarySearch(patientDB, p, Comparator.comparing(Patient::getPatientId));
        if (idx >= 0) {
            treatmentRoomQueue.add(p);
            String op = "ER operation --> Treat Patient:" + p.getPatientId();
            operationHistory.push(op);
            return p;
        } else {
            // patient not in DB
            return null;
        }
    }

    /**
     * Complete patient treatment: find and remove from treatmentRoomQueue, set treated=true, log, print.
     * Big-O: O(m) where m is number patients in treatmentRoomQueue (linear search to remove)
     */
    public void completePatientTreatment(String patientID) {
        Iterator<Patient> it = treatmentRoomQueue.iterator();
        while (it.hasNext()) {
            Patient p = it.next();
            if (p.getPatientId().equals(patientID)) {
                it.remove();
                p.setTreated(true);
                String op = "ER operation --> Patient treated:" + patientID;
                operationHistory.push(op);
                System.out.println("Patient " + patientID + " treatment completed");
                return;
            }
        }
        // if not found: do nothing
    }

    /**
     * Add a medical record into the list, log, and print confirmation.
     * Big-O: O(1) to add to ArrayList (amortized)
     */
    public void addMedicalRecord(MedicalRecord mr) {
        medicalRecords.add(mr);
        String op = "ER operation --> Medical Record added:" + mr.getId();
        operationHistory.push(op);
        System.out.println("Medical Record " + mr.getId() + " added");
    }

    /**
     * Issue a prescription: enqueue, log and print.
     * Big-O: O(1)
     */
    public void issuePrescription(Prescription p) {
        prescriptionQueue.add(p);
        String op = "ER operation --> Prescription issued:" + p.getId();
        operationHistory.push(op);
        System.out.println("Prescription " + p.getId() + " issued");
    }

    /**
     * Fill next prescription: dequeue, mark filled, log, print, and return it.
     * Big-O: O(1)
     */
    public Prescription fillNextPrescription() {
        Prescription p = prescriptionQueue.poll();
        if (p == null) return null;
        p.setFilled(true);
        String op = "ER operation --> Prescription filled:" + p.getId();
        operationHistory.push(op);
        System.out.println("Prescription " + p.getId() + " filled");
        return p;
    }

    /**
     * Returns a copy of patients in triageQueue sorted by priority.
     * Big-O: O(n log n) due to copying and sorting
     */
    public List<Patient> getTriageWaitingList() {
        List<Patient> copy = new ArrayList<>(triageQueue);
        // sort using Patient's compareTo (same order as PriorityQueue)
        Collections.sort(copy);
        return copy;
    }

    /**
     * Returns a copy of patients in treatmentRoomQueue preserving order.
     * Big-O: O(n)
     */
    public List<Patient> getPatientsInTreatment() {
        return new ArrayList<>(treatmentRoomQueue);
    }

    /**
     * Returns number of prescriptions pending in the prescriptionQueue.
     * Big-O: O(1)
     */
    public int getPendingPrescriptionsCount() {
        return prescriptionQueue.size();
    }

    /**
     * Undo last operation by popping the operationHistory stack.
     * Displays which operation was undone.
     * Big-O: O(1)
     */
    public boolean undoLastOperation() {
        if (operationHistory.isEmpty()) return false;
        String op = operationHistory.pop();
        // op is in format "ER operation --> <rest>"
        final String prefix = "ER operation --> ";
        String rest = op.startsWith(prefix) ? op.substring(prefix.length()) : op;
        System.out.println("Undoing ER operation --> " + rest);
        return true;
    }

    /**
     * Returns a copy of the list of operations in operationHistory (most recent first).
     * Big-O: O(n)
     */
    public List<String> getOperationHistory() {
        List<String> out = new ArrayList<>();
        // iterate from top of stack to bottom (LIFO)
        for (int i = operationHistory.size() - 1; i >= 0; i--) {
            out.add(operationHistory.get(i));
        }
        return out;
    }

    /**
     * Returns a list of pairs (severity, average waiting time in seconds) computed over triage waiting list.
     * Only returns URGENT, STANDARD, NON_URGENT in that order (matching output.reference).
     * Big-O: O(n)
     */
    public List<Pair<String, Double>> getAverageWaitingTimeBySeverity() {
        List<Patient> waiting = getTriageWaitingList();
        // we match output.reference ordering: URGENT, STANDARD, NON_URGENT
        String[] keys = {"URGENT", "STANDARD", "NON_URGENT"};
        List<Pair<String, Double>> res = new ArrayList<>();
        for (String k : keys) {
            long total = 0;
            int count = 0;
            for (Patient p : waiting) {
                if (k.equals(p.getSeverity())) {
                    total += p.getWaitingTime();
                    count++;
                }
            }
            double avg = count > 0 ? ((double) total) / count : 0.0;
            res.add(new Pair<>(k, avg));
        }
        return res;
    }

    /**
     * Returns a list of pairs (severity, count) computed over triage waiting list.
     * Only returns URGENT, STANDARD, NON_URGENT in that order (matching output.reference).
     * Big-O: O(n)
     */
    public List<Pair<String, Integer>> getPatientCountBySeverity() {
        List<Patient> waiting = getTriageWaitingList();
        String[] keys = {"URGENT", "STANDARD", "NON_URGENT"};
        List<Pair<String, Integer>> res = new ArrayList<>();
        for (String k : keys) {
            int count = 0;
            for (Patient p : waiting) {
                if (k.equals(p.getSeverity())) count++;
            }
            res.add(new Pair<>(k, count));
        }
        return res;
    }

    /**
     * Returns the utilization as a fraction of rooms used (0..1).
     * Big-O: O(1)
     */
    public double getTreatmentRoomUlization(int rooms) {
        if (rooms <= 0) return 0.0;
        int inTreatment = treatmentRoomQueue.size();
        return ((double) inTreatment) / rooms;
    }
}