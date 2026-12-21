package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class al implements Serializable {

    @SerializedName("transfer_bill_no")
    private String transfer_bill_no = "";

    @SerializedName("create_time")
    private String create_time = "";

    @SerializedName("out_bill_no")
    private String out_bill_no = "";

    @SerializedName("state")
    private String state = "";

    @SerializedName("package_info")
    private String package_info = "";

    public String a() {
        return this.out_bill_no;
    }

    public String b() {
        return this.package_info;
    }
}
