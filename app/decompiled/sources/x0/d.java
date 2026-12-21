package x0;

import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class d implements Serializable {
    private int code = 0;
    private String msg = "";
    private String datas = "";
    private int pageTotal = 0;
    private boolean hasmore = false;

    public int a() {
        return this.code;
    }

    public String b() {
        return this.datas;
    }

    public String c() {
        return this.msg;
    }

    public void d(int i) {
        this.code = i;
    }

    public void e(String str) {
        this.datas = str;
    }

    public void f(boolean z) {
        this.hasmore = z;
    }

    public void g(String str) {
        this.msg = str;
    }

    public void h(int i) {
        this.pageTotal = i;
    }

    public String toString() {
        return "BaseBean{code=" + this.code + ", msg='" + this.msg + "', datas='" + this.datas + "', pageTotal=" + this.pageTotal + ", hasmore=" + this.hasmore + '}';
    }
}
