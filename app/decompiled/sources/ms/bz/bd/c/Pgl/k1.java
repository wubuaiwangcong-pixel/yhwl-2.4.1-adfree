package ms.bz.bd.c.Pgl;

import kotlin.text.Typography;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class k1 {
    static {
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "df1584", new byte[]{78, 56, 3, 31, 58});
    }

    public static String n(String str) {
        return (str == null || str.length() <= 0) ? "" : str.trim().replace('\'', ' ').replace(Typography.quote, ' ').replace('\r', ' ').replace('\n', ' ');
    }
}
