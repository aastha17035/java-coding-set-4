class Result {
    private int marks; 

    public int getMarks() {
        return marks;
    }
    void updateMarks(int Marks) {
            marks = Marks;
        } 
    }
class Admin {

    public void setMarks(Result r, int marks) {
        r.updateMarks(marks);
    }
}

public class One {

    public static void main(String[] args) {
        Result student = new Result();
        Admin admin = new Admin();
        admin.setMarks(student, 85);
        System.out.println("Student Marks: " + student.getMarks());
    }
}