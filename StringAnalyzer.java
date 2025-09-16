import java.util.Scanner;

public class StringAnalyzer {
    public static Scanner input = new Scanner(System.in);
    public static String getInput(String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }

    public static String getCharInput(String prompt) {
        System.out.print(prompt);
        return input.nextLine();
    }
    
    public static void main(String[] args) {

        // Prompt the user to enter a full sentence
        // Store the sentence in a String variable
        String user_input = getInput("Input a sentence: ");

        
        System.out.println("Sentence Length: "+user_input.length() + " Characters"); // Get length of the string with the .length() method
        // Print the number of characters in the sentence
        // Print the first and last characters
        System.out.println("First character: " + user_input.charAt(0) + " | Last Character: " + user_input.charAt(user_input.length() - 1)); // Got first index with CharAt, and indexed the length of the string -1 to get the final character.

        // Print the sentence with whitespace removed from both ends
        System.out.println("No whitespace:  " + user_input.trim()); // .trim is the method to remove the whitespace.
        // Print the sentence in all uppercase
        System.out.println("All uppercase:  " + user_input.toUpperCase()); // Used the toUpperCase method to make the string completely UPPERCASE
        // Print the sentence in all lowercase
        System.out.println("All lowercase:  " + user_input.toLowerCase()); // Used toLower Case method to make the string completely lowercase.
        // Prompt the user to enter a single character
        char character_input = getInput("Input a character: ").charAt(0); // Converted String to char upon input.

        // Determine if it is a letter, digit, or neither
        System.out.println("Is it a letter? : " + (Character.isLetter(character_input) ? "Yes": "No")); // Used ternary operator to check if char is letter using .isLetter method from the Character class
        // If it's a letter, check if it's uppercase or lowercase
        if ( Character.isLetter(character_input)) {
            String upper_or_lower = (Character.isUpperCase(character_input) ? "Uppercase" : "Lowercase"); // Again used ternary operator to check if character is uppercase or lowercase, returning a string to the variable upon evaluating the conditional
            System.out.println("Uppercase or Lowercase? : " + upper_or_lower); // Print statement with the returned value from the operator.
        }
        // Print the decimal code of the character
        System.out.println("The Decimal code for the char is: " + (int)(character_input)); // Return a type casted int.
        // BONUS:
        // Prompt the user for a substring to search for
        // Display the index of the first occurrence or -1 if not found
        String my_substring = getInput("Input a substring: "); 
        if (user_input.contains(my_substring)) { // Used .contains method (on the string user_input) to check if the substring occurs within the initial user inputted string.
            System.out.println("The index of the substring is: " + user_input.indexOf(my_substring)); // 
        }
        else {
            System.out.println("There is no substring with that index: -1");
        }

    }
}
