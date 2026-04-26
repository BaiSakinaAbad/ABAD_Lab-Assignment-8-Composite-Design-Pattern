
 // Leaf — Teacher

public class Teacher implements EducationalUnit {

    private final String name;
    private final String subject;
    private final double salary;

    public Teacher(String name, String subject, double salary) {
        this.name    = name;
        this.subject = subject;
        this.salary  = salary;
    }

    //  Getters
    public String getName()    {
        return name;    }
    public String getSubject() {
        return subject; }
    public double getSalary()  {
        return salary;  }

    @Override
    public int getNumberOfStudents() {
        return 0;
    }
    @Override
    public void displayDetails() {
        System.out.printf("        [Teacher] %-25s | Subject: %-30s | Salary: PHP %,.2f%n",
                name, subject, salary);
    }
    @Override
    public double getBudget() {
        return salary;
    }
}