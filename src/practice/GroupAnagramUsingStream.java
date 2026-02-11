package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupAnagramUsingStream {
	
	public static String sortString(String str) {
		char[] arr = str.toCharArray();
		Arrays.sort(arr);
		return new String(arr);
	}
	
	public static void printGroupAnagram(List<String> list) {
		Map<String, List<String>> groupedMap = list.stream()
				.collect(Collectors.groupingBy(GroupAnagramUsingStream::sortString));
		
		groupedMap.values().forEach(System.out::println);
	}

	public static void main(String[] args) {
		List<String> list = Arrays.asList("abc","tkd","bca","fgd","cab","dfg","aabc");
		printGroupAnagram(list);
	}

}
