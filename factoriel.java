import java.util.Scanner;
public class factoriel {
	public static void main(String[] args){
		Scanner lecteur = new Scanner(System.in);
		System.out.print("Veuillez entrer un nombre entier positif :");
		int n=lecteur.nextInt();
	if (n<0){
		System.out.println("Erreur:Le nombre doit etre positif");
	}
	else {
		long fact=1;// on utilise 'long'car le factotiel grandit très vite
		for(int i=1;i<=n;i++){
			fact=fact*i;
		}
		System.out.println("le factoriel de "+n+"est:"+fact);
	}
	lecteur.close();
	}
}
	