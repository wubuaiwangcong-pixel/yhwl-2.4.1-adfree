package com.yhwl.myapplication.blueconnect;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;
import x0.an;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BluetoothDeviceAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<an> deviceList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void a(an anVar, int i);

        void b(an anVar, int i);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView btnUse;
        ImageView ivDeviceIcon;
        TextView tvDeviceMac;
        TextView tvDeviceName;
        TextView tvModeId;

        public ViewHolder(View view) {
            super(view);
            this.ivDeviceIcon = (ImageView) view.findViewById(ao.e.f45bp);
            this.tvDeviceName = (TextView) view.findViewById(ao.e.M1);
            this.tvDeviceMac = (TextView) view.findViewById(ao.e.L1);
            this.tvModeId = (TextView) view.findViewById(ao.e.k2);
            this.btnUse = (TextView) view.findViewById(ao.e.aa);
        }
    }

    public BluetoothDeviceAdapter(List list, OnItemClickListener onItemClickListener) {
        this.deviceList = list;
        this.listener = onItemClickListener;
    }

    public static /* synthetic */ void a(BluetoothDeviceAdapter bluetoothDeviceAdapter, an anVar, int i, View view) {
        OnItemClickListener onItemClickListener = bluetoothDeviceAdapter.listener;
        if (onItemClickListener != null) {
            onItemClickListener.a(anVar, i);
        }
    }

    public static /* synthetic */ void b(BluetoothDeviceAdapter bluetoothDeviceAdapter, an anVar, int i, View view) {
        OnItemClickListener onItemClickListener = bluetoothDeviceAdapter.listener;
        if (onItemClickListener != null) {
            onItemClickListener.b(anVar, i);
        }
    }

    public String c(String str) {
        String str2;
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                return str.equals(SdkVersion.MINI_VERSION) ? "热水器" : "未知设备";
            case 50:
                str2 = "2";
                break;
            case 51:
                str2 = "3";
                break;
            case 52:
                return str.equals("4") ? "热水器" : "未知设备";
            case 53:
                return str.equals("5") ? "预扣费吹风机" : "未知设备";
            case 54:
                return str.equals("6") ? "直接消费吹风机" : "未知设备";
            case 55:
                return str.equals("7") ? "洗衣机" : "未知设备";
            case 56:
                str2 = "8";
                break;
            case 57:
                str2 = "9";
                break;
            default:
                switch (iHashCode) {
                    case 1567:
                        str2 = "10";
                        break;
                    case 1568:
                        return str.equals("11") ? "管线机" : "未知设备";
                    case 1569:
                        return str.equals("12") ? "管线机" : "未知设备";
                    case 1570:
                        return str.equals("13") ? "一控二设备" : "未知设备";
                    case 1571:
                        str2 = "14";
                        break;
                    case 1572:
                        str2 = "15";
                        break;
                    case 1573:
                        str2 = "16";
                        break;
                    case 1574:
                        str2 = "17";
                        break;
                    case 1575:
                        str2 = "18";
                        break;
                    case 1576:
                        str2 = "19";
                        break;
                    default:
                        switch (iHashCode) {
                            case 1598:
                                str2 = "20";
                                break;
                            case 1599:
                                str2 = "21";
                                break;
                            case 1600:
                                str2 = "22";
                                break;
                            default:
                                return "未知设备";
                        }
                        break;
                }
                break;
        }
        str.equals(str2);
        return "未知设备";
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, final int i) {
        final an anVar = this.deviceList.get(i);
        viewHolder.tvDeviceName.setText(anVar.e());
        viewHolder.tvDeviceMac.setText(anVar.b());
        String strC = c(anVar.l());
        viewHolder.tvModeId.setText(strC);
        if (strC.contains("热水器")) {
            viewHolder.ivDeviceIcon.setImageResource(ao.g.c);
        } else if (strC.contains("吹风机")) {
            viewHolder.ivDeviceIcon.setImageResource(ao.g.d);
        } else if (strC.contains("洗衣机")) {
            viewHolder.ivDeviceIcon.setImageResource(ao.g.e);
        } else if (strC.contains("管线机") || strC.contains("一控二设备")) {
            viewHolder.ivDeviceIcon.setImageResource(ao.g.c);
        } else {
            viewHolder.ivDeviceIcon.setImageResource(ao.d.g);
        }
        viewHolder.btnUse.setOnClickListener(new View.OnClickListener() { // from class: com.yhwl.myapplication.blueconnect.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BluetoothDeviceAdapter.a(this.b, anVar, i, view);
            }
        });
        ((RecyclerView.ViewHolder) viewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.yhwl.myapplication.blueconnect.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BluetoothDeviceAdapter.b(this.b, anVar, i, view);
            }
        });
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(ao.f.f93bj, viewGroup, false));
    }

    public int getItemCount() {
        List<an> list = this.deviceList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
