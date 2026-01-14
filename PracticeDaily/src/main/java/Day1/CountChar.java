package Day1;

public class CountChar {
	
	public static void main(String[] args) {
		
		String nameString = "YOGESH";
		
		int vowels = 0, consonants = 0;
		
		nameString = nameString.toLowerCase();
		
		for(char c : nameString.toCharArray()){
			if(c >= 'a' || c <= 'z') {
				if(c == 'a' || c == 'e' || c =='i' || c == 'o' || c== 'u')
					vowels++;
			}else {
				consonants++;
			}
			
		}
		System.out.println("Vowels " + vowels);
		System.out.println("Consonants " + consonants);
		
	}
       

}
