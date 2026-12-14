// Nachon Inthachan
// 692115012
// tor.loveistor@gmail.com

public class Student {
    private  String studentId;
    private String firstName;
    private  String lastName;

    public Student(String studentId, String firstName, String lastName) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
