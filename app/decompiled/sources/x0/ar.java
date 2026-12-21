package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ar implements Serializable {

    @SerializedName("devId")
    private String devId = "";

    @SerializedName("devMac")
    private String devMac = "";

    @SerializedName("lastAccId")
    private String lastAccId = "";

    @SerializedName("onLineDt")
    private String onLineDt = "";

    @SerializedName("offLineDt")
    private String offLineDt = "";

    @SerializedName("lastXfDt")
    private String lastXfDt = "";

    @SerializedName("isUse")
    private String isUse = "";

    @SerializedName("useFlag")
    private String useFlag = "";

    @SerializedName("statusId")
    private String statusId = "";

    @SerializedName("statusDesc")
    private String statusDesc = "";

    @SerializedName("useId")
    private String useId = "";

    @SerializedName("useDesc")
    private String useDesc = "";

    @SerializedName("errId")
    private String errId = "";

    @SerializedName("errDesc")
    private String errDesc = "";

    public String a() {
        return this.devId;
    }

    public String b() {
        return this.devMac;
    }

    public String c() {
        return this.errDesc;
    }

    public String d() {
        return this.errId;
    }

    public String e() {
        return this.isUse;
    }

    public String f() {
        return this.lastAccId;
    }

    public String g() {
        return this.lastXfDt;
    }

    public String h() {
        return this.onLineDt;
    }

    public String i() {
        return this.statusId;
    }

    public String j() {
        return this.useDesc;
    }

    public String k() {
        return this.useId;
    }

    public String toString() {
        return "YHDeviceStatusBean{devId='" + this.devId + "', devMac='" + this.devMac + "', lastAccId='" + this.lastAccId + "', onLineDt='" + this.onLineDt + "', offLineDt='" + this.offLineDt + "', lastXfDt='" + this.lastXfDt + "', isUse='" + this.isUse + "', useFlag='" + this.useFlag + "', statusId='" + this.statusId + "', statusDesc='" + this.statusDesc + "', useId='" + this.useId + "', useDesc='" + this.useDesc + "', errId='" + this.errId + "', errDesc='" + this.errDesc + "'}";
    }
}
