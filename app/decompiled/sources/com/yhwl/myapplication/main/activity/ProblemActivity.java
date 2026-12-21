package com.yhwl.myapplication.main.activity;

import androidx.appcompat.widget.AppCompatTextView;
import ao.e;
import ao.f;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.yhwl.myapplication.zcom.base.BaseActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@Route(path = "/device/problem")
public class ProblemActivity extends BaseActivity {
    public AppCompatTextView ab;
    public AppCompatTextView ac;
    public ArrayList ae = new ArrayList();
    public ArrayList af = new ArrayList();
    public String ag = "";

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initData() {
        this.ae.add("账户拒绝操作");
        this.ae.add("扫设备时总提示请打开蓝牙");
        this.ae.add("账户余额如何退款");
        this.ae.add("圈存机领款问题");
        this.ae.add("支付金额后不出热水[洗澡设备]");
        this.ae.add("支付金额后不出水【喝水设备]");
        this.ae.add("结束用水后剩余金额未退");
        this.ae.add("使用中设备断电了");
        this.ae.add("水卡丢失挂失解绑");
        this.ae.add("扫码设备搜索超时提示打开定位");
        this.af.add("1、手机网络问题，把手机网络开启在关闭一下，或者把手机重启一下再试\n2、小程序缓存问题，将小程序删除一下，再重新扫码使用。\n3、申请退款了，账户会处于锁定状态，需等退款成功或者去充值中心取消退款即可使用。");
        this.af.add("1、手机总的蓝牙开关是否打开\n2、手机设置一一找到“微信”一一点开进去，看蓝牙开关是否打开\n3、进入小程序，点击右上角三个点，点击设置，看设置中的蓝牙开关是否打开了。\n4、华为荣耀手机以上都开启了，还提示请打开蓝牙，在手机设置中，进入权限管理---找到微信、在这里找到附近设备几个选项，把禁用改为\"开启\"即可。\n5、如果以上都开了，还是无法使用，则删除一下小程序，再重新扫码使用。");
        this.af.add("1、运营商或学校会在期末、毕业前发布退款通知开启退款流程。当开通了退款功能，在小程序主界面点击“充值中心”充值页面会出现申请退款按钮。\n2、进入退款界面填写信息和手机号码(手机号码如实填写，如退款失败会联系你线下处理)。\n3、填写之后点击“申请退款”，就会弹出退款提示(认真认读退款提示内容)点击“确认”后进入退款审核阶段，一般退款审核周期可以看发布的退款公告说明，退款到账时间以运营商实际审核时间为准。\n4、当退款提交成功之后会锁定不能扫码使用设备(使用扫码会提示“账户锁定拒绝操作”)，如果需要使用设备可去充值中心取消退款。\n5、如提交了很久还是审核状态，可联系项目维护人员进行咨询，可在充值界面联系客服或个人中心联系客服功能中找到项目客服电话。");
        this.af.add("1、请先确认要领款的卡片已绑定充值的账户(进入一合物联小程序主界面一点击卡片绑定，查看账户绑定的卡片跟要领款的卡片卡芯片号是否一致)\n2、确定卡片绑定的情况下，无法领取时，可先进入小程序一个人中心页面查看账户余额是否大于领款金额。账户有金额，但是无法领取成功时，可能是卡片有问题，需去领卡处要工作人员处理。\n3、领款过程中且勿移动卡片，过快移走卡片会导致领款不成功。\n4、领款不成功，账户金额已变成0且消费记录显示已完结状态时，请联系客服或个人中心联系客服功能中找到项目客服电话进行咨询处理。\n5、设备无网络，未显示网络信号图标，插卡无法领取金额。请联系客服或个人中心联系客服功能中找到项目客服电话进行咨询处理。");
        this.af.add("1、未到供热水时间点(有些地方供热水时间是有时间限制的，具体需咨询宿管或者热水供应商)\n2、设备出水口堵塞，请在小程序内进行故障报修或者个人中心联系客服进行处理。\n3、设备故障，请在小程序内进行故障报修或者个人中心联系客服进行处理。");
        this.af.add("1、温度未达设定的温度，设备不出水，需等水烧到指定温度后再试。\n2、水位低不出水，需等达到指定水位再节水。\n3、设备故障不出水，请在小程序内进行故障报修或者个人中心联系客服进行处理。\n4、水太小自动中断，请在小程序内进行故障报修或者个人中心联系客服进行处理。\n5、只扣费不出水，请在小程序内进行故障报修或者个人中心联系客服进行处理。");
        this.af.add("1、若设备是蓝牙设备，在设备上结束用水，记录未上传时，消费记录处于结算中状态\n(请进入小程序一个人中心一-记录查询--消费记录查看)，需等下次支付使用最后消费的设备或者等其他用户使用设备采集消费记录后，剩余金额就会退回账户。\n2、设备断电，消费记录未及时传，等设备有电时会自动上报记录，剩余金额会退回账户。");
        this.af.add("1、如热水设备【预扣方式】会存储当前剩余消费金额，等来电联网后把剩余金额退回账户。\n2、洗衣设备，如果有掉电记忆的，会在来电后重新接着未完的洗衣订单。\n3、洗衣设备，没有掉电记忆的，请联系客服或个人中心联系客服功能中找到项目客服电话进行咨询处理。");
        this.af.add("1、如卡片丢失，可在小程序个人中心，卡片绑定中进行解绑;\n2、拿到新卡后在此进行绑定即可:\n");
        this.af.add("1、请去手机设置--权限管理--微信--位置--选择<仅使用期间允许>。\n2、手机主界面，屏幕往下拉，控制中心的快捷开关的<定位-位置>服务需要开启。");
        this.ab.setText((CharSequence) this.ae.get(Integer.parseInt(this.ag)));
        this.ac.setText((CharSequence) this.af.get(Integer.parseInt(this.ag)));
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void initView() {
        setContentView(f.r);
        this.ab = findViewById(e.f3);
        this.ac = findViewById(e.C1);
        r();
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void m() {
    }

    @Override // com.yhwl.myapplication.zcom.base.BaseActivity
    public void n() {
    }
}
