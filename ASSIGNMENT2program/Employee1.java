package ASSIGNMENT2program;

public class Employee1 {
	String name;
    double salary;

    Employee1(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: ₹" + salary);
    }
}


class Developer extends Employee {
    String projectName;

    Developer(String name, double salary, String projectName) {
        super();
        this.projectName = projectName;
    }

    void displayDetails() {
        super.display();
        System.out.println("Project Name: " + projectName);
    }
}


class Programmer extends Developer {
    String progLanguage;

    Programmer(String name, double salary, String projectName, String progLanguage) {
        super(name, salary, projectName);
        this.progLanguage = progLanguage;
    }

    
    void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language: " + progLanguage);
    }
}


public class Main {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Developer dev = new Developer("Amit Sharma", 85000, "SmartCity App");
        System.out.println("Developer Details:");
        dev.displayDetails();
    }


	}


