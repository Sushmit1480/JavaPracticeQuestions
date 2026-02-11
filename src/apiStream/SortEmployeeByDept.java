package apiStream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SortEmployeeByDept {

	public static void main(String[] args) {
		Employee e1 = new Employee(1, "Sushmit", "IT", 75000);
		Employee e2 = new Employee(2, "Anchal", "IT", 39000);
		Employee e3 = new Employee(3, "Ashutosh", "Pharma", 45000);
		Employee e4 = new Employee(4, "Anushka", "Student", 10000);
		Employee e5 = new Employee(5, "Onkar", "IT", 100000);
		
		List<Employee> empList = Arrays.asList(e1,e2, e3,e4,e5);
		Map<String, List<Employee>> map = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment));

		for(Map.Entry<String, List<Employee>> entry: map.entrySet()) {
			System.out.println(entry.getKey());
			System.out.println(entry.getValue());
		}
	}

}
