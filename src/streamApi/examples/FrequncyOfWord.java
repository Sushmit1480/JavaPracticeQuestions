package streamApi.examples;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequncyOfWord {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
		Map<String, Long> frequncy = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		for(Map.Entry<String, Long> entry: frequncy.entrySet()) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
		}
	}
}
