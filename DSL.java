import java.util.Random;
import java.util.Scanner;

public class DSL {
	public static void main(){
		
		Scanner scanner = new Scanner(System.in);
		int kontostand = 100;
		int wette;
		int auszahlung;
		String[] reihe;
		String nochmal;
		
		System.out.println("*******************************");
		System.out.println("Willkommen zur DSL Slotmaschine");
		System.out.println("Symbole: 🍒🍉🍋☀️🔥");
		System.out.println("*******************************");
		
		while(kontostand > 0){
			System.out.println("Kontostand: " + kontostand + "€");
			System.out.println("Was ist die Wette?: ");
			wette = scanner.nextInt();
			scanner.nextLine();
		
			if(wette > kontostand){
				System.out.println("bist pleite");
				continue;
			}
			else if(wette < 0){
				System.out.println("mach mehr");
			}
			else {
				kontostand -= wette;
			}
			
			System.out.println("Drehen...");
			reihe = spinRow();
			printReihe(reihe);
			auszahlung = kriegAuszahlung(reihe, wette);
			
			if(auszahlung > 0){
				System.out.println("DIE SONNE LACHT!! " + auszahlung + "€ kriegst du");
				kontostand += auszahlung;
			}
			else {
				System.out.println("hast verkackt");
			}
		}
		
		System.out.println("GAME OVER");
		
		scanner.close();
	}
	static String[] spinRow(){
		
		String[] symbole = {"🍒", "🍉", "🍋", "☀️", "🔥"};
		String[] reihe = new String[3];
		Random random = new Random();
		
		for(int i = 0; i < 3; i++){
			reihe[i] =  symbole[random.nextInt(symbole.length)];
		}
		
		return reihe;
	}
	static void printReihe(String[] reihe) {
		System.out.println("**************");
		System.out.println(" " + String.join(" | ", reihe));
		System.out.println("**************");
		
	}
	static int kriegAuszahlung(String[] reihe, int wette){

		if(reihe[0].equals(reihe[1])){
			return switch(reihe[0]){
				case "🍒" -> wette * 3;
				case "🍉" -> wette * 5;
				case "🍋" -> wette * 7;
				case "☀️" -> wette * 67;
				case "🔥" -> wette * 10;
				default -> 0;
			};
		}
		else if(reihe[1].equals(reihe[2])){
			return switch(reihe[1]){
				case "🍒" -> wette * 2;
				case "🍉" -> wette * 3;
				case "🍋" -> wette * 4;
				case "☀️" -> wette * 18;
				case "🔥" -> wette * 10;
				default -> 0;
			};
		}
		
		
		return 0;
	}
}











