public class admis{
	public static void main(String[] args){
		long note1=20,note2=20,note3=20;
		long moy=(note1+note2+note3)/3;
		if (moy < 10){
			System.out.println("Refusé");
		}else{
			System.out.println("Admis");
		}
	}
}