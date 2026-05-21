//Armstrong Number
// ex. 371 having 3 digits 
// 3^3 + 7^3 + 1^3 == 371 then Armstrong 

import java.util.Scanner;
class ArmstrongNum{
	static int countDig(int n){
		int cnt=0;
		while(n>0){
			cnt++;
			n/=10;
		}
		return cnt;
	}
	static int findPower(int x,int y){
		int sum=1;
		while(y>0){
			sum=sum*x;
			y--;
		}
		return sum;
	}

	static boolean isArmstrong(int n){
		int dup=n;
		int digits = countDig(n);
		int sum=0;
		while(n>0){
			int rem = n%10;
			sum=sum+findPower(rem,digits);
			n/=10;
			}
		return dup==sum;
		}

	public static void main(String[] args) {
		int num;
		Scanner scanner = new Scanner(System.in);
		num = scanner.nextInt();
		String msg = isArmstrong(num)?"yes number is Armstrong":"Number is not Armstrong number";
		System.out.println(msg);
	}

}