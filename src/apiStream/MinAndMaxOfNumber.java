package apiStream;

import java.util.Arrays;
import java.util.List;

public class MinAndMaxOfNumber {

	public static void main(String[] args) {
		List<Integer> intList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		int intMin = intList.stream().mapToInt(Integer::intValue).min().orElse(0);
		int intMax = intList.stream().mapToInt(Integer::intValue).max().orElse(0);
		
		List<Double> doubleList = Arrays.asList(10.0, 20.0, 30.0, 40.0, 50.0, 60.0, 70.0, 80.0, 90.0, 100.0);
		double doubleMin = doubleList.stream().mapToDouble(Double::doubleValue).min().orElse(0.0);
		double doubleMax = doubleList.stream().mapToDouble(Double::doubleValue).max().orElse(0.0);
		
		System.out.println("intMin -> " + intMin);
		System.out.println("intMax -> " + intMax);
		System.out.println("doubleMin -> " + doubleMin);
		System.out.println("doubleMax -> " + doubleMax);
	}

}
