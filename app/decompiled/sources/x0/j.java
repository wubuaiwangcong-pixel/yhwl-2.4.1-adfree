package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class j implements Serializable {

    @SerializedName("name")
    private String name = "";

    @SerializedName("path")
    private String path = "";

    @SerializedName("realName")
    private String realName = "";

    @SerializedName("fileUrl")
    private String fileUrl = "";

    @SerializedName("suffix")
    private String suffix = "";

    public String a() {
        return this.fileUrl;
    }
}
