package x0;

import java.io.Serializable;
import java.math.BigDecimal;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class as implements Serializable {
    private String appid;
    private String createTime;
    private String mchId;
    private String openid;
    private String outBillNo;
    private String state;
    private BigDecimal transferAmount;
    private String transferBillNo;
    private String transferRemark;
    private String updateTime;

    public String a() {
        return this.state;
    }
}
