package apiStream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReverseOrderList {

	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Sushmit", "IT", 75000);
		Employee e2 = new Employee(2, "Anchal", "IT", 75000);
		Employee e3 = new Employee(3, "Ashutosh", "Pharma", 45000);
		Employee e4 = new Employee(4, "Anushka", "Student", 10000);
		Employee e5 = new Employee(5, "Onkar", "IT", 100000);
		
		List<Employee> empList = Arrays.asList(e1,e2, e3,e4,e5);
		
		System.out.println("--------------------------------------------------------------");
		System.out.println("Reversed sorted employee by name");
		System.out.println("--------------------------------------------------------------");
		empList.stream()
				.sorted(Comparator.comparing(Employee::getName).reversed())
				.forEach(System.out::println);
		System.out.println("--------------------------------------------------------------");
		System.out.println("--------------------------------------------------------------");
		System.out.println("Reversed sorted employee by dept then by salary then by name");
		System.out.println("--------------------------------------------------------------");
		empList.stream()
			.sorted(Comparator.comparing(Employee::getDepartment).reversed()
					.thenComparingDouble(Employee::getSalary).reversed()
					.thenComparing(Employee::getName))
					.forEach(System.out::println);
					
	}

}
