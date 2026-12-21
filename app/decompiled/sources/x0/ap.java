package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ap implements Serializable {

    @SerializedName("orderId")
    private String orderId = "";

    @SerializedName("xfOrderId")
    private String xfOrderId = "";

    public String a() {
        String str = this.orderId;
        if (str != null && !str.isEmpty()) {
            return this.orderId;
        }
        String str2 = this.xfOrderId;
        return str2 != null ? str2 : "";
    }
}
