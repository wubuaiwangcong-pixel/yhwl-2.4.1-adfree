package com.yhwl.myapplication.blueconnect;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleErrorCode {
    public static final String A01 = "报错提示：A01";
    public static final String A02 = "报错提示：A02";
    public static final String A03 = "报错提示：A03";
    public static final String A04 = "报错提示：A04";
    public static final String A05 = "报错提示：A05";
    public static final String A06 = "报错提示：A06";
    public static final String A07 = "报错提示：A07";
    public static final String A08 = "报错提示：A08";
    public static final String A09 = "报错提示：A09";
    public static final String A10 = "报错提示：A10";
    public static final String B01 = "报错提示：B01";
    public static final String B02 = "报错提示：B02";
    public static final String B03 = "报错提示：B03";
    public static final String B04 = "报错提示：B04";
    public static final String B05 = "报错提示：B05";
    public static final String B06 = "报错提示：B06";
    public static final String B07 = "报错提示：B07";
    public static final String RETURN_SUCCESS = "00";
    public static final String VERSION = "50";

    public static class ConfirmOrderResult {
        public BleConfirmRes data;
        public String errorCode;
        public boolean success;

        public ConfirmOrderResult(boolean z, String str, BleConfirmRes bleConfirmRes) {
            this.success = z;
            this.errorCode = str;
            this.data = bleConfirmRes;
        }
    }

    public static class CreateOrderResult {
        public BleCreateRes data;
        public String errorCode;
        public boolean success;

        public CreateOrderResult(boolean z, String str, BleCreateRes bleCreateRes) {
            this.success = z;
            this.errorCode = str;
            this.data = bleCreateRes;
        }
    }

    public static ConfirmOrderResult a(String str, int i, int i2, int i3) {
        if (str == null) {
            return new ConfirmOrderResult(false, A10, null);
        }
        BleConfirmRes bleConfirmResD = new BleConfirmRes().d(str);
        if (bleConfirmResD == null) {
            return new ConfirmOrderResult(false, B02, null);
        }
        String strC = bleConfirmResD.c();
        if (strC == null) {
            return new ConfirmOrderResult(false, B02, bleConfirmResD);
        }
        if (strC.equals(RETURN_SUCCESS)) {
            if (bleConfirmResD.b() != null && i > 0 && bleConfirmResD.b().intValue() != i) {
                return new ConfirmOrderResult(false, B06, bleConfirmResD);
            }
            try {
                String strA = bleConfirmResD.a();
                if (strA != null && strA.length() >= 12) {
                    int i4 = Integer.parseInt(strA.substring(0, 4), 16);
                    int i5 = Integer.parseInt(strA.substring(4, 12), 16);
                    if (i4 != i2 || i5 != i3) {
                        return new ConfirmOrderResult(false, B07, bleConfirmResD);
                    }
                }
            } catch (Exception unused) {
            }
            return new ConfirmOrderResult(true, null, bleConfirmResD);
        }
        switch (strC) {
            case "01":
                return new ConfirmOrderResult(false, A01, bleConfirmResD);
            case "02":
                return new ConfirmOrderResult(false, A02, bleConfirmResD);
            case "07":
                return new ConfirmOrderResult(false, A07, bleConfirmResD);
            default:
                return new ConfirmOrderResult(false, "报错提示：A" + strC, bleConfirmResD);
        }
    }

    public static CreateOrderResult b(String str, int i, int i2, int i3) {
        if (str == null) {
            return new CreateOrderResult(false, A10, null);
        }
        BleCreateRes bleCreateResE = new BleCreateRes().e(str);
        if (bleCreateResE == null) {
            return new CreateOrderResult(false, B02, null);
        }
        String strD = bleCreateResE.d();
        if (strD == null) {
            return new CreateOrderResult(false, B02, bleCreateResE);
        }
        byte b = 1;
        if (strD.equals(RETURN_SUCCESS)) {
            if (bleCreateResE.b() != i && i > 0) {
                return new CreateOrderResult(false, B04, bleCreateResE);
            }
            try {
                String strA = bleCreateResE.a();
                if (strA != null && strA.length() >= 12) {
                    int i4 = Integer.parseInt(strA.substring(0, 4), 16);
                    int i5 = Integer.parseInt(strA.substring(4, 12), 16);
                    if (i4 != i2 || i5 != i3) {
                        return new CreateOrderResult(false, B05, bleCreateResE);
                    }
                }
            } catch (Exception unused) {
            }
            return new CreateOrderResult(true, null, bleCreateResE);
        }
        switch (strD.hashCode()) {
            case 1539:
                b = !strD.equals("03") ? (byte) -1 : (byte) 0;
                break;
            case 1540:
                if (!strD.equals("04")) {
                    b = -1;
                }
                break;
            case 1541:
                b = !strD.equals("05") ? (byte) -1 : (byte) 2;
                break;
            case 1542:
                b = !strD.equals("06") ? (byte) -1 : (byte) 3;
                break;
            case 1543:
            default:
                b = -1;
                break;
            case 1544:
                b = !strD.equals("08") ? (byte) -1 : (byte) 4;
                break;
            case 1545:
                b = !strD.equals("09") ? (byte) -1 : (byte) 5;
                break;
        }
        switch (b) {
            case 0:
                return new CreateOrderResult(false, A03, bleCreateResE);
            case 1:
                return new CreateOrderResult(false, A04, bleCreateResE);
            case 2:
                return new CreateOrderResult(false, A05, bleCreateResE);
            case 3:
                return new CreateOrderResult(false, A06, bleCreateResE);
            case 4:
                return new CreateOrderResult(false, A08, bleCreateResE);
            case 5:
                return new CreateOrderResult(false, A09, bleCreateResE);
            default:
                return new CreateOrderResult(false, "报错提示：A" + strD, bleCreateResE);
        }
    }

    public static String c(String str) {
        return A10.equals(str) ? "07" : "08";
    }

    public static String d(String str) {
        return A10.equals(str) ? "05" : "06";
    }
}
