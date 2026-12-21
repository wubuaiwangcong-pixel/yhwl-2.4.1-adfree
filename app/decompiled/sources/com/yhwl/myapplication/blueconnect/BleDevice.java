package com.yhwl.myapplication.blueconnect;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public class BleDevice {
    private final String address;
    private final BluetoothDevice bluetoothDevice;
    private final String name;
    private final int rssi;

    public BleDevice(String str, String str2, int i, BluetoothDevice bluetoothDevice) {
        this.address = str;
        this.name = str2;
        this.rssi = i;
        this.bluetoothDevice = bluetoothDevice;
    }

    public String a() {
        return this.address;
    }

    public BluetoothDevice b() {
        return this.bluetoothDevice;
    }

    public String c() {
        return this.name;
    }

    public int d() {
        return this.rssi;
    }
}
