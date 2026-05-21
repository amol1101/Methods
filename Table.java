import java.util.Scanner;
class Table{
	static void table(int n){
		System.out.println("********Table********");
		for(int i=1;i<=10;i++){
			int tab = n*i;
			System.out.printf("%4d  *  %3d =%4d \n",n,i,tab);
		}

	}
	public static void main(String[] args) {
		int num,choice;
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the num:");
		num=scanner.nextInt();

		table(num);	

		System.out.println("--------------------");

		for(int i=1;i<=5;i++){
			table(i);
		}	
	}
}