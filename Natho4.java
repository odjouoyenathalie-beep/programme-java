import java.util.Scanner;
public class Natho4 {
	public static void main (String[] args){
		// creation de scanner
		Scanner sc = new Scanner(System.in);
		System.out.println("Veuillez entrer deux entiers");
		int a = sc.nextInt();
		int b = sc.nextInt();
		if (a<b) {
			System.out.println("Le plus grand nombre est " +b);
		}
		else {
			System.out.println("Le plus grand nombre est" +a);
		}
	}
}
			
		