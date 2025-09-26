import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ex.InvalidParameterException;
import ex.InvalidSQLException;

/**
 * コメントの表示・削除を実行するサーブレット
 */
public class ChangeResponseFlagServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		
		Database database = Database.getInstance();// データベースのインスタンスを取得
		int responseId = 0; // コメントのidを格納する変数
		int responseFlag = 0; // コメントのflagを格納する変数
		int currentPageNumber = 1;// 現在のページ番号を格納する
		int threadId = 0; // スレッドIDを格納する変数
		
		try {
			//文字コードを設定
			request.setCharacterEncoding("UTF-8");
			
			//スレッドのidを取得
			String threadIdStr = request.getParameter("threadId");
			
			//threadIdのnullチェックとint型変換
            if (threadIdStr == null || threadIdStr.isEmpty()) {
            	throw new InvalidParameterException("スレッドIDが指定されていません");
            }else {
            	// スレッドIDを整数に変換
                threadId = Integer.parseInt(threadIdStr);
            }
            
            //コメントのidを取得
            String responseIdStr = request.getParameter("resId");
            
            //responseIdのnullチェックをint型変換
            if (responseIdStr == null || responseIdStr.isEmpty()) {
            	throw new InvalidParameterException("レスポンスIDが指定されていません");
            }else {
            	// コメントのIDを整数に変換
                responseId = Integer.parseInt(responseIdStr);
            }
            
            //コメントのflagを取得
            String responseFlagStr = request.getParameter("resFlag");
            
            //responseFlagのnullチェックをint型変換
            if(responseFlagStr == null || responseFlagStr.isEmpty()) {
            	throw new InvalidParameterException("responseFlagを取得できませんでした");
            }else {
            	//現在のフラグを逆に変換する
            	if(responseFlagStr.equals("1")) {
            		responseFlag = 0;
            	}else if(responseFlagStr.equals("0")) {
            		responseFlag = 1;
            	}else {
            		throw new InvalidParameterException("不正なresponseIdが送出されました");
            	}
            }
            
            //コメントのflagを変更
            try {
            	database.chengeResFlag(responseFlag, responseId, threadId);
            }catch(InvalidSQLException e) {
            	throw new InvalidParameterException(e.getMessage());
            }
            
            //現在ページ数を取得
			String pageNumberStr = request.getParameter("currentPageNumber");
			
			//pageNumberStrのnullチェック
            if(pageNumberStr == null || pageNumberStr.isEmpty()) {
            	throw new InvalidParameterException("現在のページ番号が指定されていません");
            }else {
            	currentPageNumber = Integer.parseInt(pageNumberStr);
            }
			
            //コメントを再表示
			response.sendRedirect("displayResponsesServlet?currentPageNumber=" + currentPageNumber + "&threadId=" + threadId);
			
		}catch(InvalidParameterException e) {
			throw new ServletException(e.getMessage());
		}catch(NumberFormatException e) {
			throw new ServletException("不正な数値入力を検知しました");
		}
	}
}