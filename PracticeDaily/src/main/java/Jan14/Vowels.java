package Jan14;

import java.util.concurrent.ForkJoinPool;

public class Vowels {
	
	public static void main(String[] args) {
		
	

	String str = "HelloWorld";
	
	int vowels = 0, consonants = 0;
	
	for(char c: str.toLowerCase().toCharArray()) {
		if(Character.isLetter(c)) {
			if("aeiou".indexOf(c)!=-1)vowels++;
			else consonants++;
		}
	}
	
    System.out.println("Vowels:" + vowels +",Consonants:" + consonants); 
	
}
}
