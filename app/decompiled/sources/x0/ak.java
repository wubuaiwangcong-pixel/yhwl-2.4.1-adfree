package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class ak implements Serializable {

    @SerializedName("avatarName")
    private String avatarName = "";

    @SerializedName("createBy")
    private String createBy = "";

    @SerializedName("createTime")
    private String createTime = "";

    @SerializedName("gender")
    private String gender = "";

    @SerializedName("nickName")
    private String nickName = "";

    @SerializedName("thirdOpenId")
    private String thirdOpenId = "";

    @SerializedName("unionId")
    private String unionId = "";

    public String a() {
        return this.avatarName;
    }

    public String toString() {
        return "WxUserInfoBean{avatarName='" + this.avatarName + "', createBy='" + this.createBy + "', createTime='" + this.createTime + "', gender='" + this.gender + "', nickName='" + this.nickName + "', thirdOpenId='" + this.thirdOpenId + "', unionId='" + this.unionId + "'}";
    }
}
