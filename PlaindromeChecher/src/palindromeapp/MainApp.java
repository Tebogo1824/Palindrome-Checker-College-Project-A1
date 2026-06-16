package palindromeapp;

import java.util.Scanner; 

public class MainApp {

	public static void main(String[] args) {
		 

		 

		/** 

		 * Driver class for palindrome checker application. 

		 */ 

		

		        // Part 1: Use an array to check 5 words 

		        String[] words = {"level", "hello", "racecar", "java", "madam"}; 

		        int palindromeCount = 0; 

		 

		        System.out.println("Checking array of words:"); 

		        for (String word : words) { 

		            PalindromeChecker checker = new PalindromeChecker(word); 

		            if (checker.isPalindrome()) { 

		                palindromeCount++; 

		                System.out.println(word + " -> Palindrome"); 

		            } else { 

		                System.out.println(word + " -> Not Palindrome"); 

		            } 

		        } 

		        System.out.println("Total palindromes in array: " + palindromeCount); 

		        System.out.println("------------------------------"); 

		 

		        // Part 2: Interactive user input 

		        Scanner sc = new Scanner(System.in); 

		        System.out.print("Enter a word or sentence: "); 

		        String input = sc.nextLine(); 

		 

		        PalindromeChecker userChecker = new PalindromeChecker(input); 

		        boolean result = userChecker.isPalindrome(); 

		 

		        System.out.println("Is it a palindrome? " + result); 

		        System.out.println("Total checks performed: " + TextUtility.counter); 

		 

		        sc.close(); 

		    

		} 

	}


