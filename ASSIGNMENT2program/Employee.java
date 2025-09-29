package ASSIGNMENT2program;

import java.util.Scanner;

public class Employee {
	int id;
    String name;
    double salary;

    // Default constructor
    Employee() {
        id = 0;
        name = "";
        salary = 0.0;
    }

    void accept(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Employee Name: ");
        name = sc.nextLine();
        System.out.print("Enter Employee Salary: ");
        salary = sc.nextDouble();
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

class Manager extends Employee {
    private double bonus;

    Manager() {
        super();
        bonus = 0.0;
    }

    void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Enter Manager Bonus: ");
        bonus = sc.nextDouble();
    }

    void display() {
        super.display();
        System.out.println("Bonus: " + bonus + ", Total Salary: " + (salary + bonus));
    }

    double getTotalSalary() {
        return salary + bonus;
    }
}

class employee {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of managers: ");
        int n = sc.nextInt();

        Manager[] managers = new Manager[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Manager " + (i + 1) + ":");
            managers[i] = new Manager();
            managers[i].accept(sc);
        }

        // Find manager with max total salary
        double maxSalary = -1;
        int index = -1;

        for (int i = 0; i < n; i++) {
            double total = managers[i].getTotalSalary();
            if (total > maxSalary) {
                maxSalary = total;
                index = i;
            }
        }

        System.out.println("\nManager with Maximum Total Salary:");
        managers[index].display();
        sc.close();
    }



	}


