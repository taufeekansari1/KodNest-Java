package HomeworkQuestions;

class Patient {
    int patientId;
    String patientName;
    int age;
    double consultationFee;

    Patient(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = 0;
        this.consultationFee = 500;
    }

    Patient(int patientId, String patientName, int age, double consultationFee) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.consultationFee = consultationFee;
    }

    double calculateHospitalBill() {
        return consultationFee;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Hospital Bill: " + calculateHospitalBill());
    }
}

public class HospitalManagement {
    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Taufeek");
        Patient p2 = new Patient(102, "Rahul", 25, 1000);

        p1.displayDetails();
        System.out.println("----------------");

        p2.displayDetails();
    }
}