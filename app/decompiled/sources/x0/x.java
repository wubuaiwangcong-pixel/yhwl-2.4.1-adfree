package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class x implements Serializable {

    @SerializedName("repTitle")
    private String repTitle = "";

    @SerializedName("dealId")
    private Integer dealId = 0;

    @SerializedName("dealEndDt")
    private String dealEndDt = "";

    @SerializedName("repDt")
    private String repDt = "";

    @SerializedName("repContent")
    private String repContent = "";

    @SerializedName("devName")
    private String devName = "";

    @SerializedName("dealDesc")
    private String dealDesc = "";

    @SerializedName("dealRlt")
    private String dealRlt = "";

    @SerializedName("ispId")
    private Integer ispId = 0;

    public String a() {
        return this.dealEndDt;
    }

    public String b() {
        return this.dealRlt;
    }

    public String c() {
        return this.repContent;
    }

    public String d() {
        return this.repDt;
    }

    public String e() {
        return this.repTitle;
    }
}
