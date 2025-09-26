import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ex.InvalidParameterException;
import ex.InvalidSQLException;
import ex.NoContentException;

/**
 * スレッドの作成処理を実行する
 */
public class CreateThreadServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		try {
			// 文字コードを設定
			request.setCharacterEncoding("UTF-8");
			
			// スレッド名・制作者名・スレッド説明文　の値を取得
			String thTitle = request.getParameter("thTitle");
			String thUsername = request.getParameter("thUsername");
			String thDescription = request.getParameter("thDescription");
			
			
			// ここで、入力された値のチェックを行う。
			if(thTitle == null || thTitle.isBlank()) {
				throw new NoContentException("注意：タイトルは空白のみにできません");
			}else {
				if(thTitle.getBytes("Shift_JIS").length > 100) {
					throw new InvalidParameterException("タイトルの文字数制限を超過しています");
				}
			}
			if(thUsername == null || thUsername.isBlank()) {
				thUsername = null;
			}else {
				if(thUsername.getBytes("Shift_JIS").length > 60) {
					throw new InvalidParameterException("ユーザー名の文字数制限を超過しています");
				}
			}
			if(thDescription == null || thDescription.isBlank()) {
				thDescription = null;
			}else {
				if(thDescription.getBytes("Shift_JIS").length > 600) {
					throw new InvalidParameterException("説明文の文字数制限を超過しています");
				}
			}
			
			// 値をDatabaseクラスのCreateThread()methodに渡す
			Database database = Database.getInstance();
			database.createThread(thTitle, thUsername, thDescription);
			
			response.sendRedirect("displayThreadsServlet?currentPageNumber=1");
			
		}catch(NoContentException e) {
			request.setAttribute("message", e.getMessage());
			request.getRequestDispatcher("createThread").forward(request, response);
		}catch(InvalidParameterException e) {
			throw new ServletException(e.getMessage());
		}catch(InvalidSQLException e) {
			throw new ServletException(e.getMessage());
		}
	}
}
