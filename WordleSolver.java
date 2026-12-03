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
		result = result.split(" ")[0];
		Map<Character, Integer> counts = new HashMap<>();
		for (int i = 0;i < result.length();i++) {
			if (counts.containsKey(secret.charAt(i))) {
				counts.put(secret.charAt(i),counts.get(secret.charAt(i)) + 1);
			}
			else {
				counts.put(secret.charAt(i),1);
			}
		}
		for (int i = 0;i < result.length();i++) {
			final char c = last.charAt(i);
			System.out.println(c);
			final int count = i;
			System.out.println(result.charAt(i));
			if (result.charAt(i) == '-') valid.removeIf(x -> x.contains(c + ""));
			if (result.charAt(i) == 'Y') {
				valid.removeIf(x -> {if (!x.contains(c + "")) {
						System.out.println(x);
						return true;
					}
					return false;});
			}
			if (result.charAt(i) == 'G')valid.removeIf(x -> x.charAt(count) != c); 
		}
		return valid.get(0);
	} 
}
