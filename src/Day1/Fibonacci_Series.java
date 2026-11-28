package Day1;

public class Fibonacci_Series {

	public static void main(String[] args) {

		int a = 0;
		int b = 1;
		int c = 0;

		for (int i = 0; i < 10; i++) {
			System.out.println(a);
			c = a + b; // 1
			a = b;
			b = c;
		
		}

	}

}
