package ex;

//InvalidParamterExceptionを継承した独自例外
//空文字入力を表す詳細レベルのアプリケーション例外
public class NoContentException extends InvalidParameterException{
	//エラーメッセージのみ渡すconstructor
	public NoContentException(String message) {
		super(message);
	}
}
