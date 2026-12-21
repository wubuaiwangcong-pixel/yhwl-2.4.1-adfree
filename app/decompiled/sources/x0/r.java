package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class r implements Serializable {

    @SerializedName("openId")
    private String openId = "";

    @SerializedName("uId")
    private String uId = "";

    @SerializedName("accId")
    private Integer accId = -1;

    @SerializedName("ispId")
    private Integer ispId = -1;

    public Integer a() {
        return this.accId;
    }

    public Integer b() {
        return this.ispId;
    }

    public String toString() {
        return "OpenIdByCodeBean{openId='" + this.openId + "', uId='" + this.uId + "', accId=" + this.accId + ", ispId=" + this.ispId + '}';
    }
}
