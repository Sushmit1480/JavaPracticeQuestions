package demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {
//		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
//		List<Integer> even = numbers.stream().filter(n -> n%2==0).collect(Collectors.toList());

		List<String> names = Arrays.asList("john", "alice", "bob");
		List<String> uppercaseNames = names.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());
		List<Integer> numbers = Arrays.asList(5, 12, 8, 20, 3, 15);
		
		Long count = numbers.stream().filter(n -> n > 10).count();
		System.out.println(count);
		
		int sum = numbers.stream().filter(n -> n % 3 == 0).mapToInt(Integer::intValue).sum();
		System.out.println("Sum: -" + sum);
		
		List<Integer> squares = numbers.stream().filter(n -> n % 2 != 0).map(n -> n = n*n).collect(Collectors.toList());
		for(Integer sq: squares) {
			System.out.println(sq);
		}
		
		List<String> words = Arrays.asList("apple", "banana", "kiwi", "pineapple", "grape");
		List<String> items = Arrays.asList("banana", "", null, "apple", "mango", "", "grape");
		List<String> sortedList = items.stream().filter(Objects::nonNull).filter(s -> !s.isEmpty()).sorted().collect(Collectors.toList());
		System.out.println("Sorted List: " + sortedList);
		Long wordCount = words.stream().filter(word -> word.length() > 4).count();
		System.out.println("length of word: "+wordCount);
//		Optional<String> word = words.stream().max(Comparator.comparing(String::length));
//		if(word.isPresent()) {
//			System.out.println(word.get());
//		}
		
		for(String un: uppercaseNames) {
			System.out.println(un);
		}
	}

}
