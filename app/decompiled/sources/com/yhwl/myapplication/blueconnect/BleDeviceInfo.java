package com.yhwl.myapplication.blueconnect;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.umeng.analytics.pro.ek;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleDeviceInfo {
    private String devFlag;
    private String devStatus;
    private String moreDes;
    private String programVersion;
    private String returnCode;

    public String a() {
        return this.devFlag;
    }

    public String b() {
        return this.devStatus;
    }

    public Integer c() {
        String str = this.moreDes;
        if (str != null && !str.isEmpty()) {
            try {
                if (this.moreDes.length() == 2) {
                    return Integer.valueOf(Integer.parseInt(this.moreDes, 16));
                }
                if (this.moreDes.length() == 10) {
                    return Integer.valueOf(Integer.parseInt(this.moreDes.substring(0, 2), 16));
                }
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String d() {
        String str = this.devStatus;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case 1536:
                if (str.equals(BleErrorCode.RETURN_SUCCESS)) {
                    b = 0;
                }
                break;
            case 1537:
                if (str.equals("01")) {
                    b = 1;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    b = 2;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    b = 3;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    b = 4;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    b = 5;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    b = 6;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    b = 7;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    b = 8;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    b = 9;
                }
                break;
            case 1553:
                if (str.equals("0A")) {
                    b = 10;
                }
                break;
            case 1554:
                if (str.equals("0B")) {
                    b = 11;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b = 12;
                }
                break;
            case 1599:
                if (str.equals("21")) {
                    b = ek.k;
                }
                break;
            case 1600:
                if (str.equals("22")) {
                    b = ek.l;
                }
                break;
            case 1601:
                if (str.equals("23")) {
                    b = ek.m;
                }
                break;
            case 1629:
                if (str.equals("30")) {
                    b = ek.n;
                }
                break;
            case 1630:
                if (str.equals("31")) {
                    b = 17;
                }
                break;
            case 1631:
                if (str.equals("32")) {
                    b = 18;
                }
                break;
            case 1632:
                if (str.equals("33")) {
                    b = 19;
                }
                break;
            case 1633:
                if (str.equals("34")) {
                    b = 20;
                }
                break;
            case 1634:
                if (str.equals("35")) {
                    b = 21;
                }
                break;
        }
        switch (b) {
            case 0:
                return "空闲无记录";
            case 1:
                return "空闲有记录";
            case 2:
                return "订单在使用";
            case 3:
                return "设备坏";
            case 4:
                return "进水故障";
            case 5:
                return "排水故障";
            case 6:
                return "门盖打开";
            case 7:
                return "水位传感器故障";
            case 8:
                return "浸泡";
            case 9:
                return "洗涤";
            case 10:
                return "漂洗";
            case 11:
                return "脱水";
            case 12:
                return "制水中";
            case 13:
                return "左路使用";
            case 14:
                return "右路使用";
            case 15:
                return "两路都在使用";
            case 16:
                return "订单已下未启动";
            case 17:
                return "左路使用";
            case ConstantsAPI.COMMAND_SUBSCRIBE_MESSAGE /* 18 */:
                return "右路使用";
            case 19:
                return "两路都在使用";
            case 20:
                return "左路在用加一个未使用订单";
            case ConstantsAPI.COMMAND_NON_TAX_PAY /* 21 */:
                return "右路在用加一个未使用订单";
            default:
                return null;
        }
    }

    public BleDeviceInfo e(String str) {
        if (str == null) {
            return null;
        }
        try {
            this.devFlag = str.substring(0, 12);
            this.returnCode = str.substring(12, 14);
            this.devStatus = str.substring(14, 16);
            this.programVersion = str.substring(16, 20);
            this.moreDes = str.substring(20, Math.min(str.length(), 32));
            return this;
        } catch (Exception unused) {
            return null;
        }
    }

    public String toString() {
        return "BleDeviceInfo{devFlag='" + this.devFlag + "', devStatus='" + this.devStatus + "', returnCode='" + this.returnCode + "', programVersion='" + this.programVersion + "', moreDes='" + this.moreDes + "'}";
    }
}
