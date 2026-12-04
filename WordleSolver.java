import java.util.*;
public class WordleSolver {
	public ArrayList<String> valid;
	public String startWord;
	public WordleSolver(List<String> valid,String startWord) {
		this.valid = new ArrayList<>(valid);
		this.startWord = startWord;
	}
	public String nextGuess(String last,  String result) {
		if (last == "" && result == "") return startWord;
		final String lresult = result.split(" ")[0];
		Map<Character, Integer> counts = WordleGame.getLetterCounts(last, x -> lresult.charAt(x) !='-');
		Map<Character, Integer> gcounts = new HashMap<>(counts);
		for (int i = 0;i < last.length();i++) {
			final char c = last.charAt(i);
			final int count = i;
			
			if ((!counts.containsKey(c) || counts.get(c) == 0)) {
				if (gcounts.containsKey(c)) {
					valid.removeIf(x -> WordleGame.getLetterCount(x, c) > gcounts.get(c));
				}
				else {
					valid.removeIf(x -> x.contains(c + ""));
				}
			}
			if (result.charAt(i) == 'Y') {
				
				valid.removeIf(x -> !x.contains(c + ""));
				valid.removeIf(x -> x.charAt(count) == c);
				counts.put(c,counts.get(c)-1);
			}
			if (result.charAt(i) == 'G') {
				valid.removeIf(x -> x.charAt(count) != c); 
				counts.put(c,counts.get(c)-1);
			}
		}
		return valid.get(0);
	} 
}
