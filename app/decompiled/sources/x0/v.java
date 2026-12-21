package x0;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class v {
    private String devId;
    private String devMac;
    private String devName;
    private String devPicId;
    private String ispId;
    private long timestamp;
    private long useTime;

    public v(String str, String str2, String str3, String str4, String str5) {
        this.devId = str;
        this.devMac = str2;
        this.devName = str3;
        this.devPicId = str4;
        this.ispId = str5;
    }

    public String a() {
        return this.devMac;
    }

    public String b() {
        return this.devName;
    }

    public String c() {
        return this.devPicId;
    }

    public String d() {
        return this.ispId;
    }

    public long e() {
        return this.timestamp;
    }

    public long f() {
        return this.useTime;
    }
}
