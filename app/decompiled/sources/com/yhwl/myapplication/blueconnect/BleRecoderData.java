package com.yhwl.myapplication.blueconnect;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleRecoderData {
    private String endStatus;
    private String fl;
    private String orderId;
    private String reAmount;
    private String xfModel;

    public String a() {
        return String.valueOf(Integer.parseInt(this.orderId, 16));
    }

    public String b() {
        return String.valueOf(Integer.parseInt(this.reAmount, 16));
    }

    public BleRecoderData c(String str) {
        if (str == null) {
            return null;
        }
        try {
            this.orderId = str.substring(0, 8);
            this.reAmount = str.substring(8, 16);
            this.endStatus = str.substring(16, 18);
            this.fl = str.substring(18, 24);
            this.xfModel = str.substring(24, 26);
            return this;
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return "BleRecoderData{orderId='" + this.orderId + "', endStatus='" + this.endStatus + "', reAmount='" + this.reAmount + "', fl='" + this.fl + "', xfModel='" + this.xfModel + "'}";
    }
}
