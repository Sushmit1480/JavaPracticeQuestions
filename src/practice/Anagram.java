package practice;

import java.util.Arrays;

public class Anagram {
	
	public static boolean isAnagram(String a, String b) {
		char[] arr1 = a.toCharArray();
		char[] arr2 = b.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		return Arrays.equals(arr1, arr2);
	}
	
	public static void main(String[] args) {
		String input1 = "abc";
		String input2 = "cab";
		
		boolean ans = isAnagram(input1, input2);
		if(ans) {
			System.out.println("Provided input strings are anagram");
		}else {
			System.out.println("Provided input strings are not anagram");
		}
	}
}
