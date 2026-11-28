package Day1;

public class Count_occurrence_of_each_character_in_String {

	public static void main(String[] args) {

		String name = "Welcome to my channel";
		char ch = 'n';
		int count = 0;
		for (int i = 0; i < name.length(); i++) {

			if (ch == name.charAt(i)) {
				count++;
			}
		}
		System.out.println("check the count of char " + count);
	}

}
