package h_w3;

public class InvalidFormatException extends Exception{
	public InvalidFormatException(String message, int position) {
        // קריאה למחלקת האם (Exception) עם ציון המיקום כפי שנדרש במשימה
        super(message + " not valid " + position);}
}
