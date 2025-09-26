package ex;

//Exceptionを継承したパラメータの不足や無効をしめす独自例外
public class InvalidParameterException extends Exception{
	public InvalidParameterException(String message) {
		super(message);
	}
}