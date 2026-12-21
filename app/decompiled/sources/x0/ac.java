package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ac implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("isGet")
    private boolean isGet = false;

    @SerializedName("fromMyList")
    private boolean fromMyList = false;

    @SerializedName("isShow")
    private Integer isShow = 0;

    public String a() {
        return this.id;
    }

    public Integer b() {
        return this.isShow;
    }

    public boolean c() {
        return this.fromMyList;
    }

    public boolean d() {
        return this.isGet;
    }

    public void e(boolean z) {
        this.fromMyList = z;
    }

    public void f(boolean z) {
        this.isGet = z;
    }

    public void g(String str) {
        this.id = str;
    }

    public void h(Integer num) {
        this.isShow = num;
    }
}
