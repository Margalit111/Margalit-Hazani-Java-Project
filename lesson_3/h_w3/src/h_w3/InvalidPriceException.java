package h_w3;

public class InvalidPriceException extends Exception{
	public InvalidPriceException(String message, int position) {
        super(message + "not valid char " + position);
    }
}
