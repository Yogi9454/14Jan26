package Day1;

public class PalindromeString {

	public static void main(String[] args) {
		
		String str = "madamm";
		
		String reversedString = new StringBuilder(str).reverse().toString();
		
		if (str.equals(reversedString)) {
			System.out.println("Palindrome");
			
		}else {
			System.out.println("Not Palindrome");
		}
		
		
		
	}
     
	
}
