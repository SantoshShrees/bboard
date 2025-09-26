import java.rmi.ServerException;

import ex.InvalidParameterException;

/**
 * 管理者の情報を管理・保存するクラス
 */
public class Admin{
	private static final String name = "DiceDrain"; // 管理者名
	private static final String password = "WishYourLuck"; // ログインパワード
	private static int loginFlag = 0; // ログインを識別するフラッグ（0はログアウト状態、1はログイン状態）
	
	/**
	 * 管理者名が正しいか比較するメソッド
	 * @param n 入力された管理者名
	 * @return boolean 変数nがクラス変数nameの値と等しいかを表す
	 */
	private static boolean checkName(String n) {
		return n.equals(name);
	}
	
	/**
	 * パスワードが正しいか比較するメソッド
	 * @param p 入力されたパスワード
	 * @return boolean 変数pがクラス変数passwordの値と等しいかを表す
	 */
	private static boolean checkPassWord(String p) {
		return p.equals(password);
	}
	
	/**
	 * 管理者のログイン
	 * @param n 入力された管理者名
	 * @param p 入力されたパスワード
	 * @throws ServerException
	 */
	public static void loginAdmin(String n, String p)throws InvalidParameterException {
		if(checkName(n)) {
			if(checkPassWord(p)) {
				loginFlag = 1;
			}else {
				throw new InvalidParameterException("パスワードが間違っています");
			}
		}else {
			throw new InvalidParameterException("管理者名が間違っています");
		}
	}
	
	/**
	 * 管理者のログアウト
	 */
	public static void logoutAdmin() {
		if(loginFlag == 1) {
			loginFlag = 0;
		}
	}
	
	/**
	 * loginFlagの取得
	 * @return ログインを識別する値を返すgetter
	 */
	public static int getLoginFlag() {
		return loginFlag;
	}
}