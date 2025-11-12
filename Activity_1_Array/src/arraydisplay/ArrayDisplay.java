package arraydisplay;

import java.util.Scanner;

public class ArrayDisplay {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int [] inputNum = new int [5];

		System.out.println("Enter 5 number");

		for(int inputCounter = 0; inputCounter < 5; inputCounter++) {
			System.out.print("Enter input for index " + inputCounter + ":");
			int newInput = input.nextInt();

			inputNum[inputCounter] = newInput;
		}

		input.close();

		System.out.println("You entered: ");
		for (int displayCounter = 0; displayCounter < 5; displayCounter++) {
			System.out.println(inputNum[displayCounter]);
		}

	}

}
