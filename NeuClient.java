
public class NeuClient {

    public static void main(String[] args) {

        // Create leaf entities

        // CICS — CS Department
        Teacher drSantos = new Teacher("Dr. Maria Santos",    "Data Structures & Algorithms", 95_000);
        Teacher profReyes = new Teacher("Prof. Juan Reyes",    "Software Engineering",         78_000);
        Student alice = new Student("Alice Cruz",    "NEU-CS-001", 55_000);
        Student bob = new Student("Bob Dela Cruz", "NEU-CS-002", 55_000);

        // CICS — IT Department
        Teacher profGarcia  = new Teacher("Prof. Ana Garcia","Web Development",72_000);
        Teacher drTorres = new Teacher("Dr. Luis Torres","Network Security",88_000);
        Student charlie = new Student("Charlie Gomez",  "NEU-IT-001", 52_000);
        Student diana = new Student("Diana Lim","NEU-IT-002", 52_000);
        Student eve = new Student("Eve Ramos","NEU-IT-003", 52_000);

        // COA — Management Department
        Teacher profMendoza = new Teacher("Prof. Rosa Mendoza","Business Management",68_000);
        Teacher profAguilar = new Teacher("Prof. Carlo Aguilar", "Accounting Principles",65_000);
        Student frank = new Student("Frank Navarro","NEU-BUS-001", 48_000);
        Student grace = new Student("Grace Tan","NEU-BUS-002", 48_000);

        // to add
       Student henryDirect = new Student("Henry Bautista", "NEU-ENG-099", 60_000);

        //  Departments

        Department csDept = new Department("Informatics and Computing Studies");
        csDept.add(drSantos);
        csDept.add(profReyes);
        csDept.add(alice);
        csDept.add(bob);

        Department itDept = new Department("Informatics and Computing Studies");
        itDept.add(profGarcia);
        itDept.add(drTorres);
        itDept.add(charlie);
        itDept.add(diana);
        itDept.add(eve);

        Department mgmtDept = new Department("Accountancy");
        mgmtDept.add(profMendoza);
        mgmtDept.add(profAguilar);
        mgmtDept.add(frank);
        mgmtDept.add(grace);

        //  Build Colleges

        College cs = new College("College of Computer Science");
        cs.add(csDept);
        cs.add(itDept);
        cs.add(henryDirect);   // directly enrolled student

        College business = new College("College of ");
        business.add(mgmtDept);

        College newEraUniversity = new College("New Era University");
        newEraUniversity.add(cs);
        newEraUniversity.add(business);
        // display details
        printSectionHeader("ORGANIZATIONAL DETAILS");
        newEraUniversity.displayDetails();
        // student count
        printSectionHeader("STUDENT HEADCOUNT");
        System.out.printf("  %-45s : %d students%n", "CS Department",csDept.getNumberOfStudents());
        System.out.printf("  %-45s : %d students%n", "IT Department",itDept.getNumberOfStudents());
        System.out.printf("  %-45s : %d students%n", "Business Mgmt Department",mgmtDept.getNumberOfStudents());
        System.out.printf("  %-45s : %d students%n", "College of Engineering",cs.getNumberOfStudents());
        System.out.printf("  %-45s : %d students%n", "College of Business",business.getNumberOfStudents());
        System.out.printf("  %-45s : %d students%n", "New Era University (total)", newEraUniversity.getNumberOfStudents());

        // budget
        printSectionHeader("BUDGET SUMMARY  (+ income / − expenses)");
        printBudget("CS Department",csDept.getBudget());
        printBudget("IT Department",itDept.getBudget());
        printBudget("Business Mgmt Department",  mgmtDept.getBudget());
        printBudget("College of Engineering",cs.getBudget());
        printBudget("College of Business",business.getBudget());
        printBudget("New Era University (total)",newEraUniversity.getBudget());
    }


// to print header
    private static void printSectionHeader(String title) {
        System.out.println();
        System.out.printf( "|  %-52s||%n", title);
        System.out.println();
    }

    private static void printBudget(String label, double budget) {
        String sign = budget >= 0 ? "+" : "";
        System.out.printf("  %-45s : %sPHP %,.2f%n", label, sign, budget);
    }
}