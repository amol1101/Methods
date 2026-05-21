/*
Ex No 2:
Write a menu-driven program that focuses on
 manipulating the positions of digits within a number.
Positional Search: Find the Second Last digit
 and the Second Digit from the left.
The Shift (Left to Right): Move the first digit
 to the end 
The Shift (Right to Left): Move the
 last digit to the front 
Append Logic: Take a second number from the 
user and append it to the first 
Armstrong Check: Check if the
 number is an Armstrong Number 
Exit
*/

import java.util.Scanner;
class Example2{
	static void positionalSearch(int num){

	}

	static void LR_Shift(int num){
		
	}

	static void RL_Shift(int num){
		
	}

	static void appendNums(int num){
		
	}

	static void armstrongNum(int num){
		int dup =num;
	    int sum =0;
	   while(num>0){
	   	int last= num%10;
	   	 sum=sum+(last*last*last);
	   	 num=num/10;
	   } 
	   if(sum==dup)  
	   	System.out.print("Given num is Armstrong Number");
	   else
	   	System.out.print("Given num is not Armstrong Number");
	}



	public static void main(String[] args) {
		int num,choice;
		Scanner scanner = new Scanner(System.in);
		System.out.print("ENTER THE NUM");
		num = scanner.nextInt();

	
		
		System.out.println("*****Menu*****");
		System.out.println("1.Positional Search");
		System.out.println("2.The Shift(Left to Right");
		System.out.println("3.The Shift(Right to Left");
		System.out.println("4.Append Logic");
		System.out.println("5.Armstrong Number");
		System.out.println("6.Exit");
		System.out.println("-----------------------------");

		System.out.println("Enter the choice");

		choice = scanner.nextInt();	
		

		switch(choice)
		{
		case 1 :positionalSearch(num);break;
		case 2:LR_Shift(num);break;
		case 3 :RL_Shift(num);break;
		case 4 :appendNums(num);break;
		case 5 :armstrongNum(num);break;
		default : 
			System.out.print("--------Exit--------");
			exit;
		}



		
		
		
	}
}