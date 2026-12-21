package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class g implements Serializable {

    @SerializedName("orderId")
    private String orderId = "";

    @SerializedName("retCode")
    private String retCode = "";

    @SerializedName("retMsg")
    private String retMsg = "";

    public String a() {
        return this.orderId;
    }

    public String toString() {
        return "CheckXfOrderBean{orderId='" + this.orderId + "', retCode='" + this.retCode + "', retMsg='" + this.retMsg + "'}";
    }
}
