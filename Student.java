// leaf - student
public class Student implements EducationalUnit {

    private final String name;
    private final String studentId;
    private final double tuitionFee;

    public Student(String name, String studentId, double tuitionFee) {
        this.name       = name;
        this.studentId  = studentId;
        this.tuitionFee = tuitionFee;
    }

    public String getName()      {
        return name;
    }
    public String getStudentId() {
        return studentId;
    }
    public double getTuitionFee(){
        return tuitionFee;
    }


    @Override
    public int getNumberOfStudents() {
        return 1;
    }
    @Override
    public void displayDetails() {
        System.out.printf("        [Student]  %-25s | ID: %-12s | Tuition: PHP %,.2f%n",
                name, studentId, tuitionFee);
    }
    @Override
    public double getBudget() {
        return -tuitionFee;
    }
}