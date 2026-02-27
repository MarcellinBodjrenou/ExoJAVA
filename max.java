import java.util.Scanner;
public class min{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Entrer le nombre 1");
		int nbr1=sc.nextInt();
		System.out.println("Entrer le nombre 2");
		int nbr2=sc.nextInt();
		if (nbr1<nbr2){
			System.out.println("Le plus grand nombre est : "+nbr2);
		}else{
			System.out.println("Le plus grand nombre est : "+nbr1);
		}
	}
}