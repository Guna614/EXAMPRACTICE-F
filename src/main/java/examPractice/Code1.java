package examPractice;
import java.util.*;
public class Code1 {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the sentence");
		String sentence = sc.nextLine();
		
		System.out.println("Enter the word to reverse");
		String wordToReverse = sc.nextLine();
		
		if(!sentence.contains(wordToReverse)) {
			System.out.println(wordToReverse+"not existing in the sentence");
		} else {
			String reversedWord = new StringBuilder(wordToReverse).reverse().toString();
			
			String finalSentence = sentence.replace(wordToReverse, reversedWord);
			
			System.out.println(finalSentence);
		}

	}

}
