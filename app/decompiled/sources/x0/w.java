package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class w implements Serializable {

    @SerializedName("sqMoney")
    private String sqMoney = "";

    @SerializedName("statusId")
    private String statusId = "";

    @SerializedName("depositMr")
    private String depositMr = "";

    @SerializedName("statusName")
    private String statusName = "";

    @SerializedName("rstDt")
    private String rstDt = "";

    public String a() {
        return this.rstDt;
    }

    public String b() {
        return this.sqMoney;
    }

    public String c() {
        return this.statusName;
    }
}
