public class WordleGame {
	private String secret;
	private int guesses = 6;
	private boolean solved = false;
	public WordleGame(String secret) {
		this.secret = secret;
	}
	public String guess(String word) {
		if (isOver()) return "GAME OVER";
		guesses--;
		if (word == secret) {
			solved = true;
			return "GGGGG";
		}
		String result = "";
		for(int i = 0; i < 5;i++) {
			if (word.charAt(i) == secret.charAt(i)) result += "G";
			else if (secret.contains(word.charAt(i) + "")) result += "Y";
			else result += "-";
		}
		return result;
	}
	public boolean isOver() {return solved || guesses == 0;}
	public int getGuessesLeft() {return guesses;}
	public boolean isSolved() {return solved;}
}
