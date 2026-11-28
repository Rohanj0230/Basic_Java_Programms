package Day1;

public class ReversNumber {

	public static void main(String[] args) {

		int no = 123456;
		int rem = 0;
		int rev = 0;
		int temp=no;
		
		while (temp > 0) {
			rem = temp % 10;  //6
			rev = rev * 10 + rem;
			temp = temp / 10;

		}
		System.out.println(rev);
	}

}
