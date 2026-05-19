class Patient {

    private int patientId = 101; 
    protected String disease = "Flu"; 

    public void getDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Disease: " + disease);
    }

    public int getPatientId() {
        return patientId;
    }
}

class DoctorAccess extends Patient {

    public void viewPatient() {
       
        System.out.println("Disease: " + disease);
        System.out.println("Patient ID: " + getPatientId());
    }
}

public class Five {

    public static void main(String[] args) {

        DoctorAccess doc = new DoctorAccess();

        doc.viewPatient();
    }
}