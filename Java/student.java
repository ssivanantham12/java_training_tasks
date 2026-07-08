class s {
    String name;
    String dept;
    String Roll_no;
    int dob;

    void display() {
    System.out.println("Name: " + name);
    System.out.println("Department: " + dept);
    System.out.println("Roll No: " + Roll_no);
    System.out.println("Date of Birth: " + dob);
    }
}

public class student {
    public static void main(String[] args) {
        s student1 = new s();
        student1.name = "John Doe";
        student1.dept = "Computer Science";
        student1.Roll_no = "CS12345";
        student1.dob = 2001/04/15; // Example date of birth in YYYYMMDD format

        s student2 = new s();
        student2.name = "Jane Smith";
        student2.dept = "Information Technology";
        student2.Roll_no = "IT67890";
        student2.dob = 2000/04/15; // Example date of birth in YYYY/MM/DD format
        student1.display();
        student2.display();
    }
}