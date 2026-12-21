package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class an implements Serializable {

    @SerializedName("ispid")
    private String ispid = "";

    @SerializedName("ispname")
    private String ispname = "";

    @SerializedName("devid")
    private String devid = "";

    @SerializedName("devname")
    private String devname = "";

    @SerializedName("isuse")
    private String isuse = "";

    @SerializedName("areaid")
    private String areaid = "";

    @SerializedName("areaname")
    private String areaname = "";

    @SerializedName("lastaccid")
    private String lastaccid = "";

    @SerializedName("devrealpic")
    private String devrealpic = "";

    @SerializedName("isadd")
    private String isadd = "";

    @SerializedName("isyk")
    private String isyk = "";

    @SerializedName("iszl")
    private String iszl = "";

    @SerializedName("txtypeid")
    private String txtypeid = "";

    @SerializedName("devpicid")
    private String devpicid = "";

    @SerializedName("devpicname")
    private String devpicname = "";

    @SerializedName("modeid")
    private String modeid = "";

    @SerializedName("devtypeid")
    private String devtypeid = "";

    @SerializedName("piTypeId")
    private String piTypeId = "";

    @SerializedName("listmoney")
    private String listmoney = "";

    @SerializedName("listvalue")
    private String listvalue = "";

    @SerializedName("listvalue1")
    private String listvalue1 = "";

    @SerializedName("listmaxvalue")
    private String listmaxvalue = "";

    @SerializedName("listother")
    private String listother = "";

    @SerializedName("descript")
    private String descript = "";

    @SerializedName("devMac")
    private String devMac = "";

    public String a() {
        return this.descript;
    }

    public String b() {
        return this.devMac;
    }

    public String c() {
        String strF = f();
        strF.getClass();
        switch (strF) {
            case "1":
                return "热水表";
            case "2":
                return "开水器";
            case "3":
                return "吹风机";
            case "4":
                return "洗衣机";
            case "5":
                return "足疗机";
            case "6":
                return "按摩椅";
            case "7":
                return "共享设备";
            default:
                return "未知设备";
        }
    }

    public String d() {
        return this.devid;
    }

    public String e() {
        return this.devname;
    }

    public String f() {
        return this.devpicid;
    }

    public String g() {
        return this.ispid;
    }

    public String h() {
        return this.isuse;
    }

    public String i() {
        return this.isyk;
    }

    public String j() {
        return this.lastaccid;
    }

    public String k() {
        return this.listmoney;
    }

    public String l() {
        return this.modeid;
    }

    public String m() {
        return this.txtypeid;
    }

    public void n(String str) {
        this.devMac = str;
    }
}
