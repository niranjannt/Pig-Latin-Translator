// ECE 422C Translator 
// Niranjan Telkikar
// EID: nnt479
// Slip days used: 0
// Fall 2024 

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


public class Translator {


	/**
	 * Opens the file specified in String filename, reads each line in it
	 * Invokes translate () on each line in the file, and prints out the
	 * translated piglatin string.
	 *
	 * @param filename - the name of the file that needs to be read
	 */
	public static void processLinesInFile(String filename) {

		Translator translator = new Translator();
		try {
			FileReader freader = new FileReader(filename);
			BufferedReader reader = new BufferedReader(freader);

			for (String s = reader.readLine(); s != null; s = reader.readLine()) {
				System.out.println("The input string is: " + s);
				String pigLatin = translator.translate(s);
				System.out.println("The Pig Latin version is: " + pigLatin);
			}
		} catch (FileNotFoundException e) {
			System.err.println("Error: File not found. Exiting...");
			e.printStackTrace();
			System.exit(-1);
		} catch (IOException e) {
			System.err.println("Error: IO exception. Exiting...");
			e.printStackTrace();
			System.exit(-1);
		}
	}

	/**
	 * Converts the inputString into piglatin based on rules specified
	 * in your assignment write-up.
	 *
	 * @param inputString The input string is a string which is given as the input to be translated into piglatin.
	 *
	 * @return The String object containing the piglatin translation of the
	 * inputString is returned.
	 */
	public String translate(String inputString) {
		String outputString = new String(inputString);

		return contractionAppend(outputString); //contractionAppend returns the result from piglatinConversion which returns the output string.

	}


	/**
	 * contractionAppend appends contractions that were split due to contractions acting as delimiters
	 * If a character is a special character by itself, it is not changed.
	 * If a character that is read from the splitStringArray is an apostrophe
	 * and the previous string in the array are both valid words (meaning letters without any special characters)
	 * the contraction is appended to one word and put into a new array of Strings (with decreased size).
	 * contractionAppend also calls the piglatinConversion function and passes the parameters of the size of
	 * appendSplitStringArray and appendSplitStringArray itself.
	 * @param splitstring The original input string is taken as the input parameter.
	 *
	 * @return An output string is returned after passing the size and newly appended array.
	 *
	 */

	private String contractionAppend(String splitstring) {
		String regex = "(?=[,\\\"\\.\\.!?;:'\\-:\\s])|(?<=[,\\\"\\.\\.!?;:'\\-:\\s])"; //The string is split
		// based on the delimiters , " ( ... ) : ; ' . ! ? put the punctuation itself is kep in separate array elements
		String[] splitStringArray = splitstring.split(regex);
		String[] appendSplitStringArray = new String[10000];
		int j = 0;

		for (int i = 0; i < splitStringArray.length; i++) {
			String specialChars = "1234567890@#$%^&*()-_+=`~/,\\\"...:;.!?'"; //These are the special characters
			// as the array elements before and after a contraction must use letters
			String apostrophe = "'";

			if (splitStringArray[i].equals(apostrophe)) {
				if (i > 0 && i < splitStringArray.length - 1 &&
						!containsSpecialChar(splitStringArray[i - 1], specialChars) &&
						!containsSpecialChar(splitStringArray[i + 1], specialChars)) {
					//If the words before and after the contraction are valid, the contraction is appended together.

					appendSplitStringArray[j - 1] = appendSplitStringArray[j - 1] + splitStringArray[i] + splitStringArray[i + 1];
					i++;

				} else {
					//Otherwise, the apostrophe is treated as any delimiter and put in its own space in the array.
					appendSplitStringArray[j] = splitStringArray[i];
					j++;
				}

			} else {
				//If the word is not a contraction, it is put into the new array normally.
				appendSplitStringArray[j] = splitStringArray[i];
				j++;
			}

		}
		return piglatinConversion(j, appendSplitStringArray);
	}


	/**
	 * piglatinConversion converts normal words to the piglatin version.
	 * If a word in appendArray contains special characters or is an apostrophe, it is not changed.
	 * If a word in appendArray starts with a vowel, "yay" is appended to the end of the word.
	 * If a word in appendArray does not start with a vowel, the index of the first vowel in the word is found.
	 * The word in the array is split from the first vowel to the end of the word.
	 * Using the index of the first vowel, every character before the first vowel is removed and added to the end of the split word
	 * (except non-letters like apostrophes).
	 * Then "ay" is appended to the split word.
	 * The split word replaces the old word in appendArray.
	 * The output string is created from joining all the words in appendArray, with the null characters of the entire array being replaced
	 * Finally, the fully converted string is returned.
	 * @param j,appendArray The input parameters are the size of the appendArray and appendArray itself (which combines contractions in the split string)
	 * @return The fully translated to piglatin string is returned.
	 */
	private String piglatinConversion(int j, String[] appendArray) {
		int appendArraySize = j;
		int checkSpecCharIndex = 0;
		String outputString="";
		for (checkSpecCharIndex = 0; checkSpecCharIndex < appendArraySize; checkSpecCharIndex++) {
			String specialChars = "1234567890@#$%^&*()-_+=`~/,\\\"...:;.!? ";//These are the special characters
			// as they are not valid words (no letters).
			if (containsSpecialChar(appendArray[checkSpecCharIndex], specialChars)) {
				// branch code here
				continue;
			}
			if (appendArray[checkSpecCharIndex].equals("'")) {
				continue;
			}
			if (appendArray[checkSpecCharIndex].startsWith("a") || appendArray[checkSpecCharIndex].startsWith("A") || appendArray[checkSpecCharIndex].startsWith("e") || appendArray[checkSpecCharIndex].startsWith("E") || appendArray[checkSpecCharIndex].startsWith("i") || appendArray[checkSpecCharIndex].startsWith("I") || appendArray[checkSpecCharIndex].startsWith("o") || appendArray[checkSpecCharIndex].startsWith("O") || appendArray[checkSpecCharIndex].startsWith("u") || appendArray[checkSpecCharIndex].startsWith("U")) {
				appendArray[checkSpecCharIndex] = appendArray[checkSpecCharIndex] + "yay"; //If the word starts with a vowel, "yay" is added

			} else {
				char[] vowels = {'a', 'e', 'o', 'i', 'u'};
				String wordLowered = appendArray[checkSpecCharIndex].toLowerCase(); //the word is lowered so that the vowelindex can be found.
				int firstVowelIndex = 0;
				int vowelFound = 0;

				for (int c = 0; c < wordLowered.length() && vowelFound!=1; c++) {
					for (int d = 0; d < vowels.length && vowelFound!=1; d++) {
						if (wordLowered.charAt(c) == vowels[d]) {
							firstVowelIndex = c; //The index of the first vowel is found to append the consonants to the new word.
							vowelFound=1;
						}
					}
				}
				String splitString = appendArray[checkSpecCharIndex].substring(firstVowelIndex); //a substring is formed from the first vowel

				for (int appendArrayIndex = 0; appendArrayIndex < firstVowelIndex; appendArrayIndex++) {
					char charAppend = appendArray[checkSpecCharIndex].charAt(appendArrayIndex); //the character before the first vowel is extracted
					if (charAppend == ('\'')) {
						splitString = charAppend + splitString; //This is so ' is not added to the end if it is the second character from the vowel.
						continue;
					}
					splitString = splitString + charAppend;

				}
				if (!splitString.isEmpty()) {
					splitString = splitString + "ay"; //"ay" is appended to words with consonants.

				}
				appendArray[checkSpecCharIndex] = splitString;
			}

		}
		outputString = String.join("", appendArray);
		outputString = outputString.replaceAll("null", "");
		return outputString;
	}
	/**
	 * containsSpecialChar is a helper function which checks if a string contains the special characters specified in the method.
	 * If a special character is found (after checking one of the characters in specialChars to the string) the function returns true value, and
	 * otherwise it returns a false value.
	 * @param str,specialChars The two input parameters include the string and the special characters we are checking for in the string.
	 * @return This returns true if there is a special character in str and otherwise it is false.
	 */
	private static boolean containsSpecialChar(String str, String specialChars) {
		for (int j = 0; j < specialChars.length(); j++) {
			if (str.indexOf(specialChars.charAt(j)) != -1) { //checks if a Specialchar has an index value in the string
				return true;
			}

		}

		return false;
	}

	/**
	 *
	 * @param args The input parameter can be a text file or a number.
	 * This main function checks if the input parameter passed in is a txt file.
	 */
	public static void main (String args[])
	{
		if (args.length != 1)
		{
			System.err.println ("Error: Incorrect number of command line arguments");
			System.exit(-1);
		}
		processLinesInFile (args[0]);
	}
}