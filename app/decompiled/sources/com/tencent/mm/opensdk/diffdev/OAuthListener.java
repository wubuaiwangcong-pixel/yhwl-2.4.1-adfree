package com.tencent.mm.opensdk.diffdev;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public interface OAuthListener {
    void onAuthFinish(OAuthErrCode oAuthErrCode, String str);

    void onAuthGotQrcode(String str, byte[] bArr);

    void onQrcodeScanned();
}
