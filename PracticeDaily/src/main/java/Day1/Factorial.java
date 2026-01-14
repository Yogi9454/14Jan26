package Day1;

import java.util.Iterator;
import java.util.Scanner;

public class Factorial {
	
	public static void main(String[] args) {
	Scanner inputScanner = new Scanner(System.in);
	System.out.print("Enter The Number: ");
	long num = inputScanner.nextLong();
	
	long fact = factorial(num);
	
	System.out.println(fact);
	
		
		
		
	}
	
	public static long  factorial(long num) {
		long ans = 1;
		
		for(int i= 2; i<= num;i++) {
			ans = ans*i;
		}
		
		return ans;
		
	}
	
	

}













