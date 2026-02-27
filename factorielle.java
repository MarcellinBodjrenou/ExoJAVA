import java.util.Scanner;
public class facto{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Entrer le nombre");
		int nbr=sc.nextInt();
		if (nbr<0){
			System.out.println("Svp, entrer un nombre positive");
		}else{
			int init=1;
			for (int i=1;i<=nbr;i++){
			init=init*i;
			System.out.println(nbr+"!="+init);
			}
		}
	}
}