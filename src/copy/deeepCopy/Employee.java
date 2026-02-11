package copy.deeepCopy;

public class Employee implements Cloneable{
	
	int id;
	Address address;
	
	Employee(int id, Address address){
		this.id = id;
		this.address = address;
	}
	
	protected Object clone() throws CloneNotSupportedException{
		Employee emp = (Employee) super.clone();
		emp.address = new Address(this.address.city);
		return emp;
	}
}
