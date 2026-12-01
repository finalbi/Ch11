import java.util.*;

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
		Map<Character,Integer> greens = new HashMap<>();
		Map<Character,Integer> counts = new HashMap<>();
		for(int i = 0; i < 5;i++) {
			if (counts.containsKey(secret.charAt(i))) {
				counts.put(secret.charAt(i),counts.get(secret.charAt(i)) + 1);
			}
			else {
				counts.put(secret.charAt(i),1);
			}
			if (word.charAt(i) == secret.charAt(i)){
				if (greens.containsKey(word.charAt(i))) {
					greens.put(word.charAt(i),greens.get(word.charAt(i)) + 1);
				}
				else {
					greens.put(word.charAt(i),1);
				}
			}
		}
		for(int i = 0; i < 5;i++) {
			if (!counts.containsKey(word.charAt(i)) || counts.get(word.charAt(i)) == 0) {
				result += "-";
			}
			else if (word.charAt(i) == secret.charAt(i)){
				result += "\u001B[32m" + "G" + "\u001B[0m";
				counts.put(word.charAt(i), counts.get(word.charAt(i)) -1);
			}
			else if (secret.contains(word.charAt(i) + "")){
				if (greens.containsKey(word.charAt(i)) &&  greens.get(word.charAt(i)) == 0) {
					greens.put(word.charAt(i), greens.get(word.charAt(i)) -1);
				}
				else {
					result += "\u001B[33m" + "Y" + "\u001B[0m";
					counts.put(word.charAt(i), counts.get(word.charAt(i)) -1);
				}
			}
		}
		return result  + "  " + (6-guesses) + "/6";
	}
	public boolean isOver() {return solved || guesses == 0;}
	public int getGuessesLeft() {return guesses;}
	public boolean isSolved() {return solved;}
	public String getSecret() {return secret;}
}
