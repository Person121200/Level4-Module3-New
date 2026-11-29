package _04_Morse_Code;

import java.util.Scanner;

import _03_Intro_to_Binary_Trees.BinaryTree;
import _03_Intro_to_Binary_Trees.Node;

public class MorseDecoder {

	BinaryTree<MorseCode> mcTree = new BinaryTree<MorseCode>();

	public static void main(String[] args) {

		MorseDecoder md = new MorseDecoder();
		md.initialize();
		md.decode();

	}

	public void initialize() {

		mcTree.insert(new MorseCode("start", ""));
		mcTree.insert(new MorseCode("e", "."));
		mcTree.insert(new MorseCode("t", "-"));

		mcTree.insert(new MorseCode("i", ".."));
		mcTree.insert(new MorseCode("a", ".-"));
		mcTree.insert(new MorseCode("n", "-."));
		mcTree.insert(new MorseCode("m", "--"));

		mcTree.insert(new MorseCode("s", "..."));
		mcTree.insert(new MorseCode("u", "..-"));
		mcTree.insert(new MorseCode("r", ".-."));
		mcTree.insert(new MorseCode("w", ".--"));
		mcTree.insert(new MorseCode("d", "-.."));
		mcTree.insert(new MorseCode("k", "-.-"));
		mcTree.insert(new MorseCode("g", "--."));
		mcTree.insert(new MorseCode("o", "---"));

		mcTree.insert(new MorseCode("h", "...."));
		mcTree.insert(new MorseCode("v", "...-"));
		mcTree.insert(new MorseCode("f", "..-."));
		mcTree.insert(new MorseCode("l", ".-.."));
		mcTree.insert(new MorseCode("p", ".--."));
		mcTree.insert(new MorseCode("j", ".---"));
		mcTree.insert(new MorseCode("b", "-..."));
		mcTree.insert(new MorseCode("x", "-..-"));
		mcTree.insert(new MorseCode("c", "-.-."));
		mcTree.insert(new MorseCode("y", "-.--"));
		mcTree.insert(new MorseCode("z", "--.."));
		mcTree.insert(new MorseCode("q", "--.-"));

	}

	/*
	 * 1.) See if you can decode the following message using the binary tree and
	 * print it to the console:
	 * 
	 * -.-- --- ..- .- .-. . .- -- .- --.. .. -. --.
	 * 
	 * 2.) Then use the binary tree and the scanner class to create a morse code
	 * translator. The user should be able to type multiple letters in morse code on
	 * a single line and have it repeated back to them, decoded into the english
	 * alphabet.
	 * 
	 */
	void decode() {
		String temp = "";
		Scanner scan = new Scanner(System.in);
		Boolean stillPlaying = true;
//        String morseCode = "-.-- --- ..- .- .-. . .- -- .- --.. .. -. --.";
//        String temp = "";
//        String[] sub = morseCode.split(" ");
//        for(int i = 0; i<sub.length; i++) {
//        	sub[i] = mcTree.search(new MorseCode(sub[i])).getValue().getDecoded();
//        }
//        for(int i =0; i<sub.length; i++) {
//        	temp+=sub[i];
//        }
//        System.out.println(temp);
//        
		while (stillPlaying == true) {
			temp = "";
			System.out.println("Morse code translator");
			System.out.println("Please seperate words with spaces");
			String input = scan.nextLine();
			String[] sub = input.toLowerCase().split(" ");
			for (int i = 0; i < sub.length; i++) {
				sub[i] = mcTree.search(new MorseCode(sub[i])).getValue().getDecoded();
			}
			for (int i = 0; i < sub.length; i++) {
				temp += sub[i];
			}
			System.out.println(temp);
			System.out.println("would you like to play again?");
			temp = scan.nextLine();
			if(temp.toLowerCase() == "no") {
				stillPlaying = false;
			}

		}

	}

}
