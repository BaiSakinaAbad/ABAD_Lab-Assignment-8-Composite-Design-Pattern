
public interface EducationalUnit {

    int getNumberOfStudents();
    void displayDetails();
//    Calculates the budget for this unit
//     - Teacher  : +salary
//      - Student  : −tuitionFee
//      - Composite: sum of children budget
    double getBudget();
}