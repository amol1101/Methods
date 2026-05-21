
/*
 Write a Java program to print all natural numbers from 1 to n. - using while loop
    Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop
    Write a Java program to print all alphabets from a to z. - using while loop
    Write a Java program to print all even numbers between 1 to 100. - using while loop
    Write a Java program to print all odd numbers between 1 to 100.
    Write a Java program to find the sum of all natural numbers between 1 to n.
    Write a Java program to find the sum of all even numbers between 1 to n.

    Write a Java program to find the sum of all odd numbers between 1 to n.
    Write a Java program to print a multiplication table of any number.
   Write a Java program to count the number of digits in any number.
    Write a Java program to find the first and last digit of any number.
    Write a Java program to find the sum of the first and last digit of any number.
   
    Write a Java program to calculate the sum of digits of any number.
    Write a Java program to calculate the product of digits of any number.

   Write a Java program to enter any number and print its reverse.
  
  Write a Java program to enter any number and check whether the number is palindrome or not.

*/
import java.util.Scanner;
class Example3 
{	
	static void printNatural(int num){
	
		int i=1;
		while(i<=num){
			System.out.print(i++ + "  ");
		}

	}

	static void printAlphabet(int num){
	
		int i=1;
		while(i<=num){
			System.out.print((char)(64+i++) + "  ");
		}
	} 

	static void printEven(int num){

		System.out.print("Evem Number:");
		int i=1;
		while(i<=num){
			if(i%2==0)
			System.out.print(i++ + "  ");
		}

	} 

	static void printOdd(int num){

		

		System.out.print("Odd Numbers:");
		int i=1;
		while(i<=num){
			if(i%2==1)
			System.out.print(i++ + "  ");

		}
	}

	static void sumOfNatural(int num){
		
		int sum=0;
		int i=1;
		while(i<=num){
			sum=sum+i;
			i++;
		}

			System.out.println("Sum Of Natural Number :"+sum);
	}

	static void sumOfEven(int num){
		
		int sum=0;
		int i=1;
		while(i<=num){
			if(i%2==0)
				sum+=i;
			System.out.print("Sum of Even Number : "+ sum);
		}
	}

	static void sumOfOdd(int num){
		
		int sum=0;
		int i=1;
		while(i<=num){
			if(i%2==1)
				sum+=i;
			System.out.print("Sum of Odd Number : "+ sum);
		}

	}

	static void multipliTable(int num){
		
		System.out.println("----Multiplication Table----");
		for(int i=1;i<=10;i++){
			System.out.println(num + "*" + i + " = " + (i*num));
		}

	}

	static void countDigits(int num){
		
		int count=0;
		while(num>0){
			num/=10;
			count++;
		}
		System.out.println("Number of Digits Are:"+count);
	}

	static void findFirstLast(int num){
		
		int last=num%10;
		int first=0;
		while(num>0){
			first=num%10;
			num/=10;
		}
		System.out.println("First Number"+first+"Last Number"+last);

	}

	static void sumOfFirstLast(int num){
		
		int first=0;
		int last=num%10;
		while(num>0){
		 first=num%10;
			num/=10;
		}
		System.out.println("Sum Of First and Last Digits:"+(first+last));

	}

	static void sumOfDigits(int num){
		
		int sum=0;
		while(num>0){
			int rem=num%10;
			sum=sum+rem;
			num/=10;
		}
		System.out.println("Sum Of Digits:"+sum);

	}

	static void productOfDigits(int num){
	
		int prod=1;
		while(num>0){
			int rem=num%10;
			prod=prod*rem;
			num/=10;
		}
		System.out.println("Product Of Digits:"+prod);

	}

	static void revNum(int num){
		System.out.println("Reverse Num");
		int rev=0;
		while(num>0){
			int rem=num%10;
			rev = rev*10+rem;
			num/=10;
		}

		System.out.println(rev);
	}

	static void checkPalindrome(int num){
	
		int dup=num;
		int rev=0;
		while(num>0){
			int rem=num%10;
			rev = rev*10+rem;
			num/=10;
		}
		String msg = rev==dup?"It is Palindrome":"It is not a Palindrome";
		System.out.println(msg);
	}

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int choice;
		System.out.println("*******--Menu--*******");
		System.out.println("1.Print All Natural Number 1 to n");
		System.out.println("2.Print All Alphabet(a-z");
		System.out.println("3.Print All Even Number 1 to n");
		System.out.println("4.Print All Odd Number 1 to n");
		System.out.println("5.Sum of All Natural Number 1 to n ");
		System.out.println("6.Sum of All Even Number 1 to n");
		System.out.println("7.Sum of All odd Number 1 to n");
		System.out.println("8.Print Multiplication Table of Number ");
		System.out.println("9.Count the number of Digit in n");
		System.out.println("10.Find First And Last Digit of n");
		System.out.println("11.Sum of First and Last Number ");
		System.out.println("12.Sum of Digits oF Any Number");
		System.out.println("13.Products of Digits oF Any Number");
		System.out.println("14.Print the Reverse of a number");
		System.out.println("15.Check a number is palindrome or not");


	
		char msg;
	do{
		System.out.println("Enter the Choice:");
		choice = scanner.nextInt();

		System.out.println("Enter the Number:");
		int num = scanner.nextInt();
		
		switch(choice){
		case 1: printNatural(num);break;
		case 2: printAlphabet(num);break;
		case 3: printEven(num);break;
		case 4: printOdd(num);break;
		case 5: sumOfNatural(num);break;
		case 6: sumOfEven(num);break;
		case 7: sumOfOdd(num);break;
		case 8: multipliTable(num);break;
		case 9: countDigits(num);break;
		case 10: findFirstLast(num);break;
		case 11: sumOfFirstLast(num);break;
		case 12: sumOfDigits(num);break;
		case 13: productOfDigits(num);break;
		case 14: revNum(num);break;
		case 15:	checkPalindrome(num);break;
		default :
			System.out.println("Enter the valid Choice !!!!");
		}

		System.out.println("Do you want to continue.. yes or no");
		 msg = scanner.next().charAt(0);


	}while(true);




	}
}

