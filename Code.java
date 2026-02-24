package Project;

public class Random_Letter_App {
	public static void main(String[] args) {
		
		char[] word = new char[10];
		
		for (int i = 0; i < word.length; i++) {
			word[i] = (char) ('a' + (int)(Math.random() * 26));
		}
		
		System.out.println("Word #1: " + new String(word));
		
		for (int i = 2; i <= 20; i++) {
			
			int index = (int)(Math.random() * 10);
			
			char newLetter = (char) ('a' + (int)(Math.random() * 26));
			
			word[index] = newLetter;
			
			System.out.println("Word #" + i + ": " + new String(word));
		}
	}
}
