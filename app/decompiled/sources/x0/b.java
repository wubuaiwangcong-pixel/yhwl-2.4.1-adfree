package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class b implements Serializable {

    @SerializedName("accId")
    private Integer accId;

    @SerializedName("addType")
    private String addType = "";

    @SerializedName("typeDesc")
    private String typeDesc = "";

    @SerializedName("dealDt")
    private String dealDt = "";

    @SerializedName("adMoney")
    private String adMoney = "";

    @SerializedName("statusId")
    private Integer statusId = -1;

    @SerializedName("statusDesc")
    private String statusDesc = "";

    @SerializedName("mark")
    private String mark = "";

    public String a() {
        return this.adMoney;
    }

    public String b() {
        return this.dealDt;
    }

    public String c() {
        return this.mark;
    }

    public String d() {
        return this.statusDesc;
    }

    public Integer e() {
        return this.statusId;
    }

    public void f(String str) {
        this.dealDt = str;
    }

    public void g(String str) {
        this.mark = str;
    }

    public String toString() {
        return "AdvMoneyInfoBean{addType='" + this.addType + "', typeDesc='" + this.typeDesc + "', dealDt='" + this.dealDt + "', adMoney='" + this.adMoney + "', accId=" + this.accId + ", statusId=" + this.statusId + ", statusDesc='" + this.statusDesc + "', mark='" + this.mark + "'}";
    }
}
