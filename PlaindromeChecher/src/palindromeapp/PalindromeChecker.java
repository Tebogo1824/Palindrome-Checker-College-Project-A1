package palindromeapp;

public class PalindromeChecker extends TextUtility{
	 

    // Static block runs once when class is loaded 

    static { 

        System.out.println("Palindrome Checker Loaded."); 

    } 

 

    /** 

     * Constructor calls super constructor using super(text). 

     * @param text the text to check 

     */ 

    public PalindromeChecker(String text) { 

        super(text); // use super to pass text to parent 

    } 

 

    /** 

     * Checks if the cleaned text is a palindrome. 

     * Demonstrates String, StringBuffer, StringBuilder differences. 

     * @return true if palindrome 

     */ 

    public boolean isPalindrome() { 

        String cleaned = cleanText(); 

 

        // 1. Using String - immutable, creates new object each time 

        String reversedString = ""; 

        for (int i = cleaned.length() - 1; i >= 0; i--) { 

            reversedString += cleaned.charAt(i); // creates new String object 

        } 

 

        // 2. Using StringBuffer - mutable, thread-safe 

        StringBuffer sbBuffer = new StringBuffer(cleaned); 

        String reversedBuffer = sbBuffer.reverse().toString(); 

 

        // 3. Using StringBuilder - mutable, faster, not thread-safe 

        StringBuilder sbBuilder = new StringBuilder(cleaned); 

        String reversedBuilder = sbBuilder.reverse().toString(); 

 

        // All 3 methods expected to give the same result 

        boolean result = cleaned.equals(reversedBuilder); 

 

        // Increment static counter for each check 

        counter++; 

 

        return result; 

    } 

} 
	


