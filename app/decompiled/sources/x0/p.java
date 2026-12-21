package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class p implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("advTaskId")
    private String advTaskId = "";

    @SerializedName("advTaskTitle")
    private String advTaskTitle = "";

    @SerializedName("taskFaceImg")
    private String taskFaceImg = "";

    @SerializedName("settlementMoneny")
    private String settlementMoneny = "";

    @SerializedName("settlementStatus")
    private String settlementStatus = "";

    @SerializedName("userAdvOverStatus")
    private String userAdvOverStatus = "";

    @SerializedName("userId")
    private String userId = "";

    @SerializedName("advTask")
    private ab advTask = null;

    public ab a() {
        return this.advTask;
    }

    public String b() {
        return this.advTaskTitle;
    }

    public String c() {
        return this.id;
    }

    public String d() {
        return this.taskFaceImg;
    }

    public String e() {
        return this.userAdvOverStatus;
    }
}
