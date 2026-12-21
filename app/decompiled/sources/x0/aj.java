package x0;

import com.google.gson.annotations.SerializedName;
import com.umeng.umcrash.UMCrash;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class aj implements Serializable {

    @SerializedName("appid")
    private String appId = "";

    @SerializedName("noncestr")
    private String nonceStr = "";

    @SerializedName(UMCrash.SP_KEY_TIMESTAMP)
    private String timeStamp = "";

    @SerializedName("signType")
    private String signType = "";

    @SerializedName("package")
    private String package1 = "";

    @SerializedName("sign")
    private String paySign = "";

    @SerializedName("partnerid")
    private String partnerid = "1480491832";

    public String a() {
        return this.appId;
    }

    public String b() {
        return this.nonceStr;
    }

    public String c() {
        return this.package1;
    }

    public String d() {
        return this.partnerid;
    }

    public String e() {
        return this.paySign;
    }

    public String f() {
        return this.timeStamp;
    }

    public void g(String str) {
        this.package1 = str;
    }

    public String toString() {
        return "WxPayInfoBean{appId='" + this.appId + "', nonceStr='" + this.nonceStr + "', timeStamp='" + this.timeStamp + "', signType='" + this.signType + "', package1='" + this.package1 + "', partnerid='" + this.partnerid + "', paySign='" + this.paySign + "'}";
    }
}
