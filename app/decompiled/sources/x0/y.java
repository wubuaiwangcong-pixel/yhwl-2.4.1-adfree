package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class y implements Serializable {

    @SerializedName("sNum")
    private Integer sNum = 0;

    @SerializedName("errName")
    private String errName = "";

    public String a() {
        return this.errName;
    }
}
