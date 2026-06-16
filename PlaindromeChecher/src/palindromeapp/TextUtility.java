package palindromeapp;

/** 

 * Parent class: for our text manipulation utilities. 

 */ 

public class TextUtility {
	
// Instance variable for the original text 

	    protected String originalText; 

	 

	    // Static variable to count total checks across all objects 

	    public static int counter = 0; 

	 

	    /** 

	     * Constructor with text parameter. 

	     * @param text the text to store 

	     */ 

	    public TextUtility(String text) { 

	        this.originalText = text; 

	    } 

	 

	    /** 

	     * Default constructor sets text to empty string. 

	     */ 

	    public TextUtility() { 

	        this.originalText = " "; 

	    } 

	 

	    /** 

	     * Cleans text by removing spaces and converting to lower case. 

	     * @return cleaned string 

	     */ 

	    public String cleanText() { 

	        return originalText.replaceAll("\\s+", "").toLowerCase(); 

	    } 

	} 

