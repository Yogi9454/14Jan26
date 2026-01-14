package Day1;

import java.util.Scanner;

public class ReversNum {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the Number: ");
		int num = input.nextInt();
		
		
		int res = 0;
		
		while(num > 0) {
			
			int remainder = num % 10;
			res = res * 10 + remainder;
			num = num / 10;
			
		}
		System.out.println("Reversed Number is: " + res);
		
		
	}

}
