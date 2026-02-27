import java.util.Scanner;
public class calculatrice {
	public static void main (String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("veuillez entrer deux entiers");
		int a =sc.nextInt();
		int b=sc.nextInt();
		
		System.out.println("Menu \n1-Addition \n2-Soustraction \n3-Multiplication \n4-Division ");
		System.out.println("veuillez choisir l'operation que vous désirez effectuer");
		int choix = sc.nextInt();
		
		if (choix ==1){
			int s = a+b;
			System.out.println("L'addition de " +a+ "et" +b+ "est:" +s);
		}else if (choix == 2) {
			int s = a-b;
			System.out.println("la soustration de " +a+ "et" +b+ "est :" +s);
		}else if (choix == 3){
			int s = a*b ;
			System.out.println("la multiplication de " +a+ "et" +b+ " est :" +s);
		}else if (choix == 4){
				
			if (b==0){
				System.out.println("Zéro au dénominateur \nNous ne pouvons pas effectuer cette opération");
			}else{
				float s=a/b;
							
				System.out.println("la division de " +a+ "et" +b+ " est :" +s);
			}
		}
		else {
			System.out.println("Numero incorrect");
		}
		sc.close();
	}
}



		