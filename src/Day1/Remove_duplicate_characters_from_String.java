package Day1;

public class Remove_duplicate_characters_from_String {

	public static void main(String[] args) {

		String name = "programming";
		String result = "";

		for (int i = 0; i < name.length(); i++) {

			char ch = name.charAt(i);

			if (result.indexOf(ch) == -1) {

				result = result + ch;
			}

		}
		System.out.println(result);
	}

}
