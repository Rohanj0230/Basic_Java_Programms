package Day1;

public class CheckStringPalimdrom {

	public static void main(String[] args) {

		String name = "madam";
		String rev = "";

		for (int i = name.length()-1; i >= 0; i--) {

			rev = rev + name.charAt(i);

		}
		System.out.println(rev);

		if (name.equals(rev)) {

			System.out.println("This is Palimdrom String " + rev);
		} else {
			System.out.println("This String is not Palimdom "+  rev);
		}

	}

}
