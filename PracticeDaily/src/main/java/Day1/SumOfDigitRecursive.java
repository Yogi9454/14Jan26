package Day1;

public class SumOfDigitRecursive {
	
	public static void main(String[] args) {
		
		System.out.println(SumDigit(123));
		
		
	}
	
	static int SumDigit(int num) {
		if (num == 0)
		return 0;
		return (num % 10) + SumDigit(num/10);
			
		}
		
	}


