package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagram {

	public static List<List<String>> groupAnagram(List<String> list){
		Map<String, List<String>> anagram = new HashMap<>();
		for(String str: list) {
			char[] chars = str.toCharArray();
			Arrays.sort(chars);
			String input = new String(chars);
			
			if(!anagram.containsKey(input)) {
				anagram.put(input, new ArrayList<>());
			}
			
			anagram.get(input).add(str);
		}
		
		return new ArrayList<>(anagram.values());
	}
	
	public static void main(String[] args) {
		List<String> list = Arrays.asList("abc","tkd","bca","fgd","cab","dfg","aabc");
		List<List<String>> anagramStrings = groupAnagram(list);
		
		for(List<String> li: anagramStrings) {
			System.out.println(li);
		}
	}

}
