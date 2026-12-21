package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class o implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("advTaskId")
    private String advTaskId = "";

    @SerializedName("advTaskTitle")
    private String advTaskTitle = "";

    @SerializedName("settlementMoneny")
    private String settlementMoneny = "";

    @SerializedName("settlementStatus")
    private String settlementStatus = "";

    @SerializedName("userAdvOverStatus")
    private String userAdvOverStatus = "";

    @SerializedName("userId")
    private String userId = "";

    @SerializedName("advoverImg")
    private String advoverImg = "";

    @SerializedName("refuseReason")
    private String refuseReason = "";

    @SerializedName("settlementcycle")
    private String settlementcycle = "";

    @SerializedName("taskFaceImg")
    private String taskFaceImg = "";

    @SerializedName("taskDetail")
    private String taskDetail = "";

    @SerializedName("taskType")
    private String taskType = "";

    @SerializedName("linkType")
    private String linkType = "";

    @SerializedName("taskUrl")
    private String taskUrl = "";

    @SerializedName("advPoint")
    private String advPoint = "";

    @SerializedName("advType")
    private String advType = "";

    public String a() {
        return this.advTaskTitle;
    }

    public String b() {
        return this.id;
    }

    public String c() {
        return this.settlementStatus;
    }

    public String d() {
        return this.settlementcycle;
    }

    public String e() {
        return this.taskDetail;
    }

    public String f() {
        return this.taskUrl;
    }

    public String g() {
        return this.userAdvOverStatus;
    }
}
