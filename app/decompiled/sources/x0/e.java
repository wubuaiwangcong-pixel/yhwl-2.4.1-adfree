package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class e implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("appId")
    private String appId = "";

    @SerializedName("appUrl")
    private String appUrl = "";

    @SerializedName("bennefitType")
    private String bennefitType = "";

    @SerializedName("bennefitStatus")
    private String bennefitStatus = "";

    @SerializedName("deepLinkUrl")
    private String deepLinkUrl = "";

    @SerializedName("facePic")
    private String facePic = "";

    @SerializedName("h5Url")
    private String h5Url = "";

    @SerializedName("innerUrl")
    private String innerUrl = "";

    @SerializedName("linkType")
    private String linkType = "";

    @SerializedName("miniUrl")
    private String miniUrl = "";

    @SerializedName("title")
    private String title = "";

    public String a() {
        return this.appId;
    }

    public String b() {
        return this.appUrl;
    }

    public String c() {
        return this.bennefitType;
    }

    public String d() {
        return this.deepLinkUrl;
    }

    public String e() {
        return this.facePic;
    }

    public String f() {
        return this.h5Url;
    }

    public String g() {
        return this.innerUrl;
    }

    public String h() {
        return this.linkType;
    }

    public String i() {
        return this.miniUrl;
    }

    public String j() {
        return this.title;
    }
}
