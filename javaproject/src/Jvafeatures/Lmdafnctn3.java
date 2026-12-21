package Jvafeatures;

interface lamda {

	String welcome(String firstname, String Lastname);
}

public class Lmdafnctn3 {

	public static void main(String[] args) {
		System.out.println("main method stared");
		lamda l1 = (firstname, Lastname) -> {
			String names = firstname + Lastname;
			return names;
		};
		l1.welcome("Rakhiii", " papa");

		System.out.println(" the given name is :" + l1.welcome("rakhii", "papa"));
		System.out.println("main method ended");

	}

}
