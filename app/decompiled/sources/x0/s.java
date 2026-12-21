package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class s implements Serializable {

    @SerializedName("id")
    private String id = "";

    @SerializedName("userId")
    private String userId = "";

    @SerializedName("goodsId")
    private String goodsId = "";

    @SerializedName("goodsName")
    private String goodsName = "";

    @SerializedName("goodsPics")
    private String goodsPics = "";

    @SerializedName("goodsType")
    private String goodsType = "";

    @SerializedName("buyTotalPoint")
    private String buyTotalPoint = "";

    @SerializedName("buyTotalMoneny")
    private String buyTotalMoneny = "";

    @SerializedName("discountPoint")
    private String discountPoint = "";

    @SerializedName("payActualPoint")
    private String payActualPoint = "";

    @SerializedName("buyType")
    private String buyType = "";

    @SerializedName("payType")
    private String payType = "";

    @SerializedName("orderNo")
    private String orderNo = "";

    @SerializedName("payStatus")
    private String payStatus = "";

    @SerializedName("orderStatus")
    private String orderStatus = "";

    @SerializedName("paymentTime")
    private String paymentTime = "";

    @SerializedName("paymentMethod")
    private String paymentMethod = "";

    @SerializedName("receivableNo")
    private String receivableNo = "";

    @SerializedName("cancelRemark")
    private String cancelRemark = "";

    @SerializedName("goodsCodeId")
    private String goodsCodeId = "";

    @SerializedName("goodsCode")
    private String goodsCode = "";

    @SerializedName("cardNo")
    private String cardNo = "";

    @SerializedName("goodsAddress")
    private String goodsAddress = "";

    public String a() {
        return this.buyTotalPoint;
    }

    public String b() {
        return this.goodsCode;
    }

    public String c() {
        return this.cardNo;
    }

    public String d() {
        return this.goodsName;
    }

    public String e() {
        return this.goodsPics;
    }

    public String f() {
        return this.orderNo;
    }

    public String g() {
        return this.paymentTime;
    }

    public String h() {
        return this.goodsAddress;
    }
}
