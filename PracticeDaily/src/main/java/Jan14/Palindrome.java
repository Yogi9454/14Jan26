package Jan14;


public class Palindrome {
	
	public static void main(String[] args) 
	{
		String rev = "madam4";
		
		String revString = new StringBuilder(rev).reverse().toString();
		
		System.out.println(revString.equals(rev));
		
		

		
	}
}
