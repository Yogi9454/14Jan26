package Day1;

import java.util.Scanner;


public class ReverseString {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Enter The String for reversal: ");
		String name = input.next();
		
//		System.out.print("Enter The String for reversal: ");
//		String str = input.next();
//		
//		 String reverse = "";
//		 
//		 for(int i = name.length()-1; i >= 0; i--) {
//			 
//			 reverse = reverse + name.charAt(i);
//		 }
//		 
//		 System.out.print("Revesed String is : " + reverse);
//		
//		
//		
//
//}
	
	String reverseString = new StringBuilder(name).reverse().toString();
	
    	System.out.println(reverseString);
	
	
}

}



















