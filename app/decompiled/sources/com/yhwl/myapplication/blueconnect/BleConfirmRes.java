package com.yhwl.myapplication.blueconnect;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleConfirmRes {
    private String devFlag;
    private String orderId;
    private String returnCode;

    public String a() {
        return this.devFlag;
    }

    public Integer b() {
        return Integer.valueOf(Integer.parseInt(this.orderId, 16));
    }

    public String c() {
        return this.returnCode;
    }

    public BleConfirmRes d(String str) {
        if (str == null) {
            return null;
        }
        try {
            this.orderId = str.substring(0, 8);
            this.devFlag = str.substring(8, 20);
            this.returnCode = str.substring(20, 22);
            return this;
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return "BleConfirmRes{orderId='" + this.orderId + "', devFlag='" + this.devFlag + "', returnCode='" + this.returnCode + "'}";
    }
}
