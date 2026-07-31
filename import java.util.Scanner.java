import java.util.Scanner;

public class EmployeeManagement {

    int id;
    String name;
    double salary;

    void addEmployee(Scanner sc) {

        System.out.print(Enter Employee ID );
        id = sc.nextInt();

        sc.nextLine();

        System.out.print(Enter Employee Name );
        name = sc.nextLine();

        System.out.print(Enter Employee Salary );
        salary = sc.nextDouble();

        System.out.println(nEmployee Added Successfully.);
    }

    void displayEmployee() {

        System.out.println(n----- Employee Details -----);
        System.out.println(Employee ID       + id);
        System.out.println(Employee Name     + name);
        System.out.println(Employee Salary   + salary);
    }

    void updateSalary(Scanner sc) {

        System.out.print(Enter New Salary );
        salary = sc.nextDouble();

        System.out.println(Salary Updated Successfully.);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeManagement emp = new EmployeeManagement();

        int choice;

        do {

            System.out.println(n===== Employee Management =====);
            System.out.println(1. Add Employee);
            System.out.println(2. Display Employee);
            System.out.println(3. Update Salary);
            System.out.println(4. Exit);

            System.out.print(Enter Choice );
            choice = sc.nextInt();

            switch (choice) {

                case 1
                    emp.addEmployee(sc);
                    break;

                case 2
                    emp.displayEmployee();
                    break;

                case 3
                    emp.updateSalary(sc);
                    break;

                case 4
                    System.out.println(Thank You!);
                    break;

                default
                    System.out.println(Invalid Choice!);
            }

        } while (choice != 4);

        sc.close();
    }
}