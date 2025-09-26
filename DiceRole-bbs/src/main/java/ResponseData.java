/**
 * 表示するコメントの情報を保持するクラス
 */
public class ResponseData {
    private String resContent;
    private String resUsername;
    private int resId;
    private String resTime;
    private int resFlag;

    /**
     *  Constructor
     * @param resUsername コメントを投稿したユーザー名
     * @param resContent コメントの文章
     * @param resId コメントを識別する一意なID
     * @param resTime コメントが投稿された時刻
     * @param resFlag コメントの表示・非表示を判別するフラグ
     */
    public ResponseData(String resUsername, String resContent, int resId, String resTime, int resFlag) {
        this.resUsername = resUsername;
        this.resContent = resContent;
        this.resId = resId;
        this.resTime = resTime;
        this.resFlag = resFlag;
    }

    /**
     * コメントのidを返すgetter
     * @return
     */
    public int getResId() {
        return resId;
    }

    /**
     * コメントの内容を返すgetter
     * @return
     */
    public String getResContent() {
        return resContent;
    }

    /**
     * コメントのユーザ名を返すgetter
     * @return
     */
    public String getResUsername() {
        return resUsername;
    }

    /**
     * コメントの投稿時刻を返すgetter
     * @return
     */
    public String getResTime() {
        return resTime;
    }
    
    /**
     * コメントの表示・非表示を識別するフラグを返すgetter
     * @return
     */
    public int getResFlag() {
    	return resFlag;
    }
}
