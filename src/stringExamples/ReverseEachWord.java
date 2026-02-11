package stringExamples;

import java.util.Arrays;

public class ReverseEachWord {

	public static void main(String[] args) {
		String input = "Java Spring Boot Interview";
		String[] words = input.split(" ");
		StringBuilder sb = new StringBuilder();
		
		for(String word: words) {
			String reversedWord = new StringBuilder(word).reverse().toString();
			sb.append(reversedWord).append(" ");
		}
		
		System.out.println(sb.toString().trim());
	}

}
