package ex;

//Exceptionを継承した独自例外
//SQLが実行できなかった場合を表すカテゴリーレベルの例外
public class InvalidSQLException extends Exception{
	//メッセージだけ渡すconstructor
	public InvalidSQLException(String message) {
		super(message);
	}
}