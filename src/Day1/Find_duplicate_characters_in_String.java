package Day1;

public class Find_duplicate_characters_in_String {

	public static void main(String[] args) {

		String name = "Rhhohan";
		char ch = 0;

		for (int i = 0; i < name.length(); i++) {

			ch = name.charAt(i);

			if (name.indexOf(ch) != name.lastIndexOf(ch)) {

				if (name.indexOf(ch) == i) {

					System.out.println(ch);
				}

			}

		}

	}

}
