package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class f implements Serializable {

    @SerializedName("cardNo")
    private String cardNo = "";

    public String a() {
        return this.cardNo;
    }

    public void b(String str) {
        this.cardNo = str;
    }
}
