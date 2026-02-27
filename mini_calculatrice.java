import java.util.Scanner;
public class mini_calculatrice{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Entrer le nombre 1");
		int nbr1=sc.nextInt();
		System.out.println("Entrer le nombre 2");
		int nbr2=sc.nextInt();
		System.out.println("Quelle operation vous voulez fait : + x - ÷");
		String oper=sc.nextLine();
		while(!oper.equals("+") && !oper.equals("-") && !oper.equals("x") && !oper.equals("/") && !oper.equals("q")){
			System.out.println("Svp entrer + pour addition, - pour soustration, x pour multiplication, / pour division ou q pour quitter");
			oper=sc.nextLine();
		}
		if (oper.equals("+")){
			long sum=nbr1+nbr2;
			System.out.println(nbr1+" + "+nbr2+" = "+sum);
		}else if(oper.equals("-")){
			long soust=nbr1-nbr2;
			System.out.println(nbr1+" - "+nbr2+" = "+soust);
		}else if(oper.equals("x")){
			long multp=nbr1*nbr2;
			System.out.println(nbr1+" x "+nbr2+" = "+multp);
		}else if(oper.equals("/")){
			if (nbr2==0){
				System.out.println("Error !, On ne peut pas diviser un nombre par 0");
			}else{
				double div=nbr1/nbr2;
				System.out.println(nbr1+" ÷ "+nbr2+" = "+div);
			}
			
		}else{
			System.out.println("Bye!!");
		}
	}
}