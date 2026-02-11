package apiStream;

import java.util.Arrays;
import java.util.List;

public class SumOfNumber {

	public static void main(String[] args) {
		List<Integer> intList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		int intSum = intList.stream().mapToInt(Integer::intValue).sum();
		System.out.println("intSum -> " + intSum);
		
		List<Double> doubleList = Arrays.asList(10.0, 20.0, 30.0, 40.0, 50.0, 60.0, 70.0, 80.0, 90.0, 100.0);
		double doubleSum = doubleList.stream().mapToDouble(Double::doubleValue).sum();
		System.out.println("doubleSum -> " + doubleSum);
		
		double s = doubleList.stream().mapToDouble(Double::valueOf).filter(n -> n % 20 == 0).average().getAsDouble();
		System.out.println(s);
	}

}
