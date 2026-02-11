package apiStream;

import java.util.Arrays;
import java.util.List;

public class CountGreaterThanNumber {

	public static void main(String[] args) {
		List<Integer> intList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		List<Double> doubleList = Arrays.asList(10.0, 20.0, 30.0, 40.0, 50.0, 60.0, 70.0, 80.0, 90.0, 100.0);
		
		int intNum = 6;
		double doubleNum = 45.00;
		
		long intCount = intList.stream().filter(n -> n >= intNum).count();
		long doubleCount = doubleList.stream().filter(n -> n >= doubleNum).count();
		
		System.out.println("intCount -> " + intCount);
		System.out.println("doubleCount -> " + doubleCount);
	}

}
