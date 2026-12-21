package u0;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class t {
    public static boolean a(String str) {
        if (str != null && !"".equals(str) && str.length() != 0 && !str.equals("null")) {
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean b(String str) {
        return Pattern.compile("^((13[0-9])|(14[0-9])|(15[0-9])|(16[0-9])|(17[0-9])|(18[0-9])|(19[0-9]))\\d{8}$").matcher(str).matches();
    }
}
