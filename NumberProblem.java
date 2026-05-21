/*

   	Write a  Java  program to find the maximum between two numbers.
    Write a  Java  program to find a maximum between three numbers.
    Write a  Java  program to check whether a number is negative, positive or zero.
    Write a  Java  program to check whether a number is divisible by 5 and 11 or not.
    Write a  Java  program to check whether a number is even or odd.

*/

import java.util.Scanner;

class NumberProblem{
	Scanner scanner = new Scanner(System.in);

	static void  maxofTwo(){
		int num1,num2;
		System.out.println("Enter the First Number:");
		num1 = scanner.nextInt();
		System.out.println("Enter the Second Number:");
		num2 = scanner.nextInt();
		if(num1>num2)
			System.out.println(num1 + "is greater");
		else
			System.out.println(num2 + "is greater");
	}

	static void  maxofThree(){
		int num1,num2,num3;
		System.out.println("Enter the First Number:");
		num1 = scanner.nextInt();
		System.out.println("Enter the Second Number:");
		num2 = scanner.nextInt();
		System.out.println("Enter the Third Number:");
		num3 = scanner.nextInt();

		int max = num1>num2 && num1>num3 ? num1 : num2>num3 ? num2 : num3;


		System.out.println("Maximum Number is :"+ max);

	}

	static void checkNumber(){

		int num;
		System.out.print("Enter the Number :");
		num = scanner.nextInt();
		if(num==0)
			System.out.println("Number is Zero");

		String msg = num>0 ? "Number is Positive":"Number is Negative";
		System.out.println(msg);
	}

	static void checkDivisibility(){
		int num;
		System.out.print("Enter the Number :");
		num = scanner.nextInt();

		if(num%5==0 && num%7==0){
			System.out.print("Number is divisible by both 5 and 7");
		}
		else if(num%5==0)
			System.out.print("Number is divisible by 5");
		else if (num%7==0)
			System.out.print("Number is divisible by 7");
		else 
			System.out.print("Number is not divisible by 5 and 7");
	}

	static void checkEvenOdd(){

		int num;
		System.out.print("Enter the Number :");
		num = scanner.nextInt();
		if(num%2==0)
			System.out.println("Number is Even Number ");
		else 
			System.out.println("Number is Odd Number ");

	}





	public static void main(String[] args) {
		int choice;
		System.out.println("Find Maximum Among Two Numbers");
		System.out.println("Find Maximum Among Three Numbers");
		System.out.println("Check a number is negative ,postive or zero");
		System.out.println("Check a Number is divisible by 5 and 11 or not");
		System.out.println("Check a number is even or odd");

		
		System.out.println("Enter the Choice");
		choice = scanner.nextInt();

		switch(choice){
		case 1 : maxofTwo(); break;
		case 2 : maxofThree(); break;
		case 3 : checkNumber();break;
		case 4 : checkDivisibility();break;
		case 5 : checkEvenOdd();break;
		default :
			System.out.println("Enter the valid choice!!!");

		}


	}
}