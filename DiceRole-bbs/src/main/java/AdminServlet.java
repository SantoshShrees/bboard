import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ex.InvalidParameterException;

/**
 * 管理者のログインとログアウトを実行するサーブレットクラス
 */
public class AdminServlet extends HttpServlet{
	/**
	 * ログインとログアウトの処理を実行する
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		//文字コードを指定
		request.setCharacterEncoding("utf-8");
		
		String adminName = null; // 管理者名を格納する変数
		String password = null; // 管理者のログインパスワードを格納する変数
		String type = null; //ログインとログアウトを識別するための変数
		int loginFlag = 0; // ログイン状態か判別するための変数 0:ログアウト中 1:ログイン中
		
		try {
			//typeの取得
			type = request.getParameter("type");
			
			//typeのnullチェック
			if(type == null || type.isEmpty() || type.isBlank()) {
				throw new ServletException("ログイン状態を判別できませんでした<br>もう一度お試しください");
			}else {
				//ログインかログアウトか判別
				//ログインの場合
				if(type.equals("login")) {
					//入力された管理者名を取得
					adminName = request.getParameter("name");
					
					//adminNameのnullチェック
					if(adminName == null || adminName.isBlank()) {
						throw new InvalidParameterException("管理者名が正しく入力されていません");
					}else {
						if(adminName.getBytes("Shift_JIS").length > 20) {
							throw new InvalidParameterException("管理者名の文字数制限を超過しています");
						}
					}
					
					//入力されたパスワードを取得
					password = request.getParameter("password");
					
					//passwordのnullチェック
					//adminNameのnullチェック
					if(password == null || password.isBlank() ) {
						throw new InvalidParameterException("パスワードが正しく入力されていません");
					}else{
						if(password.getBytes("Shift_JIS").length > 40) {
							throw new InvalidParameterException("パスワードの文字数制限を超過しています");
						}
					}
					
					//管理者名とパスワードが正しいか確認
					Admin.loginAdmin(adminName, password);
					
				//ログアウトの場合
				}else if(type.equals("logout")){
					//ログアウトを実行
					Admin.logoutAdmin();
					
				//不正な値が入力された場合
				}else {
					throw new ServletException("不正な接続が確認されました<br>正規の方法で接続してください");
				}
			}
			
			//loginFlagの取得
			loginFlag = Admin.getLoginFlag();
			
			// レスポンス情報とスレッドIDをリクエスト属性に追加
			request.setAttribute("loginFlag", loginFlag);
			
			// 結果をJSPに転送して表示
	        request.getRequestDispatcher("admin").forward(request, response);
			
		}catch(InvalidParameterException e) {
			request.setAttribute("message", e.getMessage());
			request.getRequestDispatcher("admin").forward(request, response);
		}
	}
	
	/**
	 * admin.jspへのアクセス時にログインしているか判別する
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		int loginFlag = 0; // ログイン状態か判別するための変数 0:ログアウト中 1:ログイン中
		
		try{
			//文字コードを指定
			request.setCharacterEncoding("utf-8");
			
			//loginFlagの取得
			loginFlag = Admin.getLoginFlag();
			
			// レスポンス情報とスレッドIDをリクエスト属性に追加
			request.setAttribute("loginFlag", loginFlag);
			
			// 結果をJSPに転送して表示
	        request.getRequestDispatcher("admin").forward(request, response);
		
		}catch(ServletException e) {
			throw new ServletException("管理者ログイン画面への不正な初回接続が確認されました<br>正規の方法で接続してください");
		}
	}
}