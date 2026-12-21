package com.smartdigimkt.sdk.core.bridge.entity;

import com.smartdigimkt.a3.a;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class RequestInfoEntity extends BaseInfoEntity {

    @DataField("adsource_id")
    private String adsourceId;

    @DataField("bid_id")
    private String bidId;

    @DataField("bid_result_out_date_time")
    private long bidResultOutDateTime;

    @DataField("channel_from")
    private int channelFrom;

    @DataField("format")
    private int format;

    @DataField("group_id")
    private int groupId;

    @DataField("max_exclude_id_size")
    private int maxExcludeIdSize;

    @DataField("max_install_id_size")
    private int maxInstallIdSize;

    @DataField("network_firm_id")
    private int networkFirmId;

    @DataField("network_name")
    private String networkName;

    @DataField("origin_request_id")
    private String originRequestId;

    @DataField("placement_id")
    private String placementId;

    @DataField("request_id")
    private String requestId;

    @DataField("request_url")
    private String requestUrl;

    @DataField("tp_bid_id")
    private String tpBidId;

    @DataField("traffic_group_id")
    private int trafficGroupId;

    @DataField("unit_group_content")
    private String unitGroupContent;

    @DataField("x_c")
    private String x_c;

    public a convertToBaseAdRequestInfo() {
        a aVar = new a();
        aVar.b = this.placementId;
        aVar.c = this.format;
        aVar.d = this.trafficGroupId;
        aVar.e = this.groupId;
        aVar.f = this.adsourceId;
        aVar.g = this.requestId;
        aVar.h = this.originRequestId;
        aVar.i = this.x_c;
        aVar.j = this.bidId;
        aVar.k = this.networkFirmId;
        aVar.l = this.tpBidId;
        aVar.m = this.channelFrom;
        aVar.n = this.unitGroupContent;
        aVar.o = this.bidResultOutDateTime;
        aVar.p = this.requestUrl;
        aVar.q = this.maxInstallIdSize;
        aVar.r = this.maxExcludeIdSize;
        return aVar;
    }

    public int getNetworkFirmId() {
        return this.networkFirmId;
    }
}
