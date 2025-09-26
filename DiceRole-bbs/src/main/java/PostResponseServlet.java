import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ex.InvalidParameterException;
import ex.InvalidSQLException;

/**
 * コメントの投稿処理を行うサーブレットクラス
 */
public class PostResponseServlet extends HttpServlet{
	/**
	 * HTTP POSTリクエストを処理する
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		//文字コードを設定
		request.setCharacterEncoding("UTF-8");
			
		// Databaseクラスのインスタンスを取得
		Database database = Database.getInstance();
		
		// コメントの文章・投稿者名・スレッドidの値を取得
		String resContent = request.getParameter("resContent");
		String resUsername = request.getParameter("resUsername");
		String threadIdStr = request.getParameter("threadId");
			
		// threadIdを整数に変換して格納する変数
		int threadId = 0;
		
		try {
			// resUsername(ユーザー名)のnullチェック
			if(resUsername == null || resUsername.isBlank()) {
				resUsername = null;
			}else {
				if(resUsername.getBytes("Shift_JIS").length > 60) {
					throw new InvalidParameterException("ユーザー名の文字数制限を超過しています");
				}
			}
			
			// threadIdStr(スレッドID)のnullチェックと整数変換
			if(threadIdStr == null || threadIdStr.isBlank()) {
				throw new InvalidParameterException("不正な値の入力を検知しました");
			}else {
				threadId = Integer.parseInt(threadIdStr);
			}
			
			// resContent(コメント)のnullチェック
			if(resContent == null || resContent.isBlank()) {
				response.sendRedirect("displayResponsesServlet?&currentPageNumber=1&threadId=" + threadId + "&eMes=ze");
			}else {
				//コメントの文字数チェック
				if(resContent.getBytes("Shift_JIS").length > 1000) {
					throw new InvalidParameterException("コメントの文字数制限を超過しています");
				}else {
					// コメントを対応するスレッドに追加
					database.postResponse(resContent, resUsername, threadId);
					
					response.sendRedirect("displayResponsesServlet?&currentPageNumber=1&threadId=" + threadId);
				}
			}
		}catch(InvalidSQLException e) {
			throw new ServletException(e.getMessage());
		}catch(InvalidParameterException e) {
			throw new ServletException(e.getMessage());
		}catch(NumberFormatException e) {
			throw new ServletException("不正な値を検知しました");
		}
	}
}