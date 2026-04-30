package Beginner;
import java.util.Scanner;
public class hangman {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner input= new Scanner (System.in);

String word;
		
System.out.print("Please put in a word:\t");
			word=input.next();

			word = word.toUpperCase(); //turn the word that was inputed to full uppercase
	
	
	char[] letters = word.toCharArray(); 
	int length=word.length();
	char[] playfield = new char[length];
		
		for (int i=0; i<length; i++) {
			playfield[i]= '_';
		}
		
		
				char geussedLetter;
				boolean gameOn=true;
				int wronggeuss = 9;
				
				
	while (gameOn) {
		for (int i= 0; i<length;i++) {
			System.out.print(playfield[i]+" ");
		}
		System.out.println();
		System.out.print("Please geuss a letter:\t");
		geussedLetter=input.next().toUpperCase().charAt(0);
	
		boolean Check=false;
 	for (int i=0;i<length;i++) {
 		if (geussedLetter==letters[i]) {
 			playfield[i]=letters[i];
 		    Check=true;
 		}
		
		}
 	if (!Check) {
		wronggeuss--;
		System.out.println("You have "+wronggeuss+" remaining geusses");
 	}
 	if (wronggeuss==0) {
 		gameOn=false;
 		System.out.println("YOU LOSE");
 	}
 	if (new String(playfield).equals(word)) {
 		System.out.println("YOU WIN");
 		gameOn=false;
 	}
 		
 	}
	input.close();
	   }
	}

