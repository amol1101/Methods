import java.util.Scanner;
class PrimeNum{

	static boolean isPrime(int n){
		if(n==0 || n==1)
			return false;

		for(int i=2;i<n;i++)
			if(n%i==0)
				return false;
	return true;
	}
	


	public static void main(String[] args) {
		int num;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the num:");
		num=scanner.nextInt();
       boolean yesOrno = isPrime(num);

       if(yesOrno)
       	System.out.print("Number is Prime...");
       else
       	System.out.print("Number is not Prime!!!!");

	}
}