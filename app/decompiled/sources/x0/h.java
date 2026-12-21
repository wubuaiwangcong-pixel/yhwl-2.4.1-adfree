package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class h implements Serializable {

    @SerializedName("accId")
    private String accId;

    @SerializedName("befValue")
    private String befValue;

    @SerializedName("devId")
    private String devId;

    @SerializedName("wNo")
    private String wNo;

    @SerializedName("xfMoney")
    private String xfMoney;

    @SerializedName("xfOrderId")
    private String xfOrderId;

    @SerializedName("yhMoney")
    private String yhMoney;

    @SerializedName("ykMoney")
    private String ykMoney;

    @SerializedName("areaName")
    private String areaName = "";

    @SerializedName("xfDt")
    private String xfDt = "";

    @SerializedName("accName")
    private String accName = "";

    @SerializedName("devMac")
    private String devMac = "";

    @SerializedName("xfStatusName")
    private String xfStatusName = "";

    @SerializedName("xtTypeName")
    private String xtTypeName = "";

    @SerializedName("cardSn")
    private String cardSn = "";

    @SerializedName("devName")
    private String devName = "";

    @SerializedName("upDt")
    private String upDt = "";

    public String a() {
        return this.accId;
    }

    public String b() {
        return this.areaName;
    }

    public String c() {
        return this.cardSn;
    }

    public String d() {
        return this.devMac;
    }

    public String e() {
        return this.devName;
    }

    public String f() {
        return this.upDt;
    }

    public String g() {
        return this.xfDt;
    }

    public String h() {
        return this.xfMoney;
    }

    public String i() {
        return this.xfStatusName;
    }

    public String j() {
        return this.ykMoney;
    }

    public String k() {
        return this.wNo;
    }
}
