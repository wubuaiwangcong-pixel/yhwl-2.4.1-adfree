package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("advPic")
    private String advPic = "";

    @SerializedName("advPoistion")
    private String advPoistion = "";

    @SerializedName("advStatus")
    private String advStatus = "";

    @SerializedName("advTitle")
    private String advTitle = "";

    @SerializedName("advType")
    private String advType = "";

    @SerializedName("appGhId")
    private String appGhId = "";

    @SerializedName("appId")
    private String appId = "";

    @SerializedName("appUrl")
    private String appUrl = "";

    @SerializedName("deepLinkUrl")
    private String deepLinkUrl = "";

    @SerializedName("endDate")
    private String endDate = "";

    @SerializedName("h5Url")
    private String h5Url = "";

    @SerializedName("miniUrl")
    private String miniUrl = "";

    @SerializedName("startDate")
    private String startDate = "";

    @SerializedName("taskShow")
    private String taskShow = "";

    public String a() {
        return this.advPic;
    }

    public String b() {
        return this.advPoistion;
    }

    public String c() {
        return this.advType;
    }

    public String d() {
        return this.appGhId;
    }

    public String e() {
        return this.appUrl;
    }

    public String f() {
        return this.deepLinkUrl;
    }

    public String g() {
        return this.h5Url;
    }

    public String h() {
        return this.id;
    }

    public String i() {
        return this.miniUrl;
    }

    public String toString() {
        return "AdvInfoBean{id='" + this.id + "', advPic='" + this.advPic + "', advPoistion='" + this.advPoistion + "', advStatus='" + this.advStatus + "', advTitle='" + this.advTitle + "', advType='" + this.advType + "', appGhId='" + this.appGhId + "', appId='" + this.appId + "', appUrl='" + this.appUrl + "', deepLinkUrl='" + this.deepLinkUrl + "', endDate='" + this.endDate + "', h5Url='" + this.h5Url + "', miniUrl='" + this.miniUrl + "', startDate='" + this.startDate + "', taskShow='" + this.taskShow + "'}";
    }
}
