import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ex.BBSDataNotFoundException;
import ex.InvalidParameterException;
import ex.InvalidSQLException;

/**
 *  スレッドを表示するサーブレットクラス
 */
public class DisplayThreadsServlet extends HttpServlet {

    /**
     *  HTTP GETリクエストを処理するメソッド
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Database database = Database.getInstance();// データベースのインスタンスを取得
        ArrayList<Thread> threads = null; // スレッドのリストを格納する変数
        int currentPageNumber = 1;// 現在のページ番号を格納する
        int maxPageNumber = 1; //最大のページ番号を取得する変数
        String condition = null; //検索条件を格納する変数
        String conditionType = null; //検索条件の対象を格納する変数
        int loginFlag = 0; // ログイン状態か判別するための変数 0:ログアウト中 1:ログイン中
        
        try {
            // リクエストから現在のページ番号を取得
            String pageNumberStr = request.getParameter("currentPageNumber");
            
            //pageNumberStrのnullチェック
            try {
            	if(pageNumberStr == null || pageNumberStr.isBlank()) {
            		throw new InvalidParameterException("現在のページ番号が指定されていません");
            	}else {
            		currentPageNumber = Integer.parseInt(pageNumberStr);
            	}
            }catch(InvalidParameterException e) {
            	throw new ServletException(e.getMessage());
            }catch (NumberFormatException e) {
            	throw new ServletException("不正な値の入力を検知しました");
            }
            
            //検索条件を取得
            condition = request.getParameter("condition");
            conditionType = request.getParameter("conditionType");
            
            //nullチェック
            if(condition == null || condition.isBlank() || conditionType == null || conditionType.isBlank()) {
            	condition = null;
            	conditionType = null;
            }else {
            	try {
            		//検索の文字数チェック
            		if((condition.getBytes("Shift_JIS").length) > 100) {
            			throw new InvalidParameterException("文字数制限を超過しています");
            		}
            	
            		//検索条件が正しいかチェック
            		if((conditionType.equals("all") || conditionType.equals("title") || conditionType.equals("username") ||  conditionType.equals("description")) == false ) {
            			throw new InvalidParameterException("不正な検索条件が入力されました");
            		}
            	}catch(InvalidParameterException e) {
            		throw new ServletException(e.getMessage());
            	}
            }
            
            //最大ページ数を求める
			maxPageNumber = database.getMaxDisplayNumber(condition, conditionType);
			
			//ページ数が異常値になっていないか確認と修正
			if(currentPageNumber < 1) {
				//1ページ目より小さいときは1ページ目を参照
				currentPageNumber = 1;
			}
			if(currentPageNumber > maxPageNumber) {
				//最大ページ数より大きい時は最大ページを参照
				currentPageNumber = maxPageNumber;
			}
            
            //ログインチェック
            loginFlag = Admin.getLoginFlag();
            
            // データベースからスレッド情報を取得 (currentページ目、検索条件)
            threads = database.getThreads(currentPageNumber, condition, conditionType);
            //threadsのnullチェック
            if(threads.size() == 0) {
            	throw new InvalidSQLException("スレッドが見つかりませんでした");
            }
            
            // スレッド情報をリクエストの属性に追加
            request.setAttribute("threads", threads);
            request.setAttribute("currentPageNumber", currentPageNumber);
            request.setAttribute("maxPageNumber", maxPageNumber);
            request.setAttribute("condition", condition);
            request.setAttribute("conditionType", conditionType);
            request.setAttribute("loginFlag", loginFlag);
            // 結果をJSPに転送して表示
            request.getRequestDispatcher("displayThreads").forward(request, response);
            
        }catch(BBSDataNotFoundException e) {
        	throw new ServletException(e.getMessage());
        }catch(InvalidSQLException e) {
        	request.setAttribute("nullThreadMessage", e.getMessage());
        	request.setAttribute("currentPageNumber", currentPageNumber);
            request.setAttribute("maxPageNumber", maxPageNumber);
            request.setAttribute("condition", condition);
            request.setAttribute("conditionType", conditionType);
            request.setAttribute("loginFlag", loginFlag);
            // 結果をJSPに転送して表示
            request.getRequestDispatcher("displayThreads").forward(request, response);
        }
    }
}
