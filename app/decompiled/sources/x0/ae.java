package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ae implements Serializable {

    @SerializedName("retCode")
    private Integer retCode = 0;

    @SerializedName("retMsg")
    private String retMsg = "";

    @SerializedName("ispId")
    private Integer ispId = 0;

    @SerializedName("accId")
    private Integer accId = 0;

    @SerializedName("accStatusId")
    private Integer accStatusId = 0;

    @SerializedName("roleId")
    private Integer roleId = 0;

    @SerializedName("accName")
    private String accName = "";

    @SerializedName("accMr")
    private Integer accMr = 0;

    @SerializedName("accMg")
    private Integer accMg = 0;

    @SerializedName("deposit")
    private Integer deposit = 0;

    @SerializedName("accAdMr")
    private Integer accAdMr = 0;

    @SerializedName("accPoints")
    private Integer accPoints = 0;

    @SerializedName("isAuth")
    private Integer isAuth = 0;

    @SerializedName("sumAdSave")
    private Integer sumAdSave = 0;

    @SerializedName("isFirst")
    private Integer isFirst = 0;

    @SerializedName("accTel")
    private String accTel = "";

    @SerializedName("uId")
    private String uId = "";

    @SerializedName("SN0")
    private String SN0 = "";

    @SerializedName("SN1")
    private String SN1 = "";

    @SerializedName("SN2")
    private String SN2 = "";

    public Integer a() {
        return this.accAdMr;
    }

    public Integer b() {
        return this.accId;
    }

    public Integer c() {
        return this.accMg;
    }

    public Integer d() {
        return this.accMr;
    }

    public String e() {
        return this.accName;
    }

    public Integer f() {
        return this.accPoints;
    }

    public Integer g() {
        return this.accStatusId;
    }

    public String h() {
        return this.accTel;
    }

    public Integer i() {
        return this.deposit;
    }

    public Boolean j() {
        return this.isFirst.intValue() != 0 ? Boolean.TRUE : Boolean.FALSE;
    }

    public Integer k() {
        return this.ispId;
    }

    public Integer l() {
        return this.retCode;
    }

    public String m() {
        return this.retMsg;
    }

    public String n() {
        return this.SN0;
    }

    public String o() {
        return this.SN1;
    }

    public String p() {
        return this.SN2;
    }

    public Integer q() {
        return this.sumAdSave;
    }

    public String r() {
        return this.uId;
    }

    public String toString() {
        return "UserInfoBean{retCode=" + this.retCode + ", retMsg='" + this.retMsg + "', ispId=" + this.ispId + ", accId=" + this.accId + ", accStatusId=" + this.accStatusId + ", roleId=" + this.roleId + ", accName='" + this.accName + "', accMr=" + this.accMr + ", accMg=" + this.accMg + ", deposit=" + this.deposit + ", accAdMr=" + this.accAdMr + ", accPoints=" + this.accPoints + ", isAuth=" + this.isAuth + ", sumAdSave=" + this.sumAdSave + ", isFirst=" + this.isFirst + ", accTel='" + this.accTel + "', uId='" + this.uId + "', SN0='" + this.SN0 + "', SN1='" + this.SN1 + "', SN2='" + this.SN2 + "'}";
    }
}
