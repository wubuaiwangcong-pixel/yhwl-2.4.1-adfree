package com.umeng.analytics.pro;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class dy {
    public final String a;
    public final byte b;
    public final short c;

    public dy() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(dy dyVar) {
        return this.b == dyVar.b && this.c == dyVar.c;
    }

    public String toString() {
        return "<TField name:'" + this.a + "' type:" + ((int) this.b) + " field-id:" + ((int) this.c) + ">";
    }

    public dy(String str, byte b, short s) {
        this.a = str;
        this.b = b;
        this.c = s;
    }
}
