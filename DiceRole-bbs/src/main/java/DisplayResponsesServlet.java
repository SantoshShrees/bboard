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
 *  コメントを表示するサーブレットクラス
 */
public class DisplayResponsesServlet extends HttpServlet {

    /**
     *  HTTP GETリクエストを処理するメソッド
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Database database = Database.getInstance();// データベースのインスタンスを取得
        ArrayList<ResponseData> responses = null; // レスポンスのリストを格納する変数
        int currentPageNumber = 1; // 現在のページ番号を格納する変数
        int maxPageNumber = 1; //最大のページ番号を取得する変数
        int threadId = 0; // スレッドIDを格納する変数
        String thTitle = null; // スレッドのタイトルを格納する変数
        String thDescription = null; // スレッドの説明文を格納する変数
        int loginFlag = 0; // ログイン状態か判別するための変数 0:ログアウト中 1:ログイン中
        String eMes = null; // コメントの入力エラーの有無を識別する変数
        int resNum = 0; // コメントの件数を格納する変数
        
        try {
        	//リクエストからページ番号を取得
        	String pageNumberStr = request.getParameter("currentPageNumber");
        	
        	//pageNumberStrのnullチェック
        	if(pageNumberStr == null || pageNumberStr.isBlank()) {
        		throw new InvalidParameterException("現在のページ番号が指定されていません");
        	}else {
        		//現在ページを整数に変換
            	currentPageNumber = Integer.parseInt(pageNumberStr);
            }
        	
        	// リクエストからスレッドIDを取得
            String threadIdStr = request.getParameter("threadId");
            
            //threadIdのnullチェックとint型変換
            if (threadIdStr == null || threadIdStr.isBlank()) {
            	throw new InvalidParameterException("スレッドIDが指定されていません");
            }else {
            	// スレッドIDを整数に変換
                threadId = Integer.parseInt(threadIdStr);
            }
            
            
            
            //最大ページ数を求める
			maxPageNumber = database.getMaxDisplayNumber(threadId);
			
			//ページ数が異常値になっていないか確認と修正
			if(currentPageNumber < 1) {
				//1ページ目より小さいときは1ページ目を参照
				currentPageNumber = 1;
			}
			if(currentPageNumber > maxPageNumber) {
				//最大ページ数より大きい時は最大ページを参照
				currentPageNumber = maxPageNumber;
			}
			
			//スレッドのタイトルを取得
			thTitle = database.getThInfo("th_title" , threadId);
			
			//スレッドの説明文を取得
			thDescription = database.getThInfo("th_description", threadId);
			
			//ログインチェック
            loginFlag = Admin.getLoginFlag();
            
            //threadが閲覧不可能か判別
            if(loginFlag == 0) {
            	int thFlag = Integer.parseInt(database.getThInfo("th_flag", threadId));
            	if(thFlag == 0) {
            		throw new InvalidParameterException("このスレッドは閲覧できません");
            	}
            }
            
            //指定のThreadの有無を判別
            if(thTitle == null || thTitle.isBlank()) {
            	throw new InvalidParameterException("無効なスレッドが指定されました");
            }
            
            //Responseの取得
            // データベースからレスポンス情報を取得 (現在ページ番号、指定されたスレッドID)
            responses = database.getResponses(currentPageNumber, threadId);
            //responseのnullチェック
            if(responses.size() == 0) {
            	throw new BBSDataNotFoundException("コメントがありません");
            }
            
            //コメントの件数を取得
          //ログインしていないなら、表示件数のみ取得
        	resNum = Integer.parseInt(database.getThInfo("Th_DisplayResCount", threadId));
            if(loginFlag == 1) {
            	//ログインしているなら、非表示件数も取得
            	resNum += Integer.parseInt(database.getThInfo("Th_DeleteResCount", threadId));
            }
			
			// レスポンス情報とスレッドIDをリクエスト属性に追加
	        request.setAttribute("responses", responses);
	        request.setAttribute("threadId", threadId);
	        request.setAttribute("currentPageNumber", currentPageNumber);
	        request.setAttribute("maxPageNumber", maxPageNumber);
	        request.setAttribute("thTitle", thTitle);
	        request.setAttribute("thDescription", thDescription);
	        request.setAttribute("loginFlag", loginFlag);
	        request.setAttribute("resNumber", resNum);
	        
	        //eMesの取得と判別
	        eMes = request.getParameter("eMes");
	        if(eMes != null && eMes.equals("ze")) {
	        	request.setAttribute("nullCommentMessage", eMes);
	        }
	        
	        // 結果をJSPに転送して表示
	        request.getRequestDispatcher("displayResponses").forward(request, response);
			
        }catch(BBSDataNotFoundException e){
        	request.setAttribute("nullResponseMessage", e.getMessage());
        	request.setAttribute("threadId", threadId);
	        request.setAttribute("currentPageNumber", currentPageNumber);
	        request.setAttribute("maxPageNumber", maxPageNumber);
	        request.setAttribute("thTitle", thTitle);
	        request.setAttribute("thDescription", thDescription);
	        request.setAttribute("loginFlag", loginFlag);
	        
	        //eMesの取得と判別
	        eMes = request.getParameter("eMes");
	        if(eMes != null && eMes.equals("ze")) {
	        	request.setAttribute("nullCommentMessage", eMes);
	        }
	        
	        // 結果をJSPに転送して表示
	        request.getRequestDispatcher("displayResponses").forward(request, response);
        }catch(InvalidParameterException e) {
        	throw new ServletException(e.getMessage());
        }catch(InvalidSQLException e) {
        	throw new ServletException("不正なSQL文を検知しました");
        }catch(NumberFormatException e) {
        	throw new ServletException("不正な値の入力を検知しました");
        }
    }
}
