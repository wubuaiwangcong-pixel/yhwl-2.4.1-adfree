package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class am implements Serializable {

    @SerializedName("retCode")
    private Integer retCode = 0;

    @SerializedName("retMsg")
    private String retMsg = "";

    @SerializedName("retDesc")
    private String retDesc = "";

    public Integer a() {
        return this.retCode;
    }

    public String b() {
        return this.retMsg;
    }

    public void c(Integer num) {
        this.retCode = num;
    }

    public void d(String str) {
        this.retMsg = str;
    }

    public String c() {
        return this.retDesc;
    }
}
