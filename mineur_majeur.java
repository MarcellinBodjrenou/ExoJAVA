import java.util.Scanner;
public class mineur_majeur{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Entrer votre age :");
		int age=sc.nextInt();
		if (age < 18){
			System.out.println("Vous êtes mineur");
		}else{
			System.out.println("Vous êtes majeur");
		}
	}
}