package HomeworkQuestions;

class Student {
    String name;
    int rollNumber;
    int mark1, mark2, mark3;

    Student(String name, int rollNumber, int mark1, int mark2, int mark3) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Average: " + calculateAverage());
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        Student s1 = new Student("Taufeek", 101, 85, 90, 80);
        Student s2 = new Student("Rahul", 102, 75, 80, 85);

        s1.displayDetails();
        System.out.println("----------------");
        s2.displayDetails();
    }
}