package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class aq implements Serializable {

    @SerializedName("perMoney")
    private String perMoney = "";

    @SerializedName("statusId")
    private String statusId = "";

    @SerializedName("orderId")
    private String orderId = "";

    @SerializedName("xfOrderId")
    private String xfOrderId = "";

    @SerializedName("xfDt")
    private String xfDt = "";

    @SerializedName("accId")
    private String accId = "";

    @SerializedName("xfMoney")
    private String xfMoney = "";

    @SerializedName("ykMoney")
    private String ykMoney = "";

    public String a() {
        return this.accId;
    }

    public String b() {
        String str = this.xfOrderId;
        if (str != null && !str.isEmpty()) {
            return this.xfOrderId;
        }
        String str2 = this.orderId;
        return str2 != null ? str2 : "";
    }

    public String c() {
        return this.xfDt;
    }
}
