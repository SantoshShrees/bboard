package ex;

//Exceptionを継承した独自例外
//スレッドやコメントのデータが見つからなかった場合を表すレベルの例外
public class BBSDataNotFoundException extends InvalidSQLException{
	public BBSDataNotFoundException(String message) {
		super(message);
	}
}