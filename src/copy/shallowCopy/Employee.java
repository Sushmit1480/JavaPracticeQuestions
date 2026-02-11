package copy.shallowCopy;

public class Employee implements Cloneable{
	int id;
	Address address;
	
	public Employee(int id, Address address) {
		this.id = id;
		this.address = address;
	}
	
	@Override
	protected Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
}
