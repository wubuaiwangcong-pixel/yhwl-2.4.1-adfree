package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class aa implements Serializable {

    @SerializedName("givenLst")
    private String givenLst;

    @SerializedName("helpOPTel")
    private String helpOPTel;

    @SerializedName("ispName")
    private String ispName;

    @SerializedName("ivtName")
    private String ivtName;

    @SerializedName("picLst")
    private String picLst;

    @SerializedName("smLst")
    private String smLst;

    @SerializedName("isDirectXF")
    private Integer isDirectXF = 0;

    @SerializedName("isAddSaveGiven")
    private Integer isAddSaveGiven = 0;

    @SerializedName("isYKT")
    private Integer isYKT = 0;

    @SerializedName("depositMoney")
    private Integer depositMoney = 0;

    @SerializedName("isReCode")
    private Integer isReCode = 0;

    @SerializedName("dayType")
    private Integer dayType = 0;

    @SerializedName("isAutoRst")
    private Integer isAutoRst = 0;

    @SerializedName("isShowAd")
    private Integer isShowAd = 0;

    @SerializedName("dayFree")
    private Integer dayFree = 0;

    @SerializedName("sysUseFlag")
    private Integer sysUseFlag = 0;

    @SerializedName("isForce")
    private Integer isForce = 0;

    @SerializedName("ispost")
    private Integer ispost = 0;

    @SerializedName("isStopZL")
    private Integer isStopZL = 0;

    @SerializedName("isDownAll")
    private Integer isDownAll = 0;

    public Integer a() {
        return this.depositMoney;
    }

    public String b() {
        return this.givenLst;
    }

    public String c() {
        return this.helpOPTel;
    }

    public Integer d() {
        return this.isAutoRst;
    }

    public Integer e() {
        return this.isDirectXF;
    }

    public Integer f() {
        return this.isYKT;
    }

    public String g() {
        return this.ispName;
    }

    public String h() {
        return this.ivtName;
    }

    public String i() {
        return this.smLst;
    }

    public Integer j() {
        return this.sysUseFlag;
    }

    public String toString() {
        return "SysParaBean{isDirectXF=" + this.isDirectXF + ", isAddSaveGiven=" + this.isAddSaveGiven + ", isYKT=" + this.isYKT + ", depositMoney=" + this.depositMoney + ", isReCode=" + this.isReCode + ", dayType=" + this.dayType + ", isAutoRst=" + this.isAutoRst + ", isShowAd=" + this.isShowAd + ", dayFree=" + this.dayFree + ", sysUseFlag=" + this.sysUseFlag + ", isForce=" + this.isForce + ", ispost=" + this.ispost + ", isStopZL=" + this.isStopZL + ", isDownAll=" + this.isDownAll + ", ispName='" + this.ispName + "', smLst='" + this.smLst + "', givenLst='" + this.givenLst + "', picLst='" + this.picLst + "', helpOPTel='" + this.helpOPTel + "', ivtName='" + this.ivtName + "'}";
    }
}
