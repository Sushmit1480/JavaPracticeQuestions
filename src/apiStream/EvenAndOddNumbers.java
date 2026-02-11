package apiStream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenAndOddNumbers {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100);
		Map<Boolean, List<Integer>> evenAndOdd = list.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0));
		System.out.println("Even Numbers: ");
		System.out.println(evenAndOdd.get(true));
		
		System.out.println("Odd Numbers: ");
		System.out.println(evenAndOdd.get(false));
	}

}
