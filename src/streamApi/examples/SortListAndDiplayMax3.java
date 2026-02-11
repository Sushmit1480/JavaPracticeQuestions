package streamApi.examples;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortListAndDiplayMax3 {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 5, 6, 9, 3, 10, 11, 10);
		List<Integer> sol = numbers.stream().distinct().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
		System.out.println("Answer:- "+sol);
	}
}
