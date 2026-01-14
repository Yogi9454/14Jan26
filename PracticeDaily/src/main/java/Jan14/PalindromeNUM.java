package Jan14;

import java.util.Iterator;

public class PalindromeNUM {
	
	public static void main(String[] args) 
	{
		int num = 501;
		
		int original = num;
		
		int res = 0;
		
		while(num>0)
		{
			int digit = num % 10;
			
			res = res * 10 + digit;
			
			num = num / 10;
			
			
			
		}
		if (original == res) {
			System.out.println("Palindrome");
			
		}else {
			System.out.println("Not Palindrome");
		}
		
		
		
		
		
	}

}
