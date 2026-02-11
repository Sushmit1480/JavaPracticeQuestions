package functionalInterfaces;

public class User {
	private String name;
	private boolean active;
	private String email;
	
	public User(String name, boolean active, String email) {
		this.name = name;
		this.active = active;
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", active=" + active + ", email=" + email + "]";
	}

}
