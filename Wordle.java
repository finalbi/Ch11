import java.io.*;
import java.util.*;

public class Wordle {
	
	public static void main(String[] args) throws FileNotFoundException{
		File bankF = new File("word-bank.txt");
		File validF = new File("valid-words.txt");
		List<String> valid = new BufferedReader(new FileReader(validF)).lines().toList();
		List<String> bank = new BufferedReader(new FileReader(bankF)).lines().toList();
		int max = bank.size();
		Random rand = new Random();
		WordleGame game = new WordleGame(bank.get(rand.nextInt(0,max)),valid);
		Scanner scan = new Scanner(System.in);
		
		while (true) {
			System.out.println("Enter Guess: ");
			String response = game.guess(scan.nextLine());
			System.out.println(response);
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
