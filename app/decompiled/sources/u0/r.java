package u0;

import android.text.format.Time;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class r {
    public static final Time a = new Time("Asia/Hong_Kong");

    public static String a() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public static boolean b(String str, String str2) {
        try {
            if (str.equals(str2)) {
                return true;
            }
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return LocalDateTime.parse(str, dateTimeFormatterOfPattern).isBefore(LocalDateTime.parse(str2, dateTimeFormatterOfPattern));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(String.format("时间格式错误！应为: yyyy-MM-dd HH:mm:ss。输入的时间: %s 或 %s", str, str2), e);
        }
    }
}
