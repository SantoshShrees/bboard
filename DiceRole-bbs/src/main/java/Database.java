import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import ex.BBSDataNotFoundException;
import ex.InvalidSQLException;

/**
 * データベースとのやり取りや接続を管理するクラス
 */
public class Database {
	private static final Database INSTANCE = new Database(); // Databaseインスタンス
	private static final String DATABASE_URL = "jdbc:oracle:thin:localhost:1521:orcl"; // OracleへのURL(この末尾がsid)
	private static final String DATABASE_USER = "DiceRoleBBS"; // 掲示板専用ユーザー
	private static final String DATABASE_PASSWORD = "WishYourLuck"; // 掲示板専用ユーザーのパスワード
	private static final int THREAD_PAGEROWS = 10; // スレッド一覧の一画面の最大表示件数
	private static final int RESPONSE_PAGEROWS = 10; // コメントの一画面の最大表示件数
	private final Connection connection; // データベースとのコネクション

	
	/**
	 * コンストラクタ
	 */
	private Database() {
		//Oracle JDBCドライバーのロード・load Oracle JDBCDriver
		//ロードに失敗した場合、ClassNotFoundExceptionが送出される。
		//if loading JDBCDriver fails, ClassNotFoundException is throwed
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバのロードに失敗しました", e);
		}

		//データベースへの接続・connect OracleDatabase
		//接続に失敗した場合、SQLExceptionが送出される。
		//if connecting OracleDatabase fails, SQLException is throwed
		try {
			connection = DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASSWORD);
		} catch (SQLException e) {
			throw new IllegalStateException("データベースの接続に失敗しました", e);
		}
	}

	/**
	 * Databaseインスタンスをreturnする
	 * @return
	 */
	public static Database getInstance() {
		return INSTANCE;
	}

	/**
	 * Threadの作成
	 * @param thTitle
	 * @param thUsername
	 * @param thDescription
	 */
	public void createThread(String thTitle, String thUsername, String thDescription)throws InvalidSQLException{
		try {
			//insert文を用意
			String insert = "insert into Threads values(?, default, ?, default, default, ?, 0, 0, 1)";
		
			//オートコミットをオフ
			connection.setAutoCommit(false);
		
			//ステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(insert);
			
			//バインド変数を置換
			preparedStatement.setString(1, thTitle);
			preparedStatement.setString(2, thUsername);
			preparedStatement.setString(3, thDescription);
		
			//insert文の実行
			preparedStatement.executeUpdate();
		
			//トランザクションをコミット
			connection.commit();
		
			//ステートメントのクローズ
			preparedStatement.close();
		}catch(SQLException e) {
			throw new InvalidSQLException("スレッドの作成を実行できませんでした");
		}
		
	}

	/**
	 * Responseの投稿
	 * @param resContent
	 * @param resUsername
	 * @param threadId
	 */
	public void postResponse(String resContent, String resUsername, int threadId)throws InvalidSQLException{
		try { 
			//投稿を保存するinsert文を用意
			String insert = "insert into Responses values(?, default, ?, default, 1, ?)";
			
			//最終更新時間と投稿数を更新するUpdate文
			String update = "update threads set Th_Updated_At = systimestamp, Th_DisplayResCount = ? where Th_Id = ?";
			
			//現在のスレッドの投稿数を取得
			int th_displayResCount = Integer.parseInt(getThInfo("Th_DisplayResCount", threadId)) + 1;
			
			//オートコミットをオフ
			connection.setAutoCommit(false);
			
			//投稿のステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(insert);
			
			//バインド変数を置換
			preparedStatement.setString(1, resContent);
			preparedStatement.setString(2, resUsername);
			preparedStatement.setInt(3, threadId);

			//insert文を実行・ execute insert content
			//DMLなので、executeUpdate()methodを使用
			preparedStatement.executeUpdate();
			
			//更新時間のステートメントを取得
			preparedStatement = connection.prepareStatement(update);
			
			//バインド変数を置換
			preparedStatement.setInt(1, th_displayResCount);
			preparedStatement.setInt(2, threadId);
			
			//最新更新時間を更新
			//DMLなので、executeUpdate()methodを使用
			preparedStatement.executeUpdate();
			
			//トランザクションをコミット
			connection.commit();
			
			//ステートメントのクローズ
			preparedStatement.close();
			
		}catch(InvalidSQLException e) {
			throw new InvalidSQLException("投稿数を取得できませんでした");
		}catch(SQLException e) {
			throw new InvalidSQLException("投稿処理を実行できませんでした");
		}
	}
	
	/**
	 * Threadを削除・再表示するように変更する
	 * @param thFlag
	 * @param thId
	 */
	public void chengeThFlag(int thFlag, int thId)throws InvalidSQLException {
		try {
			String update = "update threads set Th_Flag = ? where Th_Id = ?";
			
			//オートコミットをオフ
			connection.setAutoCommit(false);
			
			//変更処理のステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(update);
			
			//バインド変数を置換
			preparedStatement.setInt(1, thFlag);
			preparedStatement.setInt(2, thId);
			
			//DMLなので、executeUpdate()methodを使用
			preparedStatement.executeUpdate();
			
			//トランザクションをコミット
			connection.commit();
			
			//ステートメントのクローズ
			preparedStatement.close();
			
		}catch(SQLException e) {
			throw new InvalidSQLException("スレッドの削除・表示の切り替えを実行できませんでした");
		}
	}
	
	/**
	 * コメントを削除・再表示するように変更
	 * @param resFlag
	 * @param resId
	 * @param thId
	 */
	public void chengeResFlag(int resFlag, int resId, int thId)throws InvalidSQLException {
		try {
			//コメントのフラグを変更するupdate文
			String uResFlag = "update responses set Res_Flag = ? where Res_Id = ?";
			
			//スレッドのコメント数を変更するupdate文
			String uThResCount = "update threads set Th_DisplayResCount = ?, Th_DeleteResCount = ? where Th_Id = ?";
			
			//スレッドの表示コメント数と非表示コメント数を取得
			String displayStr = getThInfo("Th_DisplayResCount", thId);
			String deleteStr = getThInfo("Th_DeleteResCount", thId);
			int displayResCount = Integer.parseInt(displayStr);
			int deleteResCount = Integer.parseInt(deleteStr);
			
			if(resFlag == 0) {
				//非表示にするなら、表示数を１減らし、非表示数を１増やす
				displayResCount -= 1;
				deleteResCount += 1;
			}else if(resFlag == 1){
				//再表示するなら、表示数を１増やし、非表示数を１減らす
				displayResCount += 1;
				deleteResCount -= 1;
			}
			
			//オートコミットをオフ
			connection.setAutoCommit(false);
			
			//変更処理のステートメントを取得
			PreparedStatement preparedStatement1 = connection.prepareStatement(uResFlag);
			
			//バインド変数を置換
			preparedStatement1.setInt(1, resFlag);
			preparedStatement1.setInt(2, resId);
			
			//DMLなので、executeUpdate()methodを使用
			preparedStatement1.executeUpdate();
			
			//コメント数変更のステートメントを取得
			PreparedStatement preparedStatement2 = connection.prepareStatement(uThResCount);
			
			//バインド変数を置換
			preparedStatement2.setInt(1, displayResCount);
			preparedStatement2.setInt(2, deleteResCount);
			preparedStatement2.setInt(3, thId);
			
			//DMLなので、executeUpdate()methodを使用
			preparedStatement2.executeUpdate();
			
			//トランザクションをコミット
			connection.commit();
			
			//ステートメントのクローズ
			preparedStatement1.close();
			preparedStatement2.close();
			
		}catch(InvalidSQLException e){
			throw new InvalidSQLException("コメント数を取得できませんでした");
		}catch(SQLException e) {
			throw new InvalidSQLException("コメントの削除・表示の切り替えが実行できませんでした");
		}
	}
	
	
	/**
	 * 表示するThreadのArrayListをreturnする
	 * @param currentPageNumber
	 * @param condition
	 * @param conditionType
	 * @return
	 */
	public ArrayList<Thread> getThreads(int currentPageNumber, String condition, String conditionType)throws InvalidSQLException{
		try {
			//獲得しない行数 = (ページ番号 - 1) * 1ページの行数
			int notFetchRows = (currentPageNumber - 1) * THREAD_PAGEROWS;
			
			//select文を用意
			String sql = "select th_Title, th_Id, th_Username, TO_CHAR(th_Created_At, 'YYYY\"年\"MM\"月\"DD\"日\" HH24:MI:SS') AS FormattedCA, TO_CHAR(th_Updated_At, 'YYYY\"年\"MM\"月\"DD\"日\" HH24:MI:SS') AS FormattedUA, th_Description, th_DisplayResCount, th_DeleteResCount, th_Flag from threads";
			
			//検索条件の有無を判別
			if(condition != null && condition.length() > 0) {
				//検索対象で分岐
				if(conditionType.equals("all")) {
					sql += " where th_title LIKE ? or Th_Username LIKE ? or Th_Description LIKE ?";
				}else{
					//個別の条件で検索する場合
					if(conditionType.equals("title")) {
						sql += " where th_title LIKE ?";
					}else if(conditionType.equals("username")){
						sql += " where th_username LIKE ?";
					}else {
						sql += " where th_description LIKE ?";
					}
				}
				//管理者がログイン中どうかで分岐
				if(Admin.getLoginFlag() == 0) {
					sql +=  " and Th_Flag = 1";
					
				}
			}else {
				//管理者がログイン中どうかで分岐
				if(Admin.getLoginFlag() == 0) {
					sql +=  " where Th_Flag = 1";
				}
			}
			
			//最後に現在ページの分のスレッドデータを取得する文を追加
			sql += " order by Th_Updated_At desc offset " + notFetchRows + " rows fetch next " + THREAD_PAGEROWS + " rows only";
			
			//ステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			
			//バインド変数を変換
			if(condition != null && condition.length() > 0) {
				//検索条件がある場合
				//全部の条件で検索する場合
				if(conditionType.equals("all")) {
					preparedStatement.setString(1, "%" + condition + "%");
					preparedStatement.setString(2, "%" + condition + "%");
					preparedStatement.setString(3, "%" + condition + "%");
				}else {
					
					preparedStatement.setString(1, "%" + condition + "%");
				}
			}
			
			//ResultSetのインスタンスを用意し、そこにselect文の実行結果を格納
			ResultSet resultSet = preparedStatement.executeQuery();
			
			//抽出したThreadのデータを格納するジェネリクスがThread型のArrayListを宣言
			ArrayList<Thread> threads = new ArrayList<Thread>();
			
			//ArrayListにデータを格納
			while(resultSet.next()) {
				//受け取ったデータの各行の値を変数に格納
				String thTitle = resultSet.getString("Th_Title");
				int thId = resultSet.getInt("Th_Id");
				String thUsername = resultSet.getString("Th_Username");
				String thCreateTime = resultSet.getString("FormattedCA");
				String thUpdateTime = resultSet.getString("FormattedUA");
				String thDescription = resultSet.getString("Th_Description");
				int thDisplayResCount = resultSet.getInt("Th_DisplayResCount");
				int thDeleteResCount = resultSet.getInt("Th_DeleteResCount");
				int thFlag = resultSet.getInt("Th_Flag");
				
				//Threadインスタンスに格納
				Thread thread = new Thread(thTitle, thUsername, thId, thCreateTime, thUpdateTime, thDescription, thDisplayResCount, thDeleteResCount, thFlag);
				
				//ArrayListに格納
				threads.add(thread);
			}
			
			//ResultSetをクローズする
			resultSet.close();
			
			//preparedStatementをクローズする
			preparedStatement.close();
			
			//ArrayListをリターンする
			return threads;
			
		}catch(SQLException e) {
			throw new InvalidSQLException("スレッドを取得できませんでした");
		}
	}

	/**
	 * 表示するResponseのArrayListをreturnする
	 * @param currentPageNumber
	 * @param thId
	 * @return
	 */
	public ArrayList<ResponseData> getResponses(int currentPageNumber, int thId)throws InvalidSQLException{
		try {
			//獲得しない行数 = (ページ番号 - 1) * 1ページの行数
			int notFetchRows = (currentPageNumber - 1) * RESPONSE_PAGEROWS;
			
			//select文を用意
			//offsetやfetch nextには?(バインド変数)を使用できない
			// -> 埋め込む
			String sql = "select res_content, Res_Id, Res_Username, TO_CHAR(Res_Time, 'YYYY\"年\"MM\"月\"DD\"日\" HH24:MI:SS') AS Formatted_Res_Time, Res_Flag from responses where Th_Id = ?";
			
			//管理者がログイン中かどうかで分岐
			if(Admin.getLoginFlag() == 0) {
				sql += " and Res_Flag = 1";
			}
			
			sql += " order by Res_Time desc offset "+notFetchRows+" rows fetch next "+RESPONSE_PAGEROWS+" rows only";
			
			//ステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			
			preparedStatement.setInt(1, thId);
			
			//ResultSetのインスタンスを用意し、そこにselect文の実行結果を格納
			ResultSet resultSet = preparedStatement.executeQuery();
			
			//抽出したResponseのデータを格納するジェネリクスがResponse型のArrayListを宣言
			ArrayList<ResponseData> responses = new ArrayList<ResponseData>();
			
			//ArrayListにデータを格納
			while(resultSet.next()) {
				//受け取ったデータの各行の値を変数に格納
				String resContent = resultSet.getString("Res_Content");
				int resId = resultSet.getInt("Res_Id");
				String resUsername = resultSet.getString("Res_Username");
				String resTime = resultSet.getString("Formatted_Res_Time");
				int resFlag = resultSet.getInt("Res_Flag");
				
				//Responseインスタンスに格納
				ResponseData response = new ResponseData(resUsername, resContent, resId, resTime, resFlag);
				
				//ArrayListに格納
				responses.add(response);
			}
			
			//ResultSetをクローズする
			resultSet.close();
			
			//preparedStatementをクローズする
			preparedStatement.close();
			
			//ArrayListをリターンする
			return responses;
			
		}catch(SQLException e) {
			throw new InvalidSQLException("コメントを取得できませんでした");
		}
	}
	
	
	/**
	 * スレッドの情報を１列と説明文を返す
	 * @param rowName
	 * @param threadId
	 * @return
	 * @throws SQLException
	 */
	public String getThInfo(String rowName, int threadId)throws InvalidSQLException {
		try {
			//コメントを閲覧しているスレッドのタイトルと説明文を取得
			String sql = "select "+ rowName +" from threads where th_id = ?";
			
			//情報を受け取る変数を宣言
			String thData = null;
			
			//ステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			
			//バインド変数を置換
			preparedStatement.setInt(1, threadId);
			
			//ResultSetのインスタンスを用意し、そこにselect文の実行結果を格納
			ResultSet resultSet = preparedStatement.executeQuery();
			
			//threadにデータを格納
			if(resultSet.next()) {
				thData = resultSet.getString(1);
			}
			
			//ResultSetをクローズする
			resultSet.close();
			
			//preparedStatementをクローズする
			preparedStatement.close();
			
			//スレッドの情報１列をreturn
			return thData;
			
		}catch(SQLException e) {
			throw new BBSDataNotFoundException("スレッドの情報を取得できませんでした");
		}
	}
	
	
	/**
	 * スレッドの最大ページ数をreturnする
	 * @param condition
	 * @param conditionType
	 * @return
	 */
	public int getMaxDisplayNumber(String condition, String conditionType)throws InvalidSQLException {
		try {
			//行数を格納する変数
			int rowsNumber = 0;
			
			//スレッド数を獲得するselect文
			String sql = "select count(*) from threads"; 
			
			//検索条件の有無を判別
			if(condition != null && condition.length() > 0) {
				//検索対象で分岐
				if(conditionType.equals("all")) {
					sql += " where th_title LIKE ? or Th_Username LIKE ? or Th_Description LIKE ?";
				}else{
					sql += " where ? LIKE ?";
				}
				//管理者がログイン中どうかで分岐
				if(Admin.getLoginFlag() == 0) {
					sql +=  "and th_flag = 1";
				}
			}
			
			//ステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			
			//バインド変数を変換
			if(condition != null && condition.length() > 0) {
				//検索条件がある場合
				//全部の条件で検索する場合
				if(conditionType.equals("all")) {
					preparedStatement.setString(1, "%" + condition + "%");
					preparedStatement.setString(2, "%" + condition + "%");
					preparedStatement.setString(3, "%" + condition + "%");
				}else {
					//個別の条件で検索する場合
					if(conditionType.equals("title")) {
						preparedStatement.setString(1, "Th_Title");
					}else if(conditionType.equals("username")){
						preparedStatement.setString(1, "Th_Username");
					}else {
						preparedStatement.setString(1, "Th_Description");
					}
					preparedStatement.setString(2, "%" + condition + "%");
				}
			}
			
			//ResultSetのインスタンスを用意し、そこにselect文の実行結果を格納
			ResultSet resultSet = preparedStatement.executeQuery();
			
			//行数を取得
			if(resultSet.next()) {
				rowsNumber = resultSet.getInt(1);
			}
			
			//ResultSetをクローズする
			resultSet.close();
			
			//preparedStatementをクローズする
			preparedStatement.close();
			
			//最大ページ数に変換
			int maxPageNumber = (rowsNumber - 1) / THREAD_PAGEROWS + 1;
			
			//最大ページ数をreturn
			return maxPageNumber;
			
		}catch(SQLException e) {
			throw new BBSDataNotFoundException("スレッドの数を確認できませんでした");
		}
	}
	
	
	/**
	 * レスポンスの最大ページ数をreturnする
	 * @param threadId
	 * @return
	 */
	public int getMaxDisplayNumber(int threadId)throws InvalidSQLException {
		try {
			//行数を格納する変数
			int rowsNumber = 0;
			
			//コメント数を獲得するselect文
			String sql = "select count(*) from responses where Th_Id = ?";
			
			//管理者がログイン中どうかで分岐
			if(Admin.getLoginFlag() == 0) {
				sql +=  "and Res_Flag = 1";
			}
			
			//ステートメントを取得
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			
			//バインド変数を置換
			preparedStatement.setInt(1, threadId);
			
			//ResultSetのインスタンスを用意し、そこにselect文の実行結果を格納
			ResultSet resultSet = preparedStatement.executeQuery();
			
			//行数を取得
			if(resultSet.next()) {
				rowsNumber = resultSet.getInt(1);
			}
			
			//ResultSetをクローズする
			resultSet.close();
			
			//preparedStatementをクローズする
			preparedStatement.close();
			
			//最大ページ数に変換
			int maxPageNumber = (rowsNumber - 1) / RESPONSE_PAGEROWS + 1;
			
			//最大ページ数をreturn
			return maxPageNumber;
			
		}catch(SQLException e) {
			throw new BBSDataNotFoundException("コメントの件数を確認できませんでした");
		}
	}
	
}