package x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class z implements Serializable {

    @SerializedName("seller_info")
    private a sellerInfo = null;

    @SerializedName("store_info")
    private c storeInfo = null;

    @SerializedName("statics")
    private b statics = null;

    public static class a {

        @SerializedName("seller_id")
        private String sellerId = "";

        @SerializedName("seller_name")
        private String sellerName = "";

        @SerializedName("member_id")
        private String memberId = "";

        @SerializedName("seller_group_id")
        private String sellerGroupId = "";

        @SerializedName("store_id")
        private String storeId = "";

        @SerializedName("is_admin")
        private String isAdmin = "";

        @SerializedName("seller_quicklink")
        private String sellerQuicklink = "";

        @SerializedName("last_login_time")
        private String lastLoginTime = "";

        @SerializedName("is_client")
        private String isClient = "";

        @SerializedName("client_type")
        private String clientType = "";

        @SerializedName("last_login_time_fmt")
        private String lastLoginTimeFmt = "";

        @SerializedName("order_nopay_count")
        private String orderNopayCount = "";

        @SerializedName("order_noreceipt_count")
        private String orderNoreceiptCount = "";
    }

    public static class b {

        @SerializedName("goodscount")
        private String goodscount = "";

        @SerializedName("online")
        private String online = "";

        @SerializedName("waitverify")
        private String waitverify = "";

        @SerializedName("verifyfail")
        private String verifyfail = "";

        @SerializedName("offline")
        private String offline = "";

        @SerializedName("lockup")
        private String lockup = "";

        @SerializedName("imagecount")
        private String imagecount = "";

        @SerializedName("consult")
        private String consult = "";

        @SerializedName("progressing")
        private String progressing = "";

        @SerializedName("payment")
        private String payment = "";

        @SerializedName("delivery")
        private String delivery = "";

        @SerializedName("refund_lock")
        private String refundLock = "";

        @SerializedName("refund")
        private String refund = "";

        @SerializedName("return_lock")
        private String returnLock = "";

        @SerializedName("return")
        private String returnX = "";

        @SerializedName("complain")
        private String complain = "";

        @SerializedName("bill_confirm")
        private String billConfirm = "";
    }

    public static class c {

        @SerializedName("store_id")
        private String storeId = "";

        @SerializedName("store_name")
        private String storeName = "";

        @SerializedName("grade_id")
        private String gradeId = "";

        @SerializedName("member_id")
        private String memberId = "";

        @SerializedName("member_name")
        private String memberName = "";

        @SerializedName("seller_name")
        private String sellerName = "";

        @SerializedName("sc_id")
        private String scId = "";

        @SerializedName("store_company_name")
        private String storeCompanyName = "";

        @SerializedName("province_id")
        private String provinceId = "";

        @SerializedName("area_info")
        private String areaInfo = "";

        @SerializedName("store_address")
        private String storeAddress = "";

        @SerializedName("store_zip")
        private String storeZip = "";

        @SerializedName("store_state")
        private String storeState = "";

        @SerializedName("store_close_info")
        private String storeCloseInfo = "";

        @SerializedName("store_sort")
        private String storeSort = "";

        @SerializedName("store_time")
        private String storeTime = "";

        @SerializedName("store_end_time")
        private String storeEndTime = "";

        @SerializedName("store_label")
        private String storeLabel = "";

        @SerializedName("store_banner")
        private String storeBanner = "";

        @SerializedName("store_avatar")
        private String storeAvatar = "";

        @SerializedName("store_keywords")
        private String storeKeywords = "";

        @SerializedName("store_description")
        private String storeDescription = "";

        @SerializedName("store_qq")
        private String storeQq = "";

        @SerializedName("store_ww")
        private String storeWw = "";

        @SerializedName("store_phone")
        private String storePhone = "";

        @SerializedName("store_zy")
        private String storeZy = "";

        @SerializedName("store_domain")
        private String storeDomain = "";

        @SerializedName("store_domain_times")
        private String storeDomainTimes = "";

        @SerializedName("store_recommend")
        private String storeRecommend = "";

        @SerializedName("store_theme")
        private String storeTheme = "";

        @SerializedName("store_credit")
        private C0051c storeCredit = null;

        @SerializedName("store_desccredit")
        private String storeDesccredit = "";

        @SerializedName("store_servicecredit")
        private String storeServicecredit = "";

        @SerializedName("store_deliverycredit")
        private String storeDeliverycredit = "";

        @SerializedName("store_collect")
        private String storeCollect = "";

        @SerializedName("store_slide")
        private String storeSlide = "";

        @SerializedName("store_slide_url")
        private String storeSlideUrl = "";

        @SerializedName("store_stamp")
        private String storeStamp = "";

        @SerializedName("store_printdesc")
        private String storePrintdesc = "";

        @SerializedName("store_sales")
        private String storeSales = "";

        @SerializedName("store_workingtime")
        private String storeWorkingtime = "";

        @SerializedName("store_free_price")
        private String storeFreePrice = "";

        @SerializedName("store_free_time")
        private String storeFreeTime = "";

        @SerializedName("store_decoration_switch")
        private String storeDecorationSwitch = "";

        @SerializedName("store_decoration_only")
        private String storeDecorationOnly = "";

        @SerializedName("store_decoration_image_count")
        private String storeDecorationImageCount = "";

        @SerializedName("is_own_shop")
        private String isOwnShop = "";

        @SerializedName("bind_all_gc")
        private String bindAllGc = "";

        @SerializedName("store_vrcode_prefix")
        private String storeVrcodePrefix = "";

        @SerializedName("mb_title_img")
        private String mbTitleImg = "";

        @SerializedName("mb_sliders")
        private String mbSliders = "";

        @SerializedName("left_bar_type")
        private String leftBarType = "";

        @SerializedName("deliver_region")
        private String deliverRegion = "";

        @SerializedName("is_distribution")
        private String isDistribution = "";

        @SerializedName("is_person")
        private String isPerson = "";

        @SerializedName("mb_store_decoration_switch")
        private String mbStoreDecorationSwitch = "";

        @SerializedName("goods_count")
        private String goodsCount = "";

        @SerializedName("store_credit_average")
        private String storeCreditAverage = "";

        @SerializedName("store_credit_percent")
        private String storeCreditPercent = "";

        @SerializedName("grade_name")
        private String gradeName = "";

        @SerializedName("grade_goodslimit")
        private String gradeGoodslimit = "";

        @SerializedName("grade_albumlimit")
        private String gradeAlbumlimit = "";

        @SerializedName("daily_sales")
        private a dailySales = null;

        @SerializedName("monthly_sales")
        private b monthlySales = null;

        public static class a {

            @SerializedName("ordernum")
            private String ordernum = "";

            @SerializedName("orderamount")
            private String orderamount = "";
        }

        public static class b {

            @SerializedName("ordernum")
            private String ordernum = "";

            @SerializedName("orderamount")
            private String orderamount = "";
        }

        /* JADX INFO: renamed from: x0.z$c$c, reason: collision with other inner class name */
        public static class C0051c {

            @SerializedName("store_desccredit")
            private b storeDesccredit = null;

            @SerializedName("store_servicecredit")
            private C0052c storeServicecredit = null;

            @SerializedName("store_deliverycredit")
            private a storeDeliverycredit = null;

            /* JADX INFO: renamed from: x0.z$c$c$a */
            public static class a {

                @SerializedName("text")
                private String text = "";

                @SerializedName("credit")
                private String credit = "";
            }

            /* JADX INFO: renamed from: x0.z$c$c$b */
            public static class b {

                @SerializedName("text")
                private String text = "";

                @SerializedName("credit")
                private String credit = "";
            }

            /* JADX INFO: renamed from: x0.z$c$c$c, reason: collision with other inner class name */
            public static class C0052c {

                @SerializedName("text")
                private String text = "";

                @SerializedName("credit")
                private String credit = "";
            }
        }
    }
}
