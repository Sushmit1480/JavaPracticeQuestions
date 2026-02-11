package streamApi.examples;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Sushmit", "IT", 80000);
		Employee e2 = new Employee(2, "Anchal", "IT", 50000);
		Employee e3 = new Employee(3, "Abhay", "HR", 90000);
		Employee e4 = new Employee(4, "Ashutosh", "HR", 75000);
		Employee e5 = new Employee(5, "Aarush", "IT", 10000);
		
		System.out.println("------------------------------------------------------------------------");
		List<Employee> employees = Arrays.asList(e1, e2, e3, e4, e5);
		
		System.out.println("------------------------------------------------------------------------");
		List<Employee> sorted = employees.stream().sorted(Comparator.comparing(Employee::getName).reversed()).collect(Collectors.toList());
		System.out.println(sorted);
		
		System.out.println("------------------------------------------------------------------------");
		Map<String, List<Employee>> byDepartment = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
		System.out.println(byDepartment);
		
		System.out.println("------------------------------------------------------------------------");
		List<Employee> filtered = employees.stream().filter(e -> e.getDepartment().equals("IT") && e.getSalary() > 60000).collect(Collectors.toList());
		System.out.println(filtered);
		
		System.out.println("------------------------------------------------------------------------");
		Map<String, Double> avgSalaryByDept = employees
				.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
		System.out.println(avgSalaryByDept);
		System.out.println("------------------------------------------------------------------------");
	}

}
