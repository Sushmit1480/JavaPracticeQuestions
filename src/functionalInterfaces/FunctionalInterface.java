package functionalInterfaces;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FunctionalInterface {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<User> userList = Arrays.asList(new User("Sushmit", true, "sushmit@gmail.com"), 
				new User("Onkar", false, "onkar@gmail.com"), 
				new User("Anchal", true, "anchal@gmail.com"), 
				new User("Abhay", false, "abhay@gmail.com"));
		
		System.out.println("---------------	Predicate Example Start	---------------");
		
		Predicate<Integer> isEven = n -> n % 2 == 0;
		List<Integer> even = list.stream().filter(isEven).collect(Collectors.toList());
		
		Predicate<User> isActive = user -> user.isActive();
		List<User> activeUser = userList.stream().filter(isActive).collect(Collectors.toList());
		
		System.out.println("Even List -> " + even);
		System.out.println("Active User -> " + activeUser);
		
		System.out.println("---------------	Predicate Example END	---------------");
		System.out.println("*********************************************************************************************************************");
		System.out.println("---------------	Function Example Start	---------------");
		
		Function<User, String> getEmail = user -> user.getEmail();
		List<String> emails = userList.stream().map(getEmail).collect(Collectors.toList());
		System.out.println(emails);
		
		System.out.println("---------------	Function Example END	---------------");
		System.out.println("*********************************************************************************************************************");
		System.out.println("---------------	Predicate Example Start	---------------");
	}

}
