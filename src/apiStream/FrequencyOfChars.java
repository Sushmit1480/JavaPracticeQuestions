package apiStream;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfChars {

	public static void main(String[] args) {
		String input = "I am working on java programming with stream api";
		Map<Character, Long> freqMap = input.toLowerCase().replace(" ", "").chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		System.out.println("Frequnecy Map -> " + freqMap);
		
		Map<Character, Long> reverseSortedMap = freqMap.entrySet().stream()
				.sorted(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println("Revered Frequency Map -> " + reverseSortedMap);
		
		Map<Character, Long> sortedMap = freqMap.entrySet().stream()
				.sorted(Map.Entry.<Character, Long>comparingByValue())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		
		System.out.println("Sorted Map -> " + sortedMap);
		
		Map<Character, Long> sortedByKey = freqMap.entrySet().stream()
				.sorted(Map.Entry.<Character, Long>comparingByKey())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println("Sorted Map by Key -> " + sortedByKey);
		
		Map<Character, Long> reverseSortedByKey = freqMap.entrySet().stream()
				.sorted(Map.Entry.<Character, Long>comparingByKey(Comparator.reverseOrder()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println("Reverse Sorted Map by Key -> " + reverseSortedByKey);
	}

}
