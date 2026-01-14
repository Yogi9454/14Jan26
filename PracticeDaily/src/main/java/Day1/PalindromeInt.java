package Day1;


import java.security.PublicKey;
import java.util.Scanner;

import javax.naming.spi.DirStateFactory.Result;

public class PalindromeInt {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Please enter the Number: ");
		int num = input.nextInt();
		
		int original = num;
		
		int reverse = reversedNum(num);
		
		if(original == reverse) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		
	}
	
	 public static int  reversedNum(int num) {
		 
		 int result = 0;
		 
		 while(num > 0) {
			 int remainder = num % 10;
			 result = result * 10 + remainder;
			 num = num / 10;
			 
		 }
		 		 
		 return result;
		
	}
}
