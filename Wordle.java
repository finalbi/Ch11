import java.io.*;
import java.util.*;

public class Wordle {
	
	public static void main(String[] args) throws FileNotFoundException{
		File bankF = new File("word-bank.txt");
		File validF = new File("valid-words.txt");
		List<String> valid = new BufferedReader(new FileReader(validF)).lines().toList();
		List<String> bank = new BufferedReader(new FileReader(bankF)).lines().toList();
		WordleSolver solver = new WordleSolver(bank,"crane");
		int max = bank.size();
		Random rand = new Random();
		WordleGame game = new WordleGame(bank.get(rand.nextInt(0,max)),valid);
		//Scanner scan = new Scanner(System.in);
		String last = "";
		String result = "";
		while (true) {
			System.out.println("Enter Guess: ");
			last = solver.nextGuess(last,result);
			System.out.println(last);
			result = game.guess(last);
			System.out.println(WordleGame.format(result));
			if (game.isSolved()) { 
				System.out.println("YOU WIN!");
				break;
			}
			else if (game.isOver()) {
				System.out.println("GAME OVER!!  It Was " + game.getSecret());
				break;
			}
		}
	}
	
}
