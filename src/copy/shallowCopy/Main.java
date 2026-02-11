package copy.shallowCopy;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {
		Address address = new Address();
		address.city = "Pune";
		
		Employee e1 = new Employee(1, address);
		Employee e2 = (Employee) e1.clone();
		
		System.out.println("e1.city -> " + e1.address.city);
		System.out.println("e2.city -> " + e2.address.city);
		
		e2.address.city = "Jamner";
		
		System.out.println("e1.city -> " + e1.address.city);
		System.out.println("e2.city -> " + e2.address.city);
	}

}
