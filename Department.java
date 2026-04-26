import java.util.ArrayList;
import java.util.List;

// composite - department
public class Department implements EducationalUnit {

    private final String name;
    private final List<EducationalUnit> components = new ArrayList<>();

    public Department(String name) {
        this.name = name;
    }

    // to add child
    public void add(EducationalUnit unit) {
        components.add(unit);
    }

    public void remove(EducationalUnit unit) {
        components.remove(unit);
    }

    public List<EducationalUnit> getChildren() {
        return components;
    }

    @Override
    public int getNumberOfStudents() {
        int total = 0;
        for (EducationalUnit unit : components) {
            total += unit.getNumberOfStudents();
        }
        return total;
    }

    @Override
    public void displayDetails() {
        System.out.printf("    [Department] %s%n", name);
        for (EducationalUnit unit : components) {
            unit.displayDetails();
        }
    }
    @Override
    public double getBudget() {
        double total = 0;
        for (EducationalUnit unit : components) {
            total += unit.getBudget();
        }
        return total;
    }

    public String getName() { return name; }
}