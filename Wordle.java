import java.io.*;
import java.util.*;

public class Wordle {
	
	public static void main(String[] args) throws FileNotFoundException{
		File bankF = new File("word-bank.txt");
		File validF = new File("valid-words.txt");
		List<String> valid = new BufferedReader(new FileReader(validF)).lines().toList();
		List<String> bank = new BufferedReader(new FileReader(bankF)).lines().toList();
		int x = 0; 
		List<gResults> rs = new ArrayList<>();
		while (x < bank.size()) {
			
			int count = 0; 
			int total = 0;
			String str = bank.get(x);
			while (count < bank.size()) {
				
				WordleSolver solver = new WordleSolver(bank,str);
				int max = bank.size();
				Random rand = new Random();
				WordleGame game = new WordleGame(bank.get(count),valid);
				//Scanner scan = new Scanner(System.in);
				String last = "";
				String result = "";
				String history = "";
				while (true) {
					history += "Enter Guess: \n";
					//System.out.print( "Enter Guess: \n");
					last = solver.nextGuess(last,result);
					history += last + "\n";
					//System.out.print(last + "\n");
					result = game.guess(last);
					history += WordleGame.format(result) + "\n";
					//System.out.print( WordleGame.format(result) + "\n");
					if (game.isSolved()) { 
						total += 6 - game.getGuessesLeft();
						break;
					}
					else if (game.isOver()) {
						total += 6;
						//System.out.println(history);
						//System.out.println("GAME OVER!!  It Was " + game.getSecret());
						break;
					}
				}
				count++;
			}
			rs.add(new gResults(str, (double)total/bank.size()));
			x++;
		}
		rs.sort(null);
		System.out.println(rs);
		
	}
	
}

record gResults(String str, double i) implements Comparable<gResults> {
	public int compareTo(gResults o){ 
		if (i < o.i()) return -1;
		if (i > o.i()) return 1;
		if (i == o.i()) return 0;
		return 0;
	}
}
