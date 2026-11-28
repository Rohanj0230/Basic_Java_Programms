package Day1;

public class Check_Prime_Number {

	public static void main(String[] args) {

		int no = 2;
		int count = 0;

		for (int i = 1; i <= no; i++) {

			if (no % i == 0) {
				count++;
			}
			if(count==2) {
				System.out.println("This is prime Number "+no);
			}
			else {
				System.out.println("This is not Prime Number "+no);
			}
			

			
		}
		
	}
}