import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ex.InvalidParameterException;
import ex.InvalidSQLException;

/**
 * スレッドの表示・削除を実行するサーブレット
 */
public class ChangeThreadFlagServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		
		Database database = Database.getInstance();// データベースのインスタンスを取得
		int threadId = 0; // スレッドのidを格納する変数
		int threadFlag = 0; // スレッドのflagを格納する変数
		int currentPageNumber = 1;// 現在のページ番号を格納する
		String condition = null; //検索条件を格納する変数
        String conditionType = null; //検索条件の対象を格納する変数
		
		try{
			//文字コードを設定
			request.setCharacterEncoding("UTF-8");
			
			//スレッドのidを取得
			String threadIdStr = request.getParameter("thId");
			
			//threadIdのnullチェックとint型変換
            if (threadIdStr == null || threadIdStr.isEmpty()) {
            	throw new InvalidParameterException("スレッドIDが指定されていません");
            }else {
            	// スレッドIDを整数に変換
                threadId = Integer.parseInt(threadIdStr);
            }
            
            //スレッドのflagを取得
            String threadFlagStr = request.getParameter("thFlag");
            
            //threadFlagのnullチェックと変換
            if(threadFlagStr == null || threadFlagStr.isEmpty()) {
            	throw new InvalidParameterException("スレッドのFlagを取得できませんでした");
            }else {
            	if(threadFlagStr.equals("1")) {
            		threadFlag = 0;
            	}else if(threadFlagStr.equals("0")) {
            		threadFlag = 1;
            	}else {
            		throw new InvalidParameterException("不正なthreadIdが送出されました");
            	}
            }
            
            //スレッドのflagを変更
            try {
            	database.chengeThFlag(threadFlag, threadId);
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
            
            //検索条件を取得
            condition = request.getParameter("condition");
            conditionType = request.getParameter("conditionType");
            
            if((condition == null || condition.isBlank() || conditionType == null || conditionType.isBlank()) == false) {
            	//検索の文字数チェック
	        	if((condition.getBytes("Shift_JIS").length) > 100) {
	        		throw new InvalidParameterException("文字数制限を超過しています");
	        	}
	        	//検索条件が正しいかチェック
	        	if((conditionType.equals("all") || conditionType.equals("title") || conditionType.equals("username") ||  conditionType.equals("description")) == false ) {
	        		throw new InvalidParameterException("不正な検索条件が入力されました");
	        	}
            }
            
            //スレッドを再表示
            if(condition != null && condition.length() > 0) {
            	//検索条件があるなら
            	response.sendRedirect("displayThreadsServlet?currentPageNumber=" + currentPageNumber + "&condition=" + condition + "&conditionType=" + conditionType);
            }else {
            	//検索条件がないなら
            	response.sendRedirect("displayThreadsServlet?currentPageNumber=" + currentPageNumber);
            }
            	
		}catch(InvalidParameterException e) {
			throw new ServletException(e.getMessage());
		}catch(ArithmeticException e) {
			throw new ServletException("不正な数値入力を検知しました");
		}
	}
}