/*
Ex No 1:
Create a menu-driven Java program that takes an integer input from the user and performs operations based on the following menu:
Digit Stats: Count the total number of digits.
Boundary Sum: Find the sum of the first and last digits.
Digit Arithmetic: Calculate both the Sum and Product of all digits.
Mirror Check: Reverse the number and check if it is a Palindrome.
Math Facts: Find the Factorial of the number and list all its Factors.
Exit
*/

import java.util.Scanner;
class Example1 {
	static void digitStats(int num)
	{
		int count=0;
		while(num>0){
			num=num/10;
			count++;
		}
		System.out.print("The total digits are:"+count);

	}

	static void boundrySum(int num)
	{
		int rem=0;
		int last=num%10;
		while(num>0){
			 rem=num%10;
			num/=10;
		}
		int sum =last+rem;
		System.out.print("boundry sum is:"+sum);
	}

	static void digitArithmatic(int num)
	{
		int sum=0;
		int product=1;

		while(num>0){
			int last = num%10;
			sum=sum+last;
			product = product*last;
			num=num/10;
		}

	}

	static void mirrorCheck(int num)
	{
		int rev=0;
		int dup=num;
		while(num>0){
			int last=num%10;
			rev=rev*10+last;
			num=num/10;
		}
		if(dup==rev)
			System.out.print("Numbr is Palindrome");
		else 
			System.out.print("Numbr is not Palindrome");


	}

	static void MathFacts(int num)
	{
		int fact=1;

		for(int i=num;i>=1;i--){
			fact=fact*i;
		}
		System.out.println("Factorial of a num is:"+fact);
		System.out.println("Factors Are:");

		for(int i=1;i<=num;i++){
			if(num%i==0){
				System.out.println(i);	    
		}
	   }

	}

	public static void main(String[] args)
	 {
		int num,choice;
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("*****Menu*****");
		System.out.println("1.Digit Stats");
		System.out.println("2.Boundary Sum:");
		System.out.println("3.Digit Arithmetic");
		System.out.println("4.Mirror Check:");
		System.out.println("5.Math Facts");
		System.out.println("-----------------------------");
		System.out.println("Enter the number:");
		num = scanner.nextInt();
		System.out.println("Enter the choice");

		choice = scanner.nextInt();	
		

		switch(choice)
		{
		case 1 :digitStats(num);break;
		case 2:boundrySum(num);break;
		case 3 :digitArithmatic(num);break;
		case 4 :mirrorCheck(num);break;
		case 5 :MathFacts(num);break;
		}

	}



}


