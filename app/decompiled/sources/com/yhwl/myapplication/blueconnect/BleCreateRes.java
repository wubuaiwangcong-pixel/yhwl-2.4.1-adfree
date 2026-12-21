package com.yhwl.myapplication.blueconnect;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleCreateRes {
    private String devFlag;
    private String orderId;
    private String rangeCode;
    private String returnCode;

    public String a() {
        return this.devFlag;
    }

    public int b() {
        return Integer.parseInt(this.orderId, 16);
    }

    public String c() {
        return this.rangeCode;
    }

    public String d() {
        return this.returnCode;
    }

    public BleCreateRes e(String str) {
        if (str == null) {
            return null;
        }
        try {
            this.orderId = str.substring(0, 8);
            this.devFlag = str.substring(8, 20);
            this.returnCode = str.substring(20, 22);
            this.rangeCode = str.substring(22, 30);
            return this;
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return "BleCreateRes{orderId='" + this.orderId + "', devFlag='" + this.devFlag + "', returnCode='" + this.returnCode + "', rangeCode='" + this.rangeCode + "'}";
    }
}
