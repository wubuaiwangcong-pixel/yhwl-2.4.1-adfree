package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class u implements Serializable {

    @SerializedName("accId")
    Long accId;

    @SerializedName("accPoints")
    Integer accPoints;

    public String toString() {
        return "PointBean{accId=" + this.accId + ", accPoints=" + this.accPoints + '}';
    }
}
