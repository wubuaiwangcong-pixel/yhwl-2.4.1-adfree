package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class q implements Serializable {

    @SerializedName("repDt")
    private String repDt = "";

    @SerializedName("repTitle")
    private String repTitle = "";

    @SerializedName("repContent")
    private String repContent = "";

    public String a() {
        return this.repContent;
    }

    public String b() {
        return this.repDt;
    }

    public String c() {
        return this.repTitle;
    }
}
