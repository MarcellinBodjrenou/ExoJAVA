import java.util.Scanner;
public class demande_affich{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Entrer votre prénom :");
		String prenom=sc.nextLine();
		System.out.println("Entrer votre age :");
		int age=sc.nextInt();
		System.out.println("Bienvenu "+prenom+", vous avez "+age+" ans.");
	}
}