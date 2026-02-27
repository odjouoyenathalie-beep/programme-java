import java.util.Scanner;
public class maturite {
	public static void main (String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Entrer votre age");
		int age = sc.nextInt();
		
		if(age>=0 && age <18) {
			System.out.println("Vous etes mineur");
		} else if ( age>=18) {
			System.out.println("Vous etes majeurs");
		} else {
			System.out.println("Vous n'etes pas encore né");
		}
	}
}