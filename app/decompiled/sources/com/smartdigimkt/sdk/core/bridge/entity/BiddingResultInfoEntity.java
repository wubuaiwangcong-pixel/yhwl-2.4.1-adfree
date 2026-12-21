package com.smartdigimkt.sdk.core.bridge.entity;

import com.smartdigimkt.d3.a;
import com.smartdigimkt.d3.b;
import com.smartdigimkt.d3.c;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BiddingResultInfoEntity extends BaseInfoEntity {

    @DataField("ad_source_id")
    private String adSourceId;

    @DataField("a_r")
    private double adxRecoverRate;

    @DataField("cny_ecpm_api")
    private double cnyEcpmApi;

    @DataField("cur")
    private String curreny;

    @DataField("cur_rate")
    private double currenyRate;

    @DataField("burl")
    private String displayNoticeUrl;

    @DataField("burl_win")
    private String displayWinNoticeUrl;

    @DataField("ecpm_api")
    private double ecpmApi;

    @DataField("e_c")
    private String ecpmEncInfo;

    @DataField("e_c_id")
    private int ecpmEncPvtKeyServerId;

    @DataField("err_code")
    private int errorCode;

    @DataField("err_msg")
    private String errorMsg;

    @DataField("expire")
    private long expireTime;

    @DataField("is_send_winurl")
    private boolean hasSendWinOrLossUrl;

    @DataField("is_success")
    private boolean isSuccess;

    @DataField("lurl")
    private String loseNoticeUrl;

    @DataField("nw_firm_id")
    private int networkFirmId;

    @DataField("unit_id")
    private String networkUnitId;

    @DataField("offer_data")
    private String offerData;

    @DataField("origin_price")
    private double originPrice;

    @DataField("origin_request_id")
    private String originRequestId;

    @DataField("out_data_time")
    private long outDateTime;

    @DataField("deal_id")
    private String pmpOrderId;

    @DataField("deal_pri")
    private int pmpPriority;

    @DataField("deal_type_int")
    private int pmpType;

    @DataField("deal_type")
    private String pmpTypeString;

    @DataField("precision")
    private String precision;

    @DataField(DeepLinkPresetEvent.UMEventParamPrice)
    private Double price;

    @DataField("request_id")
    private String requestId;

    @DataField("req_url")
    private String requestUrl;

    @DataField("cny_e_c")
    private String rmbEcpmEncInfo;

    @DataField("cny_price")
    private double rmbPrice;

    @DataField("s_pty")
    private double sortPrice;

    @DataField("bid_id")
    private String token;

    @DataField("tp_bid_id")
    private String tpBidId;

    @DataField("bd_type")
    private int useType;

    @DataField("nurl")
    private String winNoticeUrl;

    @DataField("x_c")
    private String x_c;

    public c converToBiddingResult() {
        c cVar = new c(this.isSuccess, this.sortPrice, this.price.doubleValue(), this.tpBidId, this.winNoticeUrl, this.loseNoticeUrl, this.displayNoticeUrl, this.errorMsg);
        ((a) cVar).e = this.token;
        ((a) cVar).g = this.winNoticeUrl;
        ((a) cVar).h = this.loseNoticeUrl;
        ((a) cVar).f = this.errorMsg;
        ((b) cVar).n = this.curreny;
        ((b) cVar).o = this.networkUnitId;
        ((b) cVar).p = this.networkFirmId;
        ((b) cVar).m = this.errorCode;
        ((b) cVar).q = this.expireTime;
        ((b) cVar).r = this.outDateTime;
        ((b) cVar).y = this.offerData;
        ((b) cVar).s = this.tpBidId;
        ((b) cVar).z = this.displayWinNoticeUrl;
        ((b) cVar).A = this.adSourceId;
        ((b) cVar).B = this.currenyRate;
        ((b) cVar).C = this.ecpmApi;
        ((b) cVar).D = this.cnyEcpmApi;
        ((b) cVar).E = this.precision;
        ((b) cVar).t = this.requestUrl;
        ((a) cVar).k = this.useType;
        ((a) cVar).b = this.originPrice;
        ((a) cVar).l = this.rmbPrice;
        ((b) cVar).G = this.adxRecoverRate;
        ((b) cVar).F = this.requestId;
        ((b) cVar).M = this.pmpTypeString;
        ((b) cVar).N = this.pmpType;
        ((b) cVar).O = this.pmpOrderId;
        ((b) cVar).P = this.pmpPriority;
        ((a) cVar).j = this.originRequestId;
        ((b) cVar).Q = this.x_c;
        ((b) cVar).I = this.ecpmEncInfo;
        ((b) cVar).K = this.rmbEcpmEncInfo;
        ((b) cVar).J = this.ecpmEncPvtKeyServerId;
        return cVar;
    }

    public String getToken() {
        return this.token;
    }
}
