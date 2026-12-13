package assignment6;

import java.util.InputMismatchException;
		
public class CustomInputMismatchException extends InputMismatchException {
	public CustomInputMismatchException() {
		super("Input error. Try again");
	}
}
		


