package Jan14;



public class ReverseString {
	
	
	public static void main(String[] args) 
	{
		String nameString = "Yogesh Shete";
		
		String stringBuilder = new StringBuilder(nameString).reverse().toString();
		
		 System.out.println(stringBuilder);

	}
     	
	

}
