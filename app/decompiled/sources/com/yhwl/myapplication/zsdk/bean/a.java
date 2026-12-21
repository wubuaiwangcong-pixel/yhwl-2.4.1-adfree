package com.yhwl.myapplication.zsdk.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class a implements Serializable {

    @SerializedName("appDel")
    private Boolean appDel;

    @SerializedName("appOldVersion")
    private String appOldVersion;

    @SerializedName("appType")
    private int appType;

    @SerializedName("appUpgrade")
    private Integer appUpgrade;

    @SerializedName("appUrl")
    private String appUrl;

    @SerializedName("appVersion")
    private String appVersion;

    @SerializedName("createBy")
    private String createBy;

    @SerializedName("createTime")
    private String createTime;

    @SerializedName("id")
    private int id;

    @SerializedName("updateBy")
    private String updateBy;

    @SerializedName("updateTime")
    private String updateTime;

    public String a() {
        return this.appOldVersion;
    }

    public Integer b() {
        return Integer.valueOf(this.appType);
    }

    public Integer c() {
        return this.appUpgrade;
    }

    public String d() {
        return this.appUrl;
    }

    public String e() {
        return this.appVersion;
    }
}
