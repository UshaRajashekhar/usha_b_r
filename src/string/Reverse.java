package string;

public class Reverse {

	public static void main(String[] args) {
		        String str = "Java JEE JME";
		        // Split by space
		        String[] words = str.split(" ");
		        StringBuilder result = new StringBuilder();

		        for (int i = 0; i < words.length; i++) {
		            String word = words[i];

		            // Reverse each word using for loop
		            StringBuilder reversedWord = new StringBuilder();
		            for (int j = word.length() - 1; j >= 0; j--) {
		                reversedWord.append(word.charAt(j));
		            }

		            result.append(reversedWord);

		            // Add space except after last word
		            if (i < words.length - 1) {
		                result.append(" ");
		            }
		        }

		        System.out.println("Original: " + str);
		        System.out.println("Reversed words: " + result.toString());
		    }
		

	}


