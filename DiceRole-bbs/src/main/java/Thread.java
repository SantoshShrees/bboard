/**
 * 表示するスレッドの情報を保持するクラス
 */
public class Thread {
    private int thId;
    private String thTitle;
    private String thUsername;
    private String thCreatedAt;
    private String thUpdatedAt;
    private String thDescription;
    private int thDisplayResCount;
    private int thDeleteResCount;
    private int thFlag;

    /**
     * Constructor
     * @param thTitle スレッドタイトル
     * @param thUsername スレッドを作成したユーザー名
     * @param thId スレッドを識別する一意なID
     * @param thCreateTime スレッドが作成された時刻
     * @param thUpdateTime スレッドにコメントが投稿された最新の時刻
     * @param thDescription スレッドの説明文
     * @param thDisplayResCount スレッドの表示されているコメントの数
     * @param thDeleteResCount スレッドの削除されているコメントの数
     * @param thFlag
     */
    public Thread(String thTitle, String thUsername, int thId, String thCreatedAt, String thUpdatedAt, String thDescription, int thDisplayResCount, int thDeleteResCount ,int thFlag) {
        this.thId = thId;
        this.thTitle = thTitle;
        this.thUsername = thUsername;
        this.thCreatedAt = thCreatedAt;
        this.thUpdatedAt = thUpdatedAt;
        this.thDescription = thDescription;
        this.thDisplayResCount = thDisplayResCount;
        this.thDeleteResCount = thDeleteResCount;
        this.thFlag = thFlag;
    }

    /**
     * スレッドのIDをreturnするgetter
     * @return
     */
    public int getThId() {
        return thId;
    }
    
    /** 
     * スレッドのタイトルをreturnするgetter
     * @return
     */
    public String getThTitle() {
        return thTitle;
    }

    /**
     * スレッドの製作者名をreturnするgetter
     * @return
     */
    public String getThUsername() {
        return thUsername;
    }

    /**
     * スレッドの製作時刻をreturnするgetter
     * @return
     */
    public String getThCreatedAt() {
        return thCreatedAt;
    }

    /**
     * スレッドの最新投稿時刻をreturnするgetter
     * @return
     */
    public String getThUpdatedAt() {
        return thUpdatedAt;
    }

    /**
     * スレッドの説明文をreturnするgetter
     * @return
     */
    public String getThDescription() {
        return thDescription;
    }
    
    /**
     * スレッドの表示可能コメント数をreturnするgetter
     * @return
     */
    public int getThDisplayResCount() {
    	return thDisplayResCount;
    }
    
    /**
     * スレッドの非表示コメント数をreturnするgetter
     * @return
     */
    public int getThDeleteResCount() {
    	return thDeleteResCount;
    }
    
    /**
     * スレッドの表示・非表示を判別するフラグをreturnするgetter
     * @return
     */
    public int getThFlag() {
    	return thFlag;
    }
}
