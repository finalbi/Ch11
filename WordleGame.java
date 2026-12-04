import java.util.*;
import java.util.function.*;
public class WordleGame {
	private String secret;
	private int guesses = 6;
	private boolean solved = false;
	private final List<String> validWords;
	public WordleGame(String secret, List<String> validWords) {
		this.secret = secret.toLowerCase();
		this.validWords = validWords;
	}
	public String guess(String word) {
		word = word.toLowerCase();
		
		if (!validWords.contains(word)) return "INVALID WORD!!!!";
		if (isOver()) return "GAME OVER";
		guesses--;
		if (word.equals(secret)) {
			solved = true;
		}
		String result = "";
		Map<Character,Integer> greens = getLetterCounts(word, x -> x == secret.charAt(x));
		Map<Character,Integer> counts = getLetterCounts(secret, x -> true);
		for(int i = 0; i < 5;i++) {
			if (!counts.containsKey(word.charAt(i)) || counts.get(word.charAt(i)) == 0) {
				result += "-";
			}
			else if (word.charAt(i) == secret.charAt(i)){
				result += "G" ;
				counts.put(word.charAt(i), counts.get(word.charAt(i)) -1);
			}
			else if (secret.contains(word.charAt(i) + "")){
				if (greens.containsKey(word.charAt(i)) &&  greens.get(word.charAt(i)) == 0) {
					greens.put(word.charAt(i), greens.get(word.charAt(i)) -1);
				}
				else {
					result += "Y";
					counts.put(word.charAt(i), counts.get(word.charAt(i)) -1);
				}
			}
		}
		return result  + "  " + (6-guesses) + "/6";
	}
	public static String format(String str) {
		String result = "";
		for (int i = 0;i < str.length();i++) {
			if (str.charAt(i) == 'G') result += "\u001B[32m" + "G" + "\u001B[0m";
			else if (str.charAt(i) == 'Y') result += "\u001B[33m" + "Y" + "\u001B[0m";
			else result += str.charAt(i);
		}
		return result;
	}
	public static Map<Character, Integer> getLetterCounts(String word, Predicate<Integer> condition) {
		
		Map<Character, Integer> counts = new HashMap<>();
		for(int i = 0; i < word.length();i++) {
			if (condition.test(i)) {
				if (counts.containsKey(word.charAt(i))) {
					counts.put(word.charAt(i),counts.get(word.charAt(i)) + 1);
				}
				else {
					counts.put(word.charAt(i),1);
				}
			}
		}
		return counts;
	}
	public static int getLetterCount(String word, char c) {
		int count = 0;
		for(int i = 0; i < word.length();i++) {
			if (c == word.charAt(i)) {
				count++;
			}
		}
		return count;
	}
	public boolean isOver() {return solved || guesses == 0;}
	public int getGuessesLeft() {return guesses;}
	public boolean isSolved() {return solved;}
	public String getSecret() {return secret;}
}
