import java.util.Scanner;
public class infosperso{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.print("Quel est ton nom?");
		String nom = scanner.nextLine();
		System.out.println("Quel age as-tu?");
		int age = scanner.nextInt();
		//Pour consommer le retour a la ligne
		System.out.println("Quelle est ta taille(en cm)?");
		double taille = scanner.nextDouble();
		System.out.println("je m'appelle" +nom+",j'ai"+age+"ans et je mesure"+taille+"cm.");
		scanner.close();
	}
}

	
