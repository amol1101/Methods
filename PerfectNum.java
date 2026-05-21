//Find Perfect Number 
// sum of Factors of nnumber is eqaul to the number itself
// 15 = 1 ,3 ,5 = 1+3+5 == 15 then Perfect
import java.util.Scanner;
class PerfectNum{
	static int FactorSum(int n)
	{
	int sum=0;
	 for(int i=1;i<n/2;i++)
	 {
	 	if(n%i==0)
	 		sum =sum+i;
	 }

	 return sum;
	}
	public static void main(String[] args) {

		int num;
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the Num:");
		num = scanner.nextInt();

		int Newnum = FactorSum(num);

		String msg = Newnum==num?"Perfect Num":"Not a Perfect";
		System.out.println(msg);
	}
}