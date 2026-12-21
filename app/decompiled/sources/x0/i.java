package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class i implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("buyMoneny")
    private String buyMoneny = "";

    @SerializedName("buyPoint")
    private String buyPoint = "";

    @SerializedName("bigBuyNum")
    private String bigBuyNum = "";

    @SerializedName("goodsContent")
    private String goodsContent = "";

    @SerializedName("goodsFaceImg")
    private String goodsFaceImg = "";

    @SerializedName("goodsName")
    private String goodsName = "";

    @SerializedName("goodsNum")
    private String goodsNum = "";

    @SerializedName("goodsPics")
    private String goodsPics = "";

    @SerializedName("goodsShow")
    private boolean goodsShow = true;

    @SerializedName("goodsType")
    private String goodsType = "";

    @SerializedName("linkFile")
    private String linkFile = "";

    @SerializedName("linkType")
    private String linkType = "";

    public String a() {
        return this.bigBuyNum;
    }

    public String b() {
        return this.buyPoint;
    }

    public String c() {
        return this.goodsContent;
    }

    public String d() {
        return this.goodsName;
    }

    public String e() {
        return this.goodsPics;
    }

    public String f() {
        return this.id;
    }
}
