package weeklyassignment7;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;



class Employee {
    private String name;
    private String department;
    private int salary;

    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}


public class Stream_Api_Main_Prog {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
			    new Employee("Rahul", "IT", 60000),
			    new Employee("Priya", "HR", 45000),
			    new Employee("Amit", "IT", 75000),
			    new Employee("Neha", "Finance", 55000),
			    new Employee("Karan", "IT", 60000),
			    new Employee("Simran", "HR", 50000),
			    new Employee("Rohit", "Finance", 75000),
			    new Employee("Ankit", "IT", 40000)
			);
		System.out.println("Employees whose salary is greater than 50000:");
		employees.stream()
        .filter(s -> s.getSalary() > 50000)
        .forEach(s -> System.out.println(s.getName()));
		System.out.println();
		
		System.out.println("Employees who are working on IT Department:");
		employees.stream()
		.filter(e -> e.getDepartment().equals("IT"))
        .map(e -> e.getName())
        .forEach(e -> System.out.println(e));
		System.out.println();
		
		System.out.println("Sorting based on salary in ascending order:");
		employees.stream().sorted(Comparator.comparingDouble(Employee :: getSalary)).forEach(s->System.out.println(s.getName() + " - " +s.getSalary()));
		System.out.println();
		
		System.out.println("Printing unique salaries:");
		employees.stream()
        .map(e -> e.getSalary())
        .distinct()
        .sorted()
        .forEach(e -> System.out.println(e));
		System.out.println();
		
		System.out.println("Printing unique Departments having salaries of employees greater than 50000:");
		employees.stream()
        .filter(e -> e.getSalary() >= 50000)
        .map(e -> e.getDepartment())
        .distinct()
        .sorted()
        .forEach(e -> System.out.println(e));
		
		

	}

}
