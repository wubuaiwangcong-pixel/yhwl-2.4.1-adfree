package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class t implements Serializable {

    @SerializedName("createBy")
    String createBy;

    @SerializedName("createTime")
    String createTime;

    @SerializedName("id")
    Integer id;

    @SerializedName("pointBelong")
    Integer pointBelong;

    @SerializedName("pointName")
    String pointName;

    @SerializedName("pointScore")
    Integer pointScore;

    @SerializedName("pointShow")
    Boolean pointShow;

    @SerializedName("updateBy")
    String updateBy;

    @SerializedName("updateTime")
    String updateTime;

    public Integer a() {
        return this.id;
    }

    public Integer b() {
        return this.pointScore;
    }

    public String toString() {
        return "PointRuleInfoBean{createBy='" + this.createBy + "', createTime='" + this.createTime + "', id=" + this.id + ", pointBelong=" + this.pointBelong + ", pointName='" + this.pointName + "', pointScore=" + this.pointScore + ", pointShow=" + this.pointShow + ", updateBy='" + this.updateBy + "', updateTime='" + this.updateTime + "'}";
    }
}
