package com.smartdigimkt.z3;

import android.text.TextUtils;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class b {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static a a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            int iHashCode = str.hashCode();
            if (iHashCode == 46730192) {
                str2 = str.equals("10010") ? "Ad request failed." : "Unknown error.";
            } else if (iHashCode == 48577204) {
                str.equals("30001");
            } else if (iHashCode != 47653683) {
                if (iHashCode != 47653684) {
                    if (iHashCode != 54118330) {
                        if (iHashCode != 54118331) {
                            switch (iHashCode) {
                                case 46730162:
                                    if (str.equals("10001")) {
                                        str2 = "Parameter error.";
                                    }
                                    break;
                                case 46730163:
                                    if (str.equals("10002")) {
                                        str2 = "SDK is not initialized.";
                                    }
                                    break;
                                case 46730164:
                                    if (str.equals("10003")) {
                                        str2 = "AppId or AppKey is empty.";
                                    }
                                    break;
                                case 46730165:
                                    if (str.equals("10004")) {
                                        str2 = "Ad slot is loading, please wait.";
                                    }
                                    break;
                                case 46730166:
                                    if (str.equals("10005")) {
                                        str2 = "Ad slot loading timeout.";
                                    }
                                    break;
                                case 46730167:
                                    if (str.equals("10006")) {
                                        str2 = "Ad slot strategy loading failed.";
                                    }
                                    break;
                                case 46730168:
                                    if (str.equals("10007")) {
                                        str2 = "Bid request timeout.";
                                    }
                                    break;
                                case 46730169:
                                    if (str.equals("10008")) {
                                        str2 = "Bid request failed.";
                                    }
                                    break;
                                case 46730170:
                                    if (str.equals("10009")) {
                                        str2 = "Mediation SDK request failed.";
                                    }
                                    break;
                            }
                        } else if (str.equals("90002")) {
                            str2 = "Possible network issue on device. Please check your network.";
                        }
                    } else if (str.equals("90001")) {
                        str2 = "Service status error.";
                    }
                } else if (str.equals("20002")) {
                    str2 = "Failed to display ad.";
                }
            } else if (str.equals("20001")) {
                str2 = "Ad is loaded but not ready.";
            }
        }
        return new a(str, str2);
    }
}
