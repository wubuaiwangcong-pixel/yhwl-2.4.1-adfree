package com.yhwl.myapplication.blueconnect;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
@SuppressLint({"MissingPermission"})
public class BleManager {
    public static final UUID CLIENT_CHARACTERISTIC_CONFIG;
    private static final long CONNECTION_TIMEOUT_MS = 10000;
    private static final int MAX_RETRY_COUNT = 3;
    public static final List<UUID> READ_SERVICE_UUIDS;
    public static final List<UUID> SERVICE_UUIDS;
    private static final String TAG = "BleManager";
    private static final long UPDATE_INTERVAL_MS = 1000;
    public static final List<UUID> WRITE_SERVICE_UUIDS;
    private static volatile BleManager instance;
    private final LifecycleObserver appLifecycleObserver;
    private final BluetoothAdapter bluetoothAdapter;
    private BluetoothGatt bluetoothGatt;
    private final BluetoothManager bluetoothManager;
    private final BroadcastReceiver bluetoothStateReceiver;
    private BleDevice connectedDevice;
    private BleDevice connectingDevice;
    private String connectingDeviceName;
    private Runnable connectionTimeoutTask;
    private final Context context;
    private ScanCallback currentScanCallback;
    private DataCallback dataCallback;
    private final BluetoothGattCallback gattCallback;
    private String lastConnectedDeviceName;
    private LogCallback logCallback;
    private BluetoothGattCharacteristic readCharacteristic;
    private StateCallback stateCallback;
    private BluetoothGattCharacteristic writeCharacteristic;
    private boolean isScanning = false;
    private final Map<String, BleDevice> deviceMap = new ConcurrentHashMap();
    private List<BleDevice> discoveredDevices = new ArrayList();
    private ConnectionState connectionState = ConnectionState.DISCONNECTED;
    private final LinkedBlockingQueue<byte[]> responseQueue = new LinkedBlockingQueue<>(10);
    private int expectedResponseCmd = 0;
    private long lastUpdateTimestamp = 0;
    private int retryCount = 0;

    public interface DataCallback {
        void a(byte[] bArr);
    }

    public interface LogCallback {
        void a(String str);
    }

    public interface OnDeviceFoundListener {
        void a(BleDevice bleDevice);
    }

    public interface StateCallback {
        void a(ConnectionState connectionState);

        void b(int i, int i2);

        void c(boolean z);

        void d(List list);

        void e(BleDevice bleDevice);
    }

    static {
        ArrayList arrayList = new ArrayList();
        SERVICE_UUIDS = arrayList;
        ArrayList arrayList2 = new ArrayList();
        READ_SERVICE_UUIDS = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        WRITE_SERVICE_UUIDS = arrayList3;
        CLIENT_CHARACTERISTIC_CONFIG = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
        arrayList.add(UUID.fromString("0000ffb0-0000-1000-8000-00805f9b34fb"));
        arrayList.add(UUID.fromString("0000fff0-0000-1000-8000-00805f9b34fb"));
        arrayList2.add(UUID.fromString("0000ffe0-0000-1000-8000-00805f9b34fb"));
        arrayList2.add(UUID.fromString("0000ffe4-0000-1000-8000-00805f9b34fb"));
        arrayList3.add(UUID.fromString("0000ffe5-0000-1000-8000-00805f9b34fb"));
        arrayList3.add(UUID.fromString("0000ffe9-0000-1000-8000-00805f9b34fb"));
    }

    public BleManager(Context context) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.yhwl.myapplication.blueconnect.BleManager.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", IntCompanionObject.MIN_VALUE);
                if (intExtra == 13) {
                    BleManager.this.ag("📡 蓝牙正在关闭");
                    return;
                }
                if (intExtra == 10) {
                    BleManager.this.ag("📡 蓝牙已关闭，断开设备连接");
                    BleManager.this.am();
                    BleManager.this.bv(null);
                    BleManager.this.bx(ConnectionState.DISCONNECTED, true);
                    return;
                }
                if (intExtra == 12) {
                    BleManager.this.ag("📡 蓝牙已开启，尝试恢复设备连接");
                    BleManager.this.bp();
                }
            }
        };
        this.bluetoothStateReceiver = broadcastReceiver;
        LifecycleObserver lifecycleObserver = new LifecycleObserver() { // from class: com.yhwl.myapplication.blueconnect.BleManager.4
            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public void onAppForeground() {
                BleManager.this.bp();
            }
        };
        this.appLifecycleObserver = lifecycleObserver;
        this.gattCallback = new BluetoothGattCallback() { // from class: com.yhwl.myapplication.blueconnect.BleManager.5
            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                byte[] value = bluetoothGattCharacteristic.getValue();
                q0.h.a().c("收到数据: " + BleManager.ai(value));
                if (BleManager.this.dataCallback != null) {
                    BleManager.this.dataCallback.a(value);
                }
                BleManager.this.ba(value);
                BleManager.this.responseQueue.offer(value);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
                String strAi = BleManager.ai(bluetoothGattCharacteristic.getValue());
                if (i == 0) {
                    q0.h.a().c("数据写入成功: " + strAi);
                    return;
                }
                q0.h.a().c("数据写入失败: " + i + ", 数据: " + strAi);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
                q0.h.a().c("连接状态变化: status=" + i + ", newState=" + i2);
                if (i2 != 2) {
                    if (i2 == 0) {
                        q0.h.a().c("设备已断开");
                        BleManager.this.ak();
                        BleManager.this.bw(ConnectionState.DISCONNECTED);
                        BleManager.this.bv(null);
                        BleManager.this.connectingDevice = null;
                        if (BleManager.this.bluetoothGatt != null) {
                            BleManager.this.bluetoothGatt.close();
                            BleManager.this.bluetoothGatt = null;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 0) {
                    q0.h.a().c("设备已连接，正在发现服务...");
                    BleManager.this.retryCount = 0;
                    BleManager.this.bw(ConnectionState.CONNECTED);
                    bluetoothGatt.discoverServices();
                    return;
                }
                q0.h.a().c("连接失败: status=" + i);
                BleManager.this.ak();
                BleManager.this.bw(ConnectionState.DISCONNECTED);
                BleManager.this.bv(null);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
                if (i == 0) {
                    q0.h.a().c("通知已启用 - 设备就绪");
                    BleManager.this.ak();
                    BleManager.this.bw(ConnectionState.READY);
                    return;
                }
                q0.h.a().c("启用通知失败: " + i);
                BleManager.this.ak();
                BleManager.this.bw(ConnectionState.ERROR);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
                if (i == 0) {
                    q0.h.a().c("服务发现成功");
                    BleManager.this.av(bluetoothGatt);
                    return;
                }
                q0.h.a().c("服务发现失败: " + i);
                BleManager.this.ak();
                BleManager.this.bw(ConnectionState.ERROR);
            }
        };
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService("bluetooth");
        this.bluetoothManager = bluetoothManager;
        this.bluetoothAdapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        IntentFilter intentFilter = new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED");
        if (Build.VERSION.SDK_INT >= 34) {
            applicationContext.registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
        } else {
            applicationContext.registerReceiver(broadcastReceiver, intentFilter);
        }
        ProcessLifecycleOwner.get().getLifecycle().addObserver(lifecycleObserver);
    }

    public static /* synthetic */ void a(BleManager bleManager) {
        bleManager.getClass();
        try {
            Thread.sleep(6000L);
            if (bleManager.isScanning) {
                new Handler(Looper.getMainLooper()).post(new e(bleManager));
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static String ah(byte b) {
        return String.format("%02X", Byte.valueOf(b));
    }

    public static String ai(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02X", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static BleManager ay(Context context) {
        if (instance == null) {
            synchronized (BleManager.class) {
                try {
                    if (instance == null) {
                        instance = new BleManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public static /* synthetic */ void b(BleManager bleManager, Runnable runnable) {
        BluetoothGatt bluetoothGatt = bleManager.bluetoothGatt;
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.getClass().getMethod("refresh", null).invoke(bleManager.bluetoothGatt, null);
            } catch (Exception e) {
                q0.h.a().c("refresh失败: " + e.getMessage());
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            BluetoothGatt bluetoothGatt2 = bleManager.bluetoothGatt;
            bluetoothGatt2.disconnect();
            bluetoothGatt2.close();
            bleManager.bluetoothGatt = null;
        }
        if (runnable != null) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public static String bb(int i) {
        return String.format("%02X", Integer.valueOf(i));
    }

    public static /* synthetic */ void c(BleManager bleManager) {
        bleManager.getClass();
        try {
            Thread.sleep(6000L);
            if (bleManager.isScanning) {
                new Handler(Looper.getMainLooper()).post(new e(bleManager));
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void d(BleManager bleManager) {
        bleManager.getClass();
        try {
            Thread.sleep(300L);
            bleManager.ag("通知已启用 - 设备就绪");
            bleManager.ak();
            bleManager.bw(ConnectionState.READY);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void g(BleManager bleManager, BleDevice bleDevice) {
        if (bleManager.connectionState != ConnectionState.CONNECTING) {
            return;
        }
        bleManager.bluetoothGatt = bleDevice.b().connectGatt(bleManager.context, false, bleManager.gattCallback, 2);
        bleManager.bs();
    }

    public static /* synthetic */ void h(final BleManager bleManager) {
        ConnectionState connectionState = bleManager.connectionState;
        if (connectionState != ConnectionState.CONNECTING) {
            if (connectionState != ConnectionState.READY) {
                q0.h.a().c("连接已终止，当前状态: " + bleManager.connectionState);
                bleManager.bw(ConnectionState.DISCONNECTED);
                return;
            }
            return;
        }
        q0.h.a().c("连接超时，尝试重连 (" + (bleManager.retryCount + 1) + "/3)");
        int i = bleManager.retryCount;
        if (i < 3) {
            int i2 = i + 1;
            bleManager.retryCount = i2;
            bleManager.bo(i2, 3);
            bleManager.an(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.j
                @Override // java.lang.Runnable
                public final void run() {
                    BleManager.j(this.b);
                }
            });
            return;
        }
        q0.h.a().c("重连次数已达上限，连接失败");
        bleManager.retryCount = 0;
        bleManager.connectingDeviceName = null;
        BluetoothGatt bluetoothGatt = bleManager.bluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
            bleManager.bluetoothGatt = null;
        }
        bleManager.bw(ConnectionState.ERROR);
        bleManager.bv(null);
        bleManager.connectingDevice = null;
    }

    public static /* synthetic */ void i(BleManager bleManager) {
        String str = bleManager.connectingDeviceName;
        if (str == null || bleManager.connectionState != ConnectionState.CONNECTING) {
            return;
        }
        bleManager.ap(str);
    }

    public static /* synthetic */ void j(final BleManager bleManager) {
        bleManager.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.k
            @Override // java.lang.Runnable
            public final void run() {
                BleManager.i(this.b);
            }
        }, 1000L);
    }

    public final void A(boolean z) {
        this.isScanning = z;
        StateCallback stateCallback = this.stateCallback;
        if (stateCallback != null) {
            stateCallback.c(z);
        }
    }

    public final byte[] B() {
        try {
            LinkedBlockingQueue<byte[]> linkedBlockingQueue = this.responseQueue;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            byte[] bArrPoll = linkedBlockingQueue.poll(3000L, timeUnit);
            if (bArrPoll == null || bArrPoll.length < 3) {
                ag("⏰ 等待响应超时 (3秒)");
                return null;
            }
            int i = bArrPoll[1] & UByte.MAX_VALUE;
            ag("📥 收到数据: " + ai(bArrPoll));
            ag("   响应命令码: " + bb(i) + ", 期望: " + bb(this.expectedResponseCmd));
            if (i == this.expectedResponseCmd) {
                ag("✅ 收到期望响应");
                return bArrPoll;
            }
            ag("   命令码不匹配，继续等待...");
            byte[] bArrPoll2 = this.responseQueue.poll(1000L, timeUnit);
            if (bArrPoll2 == null || bArrPoll2.length < 3 || (bArrPoll2[1] & UByte.MAX_VALUE) != this.expectedResponseCmd) {
                return null;
            }
            ag("✅ 收到期望响应");
            return bArrPoll2;
        } catch (InterruptedException e) {
            ag("   等待异常: " + e.getMessage());
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public void af(String str, OnDeviceFoundListener onDeviceFoundListener) {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            q0.j.c().f("蓝牙未开启");
            return;
        }
        this.deviceMap.clear();
        this.discoveredDevices = new ArrayList();
        BluetoothLeScanner bluetoothLeScanner = this.bluetoothAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            q0.j.c().f("无法获取BLE扫描器");
            return;
        }
        this.isScanning = true;
        A(true);
        q0.h.a().c("开始扫描设备...");
        List<ScanFilter> listAr = ar(str);
        this.currentScanCallback = new ScanCallback() { // from class: com.yhwl.myapplication.blueconnect.BleManager.1
            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i) {
                q0.j.c().f("扫描失败: " + i);
                BleManager.this.isScanning = false;
                BleManager.this.A(false);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i, ScanResult scanResult) {
                BluetoothDevice device;
                String name;
                if (!BleManager.this.isScanning || scanResult == null || (device = scanResult.getDevice()) == null) {
                    return;
                }
                int rssi = scanResult.getRssi();
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord == null || scanRecord.getDeviceName() == null) {
                    name = device.getName() != null ? device.getName() : "未知设备";
                } else {
                    name = scanRecord.getDeviceName();
                }
                if (name.isEmpty()) {
                    return;
                }
                BleManager.this.deviceMap.put(name, new BleDevice(device.getAddress(), name, rssi, device));
                BleManager.this.isScanning = false;
                BleManager.this.ao(name);
            }
        };
        bluetoothLeScanner.startScan(listAr, new ScanSettings.Builder().setScanMode(2).build(), this.currentScanCallback);
        new Thread(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.c
            @Override // java.lang.Runnable
            public final void run() {
                BleManager.c(this.b);
            }
        }).start();
    }

    public final void ag(String str) {
        q0.h.a().c(str);
        LogCallback logCallback = this.logCallback;
        if (logCallback != null) {
            logCallback.a(str);
        }
    }

    public void aj() {
        ak();
        this.retryCount = 0;
        this.connectingDeviceName = null;
        this.lastConnectedDeviceName = null;
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
            this.bluetoothGatt = null;
        }
        this.writeCharacteristic = null;
        this.readCharacteristic = null;
        this.connectingDevice = null;
        bw(ConnectionState.DISCONNECTED);
        bv(null);
    }

    public final void ak() {
        if (this.connectionTimeoutTask != null) {
            new Handler(Looper.getMainLooper()).removeCallbacks(this.connectionTimeoutTask);
            this.connectionTimeoutTask = null;
        }
    }

    public void al() {
        this.deviceMap.clear();
    }

    public final void am() {
        ak();
        this.retryCount = 0;
        this.connectingDevice = null;
        this.connectingDeviceName = null;
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.disconnect();
                bluetoothGatt.close();
            } catch (Exception e) {
                ag("清理旧GATT异常: " + e.getMessage());
            }
            this.bluetoothGatt = null;
        }
        this.writeCharacteristic = null;
        this.readCharacteristic = null;
    }

    public final void an(final Runnable runnable) {
        new Thread(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.b
            @Override // java.lang.Runnable
            public final void run() {
                BleManager.b(this.b, runnable);
            }
        }).start();
    }

    public void ao(String str) {
        bu();
        if (this.connectionTimeoutTask != null) {
            new Handler(Looper.getMainLooper()).removeCallbacks(this.connectionTimeoutTask);
            this.connectionTimeoutTask = null;
        }
        final BleDevice bleDevice = this.deviceMap.get(str);
        if (bleDevice == null) {
            q0.h.a().c("未找到设备: " + str);
            bw(ConnectionState.ERROR);
            return;
        }
        q0.h.a().c("正在连接设备: " + bleDevice.c() + " (" + bleDevice.a() + ")");
        this.connectingDevice = bleDevice;
        this.connectingDeviceName = str;
        this.lastConnectedDeviceName = str;
        this.retryCount = 0;
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
            this.bluetoothGatt = null;
        }
        bw(ConnectionState.CONNECTING);
        bv(bleDevice);
        bo(0, 3);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.g
            @Override // java.lang.Runnable
            public final void run() {
                BleManager.g(this.b, bleDevice);
            }
        }, 500L);
    }

    public final void ap(String str) {
        BleDevice bleDevice = this.deviceMap.get(str);
        if (bleDevice == null) {
            q0.h.a().c("未找到设备: " + str);
            bw(ConnectionState.ERROR);
            return;
        }
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt != null) {
            try {
                bluetoothGatt.getClass().getMethod("refresh", null).invoke(bluetoothGatt, null);
            } catch (Exception e) {
                q0.h.a().c("refresh失败: " + e.getMessage());
            }
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
            this.bluetoothGatt = null;
        }
        bw(ConnectionState.CONNECTING);
        bv(bleDevice);
        this.bluetoothGatt = bleDevice.b().connectGatt(this.context, false, this.gattCallback, 2);
        bs();
    }

    public final List aq() {
        ArrayList arrayList = new ArrayList();
        Iterator<UUID> it = SERVICE_UUIDS.iterator();
        while (it.hasNext()) {
            arrayList.add(new ScanFilter.Builder().setServiceUuid(new ParcelUuid(it.next())).build());
        }
        return arrayList;
    }

    public final List ar(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<UUID> it = SERVICE_UUIDS.iterator();
        while (it.hasNext()) {
            arrayList.add(new ScanFilter.Builder().setServiceUuid(new ParcelUuid(it.next())).setDeviceName(str).build());
        }
        return arrayList;
    }

    public void as() {
        ak();
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
            bluetoothGatt.close();
        }
        this.bluetoothGatt = null;
        this.writeCharacteristic = null;
        this.readCharacteristic = null;
        this.connectingDevice = null;
        this.connectingDeviceName = null;
        this.lastConnectedDeviceName = null;
        bw(ConnectionState.DISCONNECTED);
        bv(null);
    }

    public final void at(BluetoothGatt bluetoothGatt) {
        if (this.readCharacteristic != null) {
            ag("设置特征值通知: " + this.readCharacteristic.getUuid());
            boolean characteristicNotification = bluetoothGatt.setCharacteristicNotification(this.readCharacteristic, true);
            ag("setCharacteristicNotification 结果: " + characteristicNotification);
            if (characteristicNotification) {
                BluetoothGattDescriptor descriptor = this.readCharacteristic.getDescriptor(CLIENT_CHARACTERISTIC_CONFIG);
                if (descriptor == null) {
                    ag("未找到CCCD描述符，直接设置为就绪状态");
                    ak();
                    bw(ConnectionState.READY);
                    return;
                }
                ag("找到CCCD描述符，写入通知配置...");
                descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                ag("writeDescriptor 结果: " + bluetoothGatt.writeDescriptor(descriptor));
                new Thread(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        BleManager.d(this.b);
                    }
                }).start();
            }
        }
    }

    public final void au(BluetoothGatt bluetoothGatt) {
        ag("尝试查找替代特征值...");
        Iterator<BluetoothGattService> it = bluetoothGatt.getServices().iterator();
        while (it.hasNext()) {
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : it.next().getCharacteristics()) {
                int properties = bluetoothGattCharacteristic.getProperties();
                String lowerCase = bluetoothGattCharacteristic.getUuid().toString().toLowerCase();
                if (this.readCharacteristic == null && (properties & 16) != 0) {
                    this.readCharacteristic = bluetoothGattCharacteristic;
                    ag("找到替代读特征值: " + lowerCase);
                }
                if (this.writeCharacteristic == null && (properties & 8) != 0) {
                    this.writeCharacteristic = bluetoothGattCharacteristic;
                    ag("找到替代写特征值: " + lowerCase);
                }
            }
        }
        if (this.readCharacteristic == null || this.writeCharacteristic == null) {
            ag("无法找到可用的特征值");
            ak();
            bw(ConnectionState.ERROR);
        } else {
            ag("使用替代特征值，启用通知...");
            at(bluetoothGatt);
        }
    }

    public final void av(BluetoothGatt bluetoothGatt) {
        this.readCharacteristic = null;
        this.writeCharacteristic = null;
        boolean z = false;
        boolean z2 = false;
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            ag("发现服务: " + bluetoothGattService.getUuid());
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
                String lowerCase = bluetoothGattCharacteristic.getUuid().toString().toLowerCase();
                if (lowerCase.contains("ffe4")) {
                    this.readCharacteristic = bluetoothGattCharacteristic;
                    ag("找到读特征值: " + bluetoothGattCharacteristic.getUuid());
                    ag("  属性: " + az(bluetoothGattCharacteristic.getProperties()));
                    z = true;
                }
                if (lowerCase.contains("ffe9")) {
                    this.writeCharacteristic = bluetoothGattCharacteristic;
                    ag("找到写特征值: " + bluetoothGattCharacteristic.getUuid());
                    ag("  属性: " + az(bluetoothGattCharacteristic.getProperties()));
                    z2 = true;
                }
            }
        }
        if (z && z2) {
            ag("特征值查找完成，启用通知...");
            at(bluetoothGatt);
            return;
        }
        ag("未找到所需特征值 - Read: " + z + ", Write: " + z2);
        au(bluetoothGatt);
    }

    public ConnectionState aw() {
        if (!bc()) {
            return ConnectionState.DISCONNECTED;
        }
        try {
            BluetoothGatt bluetoothGatt = this.bluetoothGatt;
            int connectionState = bluetoothGatt.getConnectionState(bluetoothGatt.getDevice());
            if (connectionState == 2) {
                return (this.writeCharacteristic == null || this.readCharacteristic == null) ? ConnectionState.CONNECTED : ConnectionState.READY;
            }
            return connectionState == 1 ? ConnectionState.CONNECTING : ConnectionState.DISCONNECTED;
        } catch (Exception unused) {
            return ConnectionState.DISCONNECTED;
        }
    }

    public ConnectionState ax() {
        return this.connectionState;
    }

    public final String az(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 2) != 0) {
            arrayList.add("READ");
        }
        if ((i & 8) != 0) {
            arrayList.add("WRITE");
        }
        if ((i & 4) != 0) {
            arrayList.add("WRITE_NO_RESPONSE");
        }
        if ((i & 16) != 0) {
            arrayList.add("NOTIFY");
        }
        if ((i & 32) != 0) {
            arrayList.add("INDICATE");
        }
        return TextUtils.join(", ", arrayList);
    }

    public final String ba(byte[] bArr) {
        ag("📨 handleReceivedData: " + ai(bArr));
        if (bArr.length < 2) {
            return null;
        }
        ag("   版本: " + ah(bArr[0]) + ", 命令: " + ah(bArr[1]));
        BleProtocol.ParsedResponse parsedResponseG = BleProtocol.g(bArr);
        if (parsedResponseG == null) {
            return null;
        }
        ag("   解析结果: 功能码=" + bb(parsedResponseG.b()) + ", 有效=" + parsedResponseG.c());
        if (!parsedResponseG.c()) {
            ag("   ⚠️ 校验码无效");
            return null;
        }
        ag("   解密后数据: " + ai(parsedResponseG.a()));
        return ai(parsedResponseG.a());
    }

    public boolean bc() {
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt == null) {
            return false;
        }
        try {
            return bluetoothGatt.getConnectionState(bluetoothGatt.getDevice()) == 2;
        } catch (Exception unused) {
        }
    }

    public boolean bd() {
        return this.isScanning;
    }

    public final void bo(int i, int i2) {
        StateCallback stateCallback = this.stateCallback;
        if (stateCallback != null) {
            stateCallback.b(i, i2);
        }
    }

    public boolean bp() {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            ConnectionState connectionState = this.connectionState;
            ConnectionState connectionState2 = ConnectionState.DISCONNECTED;
            if (connectionState != connectionState2) {
                bx(connectionState2, true);
            }
            return false;
        }
        if (aw() == ConnectionState.READY || this.isScanning || this.connectionState == ConnectionState.CONNECTING) {
            return true;
        }
        String str = this.lastConnectedDeviceName;
        if (str == null || str.isEmpty()) {
            return false;
        }
        ag("🔄 检测到连接已断开，尝试重新连接: " + this.lastConnectedDeviceName);
        am();
        af(this.lastConnectedDeviceName, null);
        return true;
    }

    public String bq(byte[] bArr, int i) {
        if (this.writeCharacteristic == null) {
            ag("❌ 写特征值未就绪");
            return null;
        }
        ConnectionState connectionState = this.connectionState;
        ConnectionState connectionState2 = ConnectionState.READY;
        if (connectionState != connectionState2) {
            ag("❌ 设备未就绪，当前状态: " + this.connectionState);
            return null;
        }
        ag("📤 发送命令: " + ai(bArr));
        ag("   期望响应: " + bb(i));
        this.expectedResponseCmd = i;
        this.responseQueue.clear();
        this.writeCharacteristic.setValue(bArr);
        this.writeCharacteristic.setWriteType(2);
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        boolean z = bluetoothGatt != null && bluetoothGatt.writeCharacteristic(this.writeCharacteristic);
        ag("   writeCharacteristic 结果: " + z);
        if (!z) {
            ag("❌ 写入失败");
            return null;
        }
        byte[] bArrB = B();
        if (bArrB != null || this.connectionState == connectionState2) {
            BleProtocol.ParsedResponse parsedResponseG = bArrB != null ? BleProtocol.g(bArrB) : null;
            if (parsedResponseG != null) {
                return ai(parsedResponseG.a());
            }
            return null;
        }
        ag("⚠️ 等待响应超时，连接已断开");
        ConnectionState connectionState3 = this.connectionState;
        ConnectionState connectionState4 = ConnectionState.DISCONNECTED;
        if (connectionState3 == connectionState4) {
            bx(connectionState4, true);
        }
        return null;
    }

    public void br(StateCallback stateCallback) {
        this.stateCallback = stateCallback;
    }

    public final void bs() {
        this.connectionTimeoutTask = new Runnable() { // from class: com.yhwl.myapplication.blueconnect.i
            @Override // java.lang.Runnable
            public final void run() {
                BleManager.h(this.b);
            }
        };
        new Handler(Looper.getMainLooper()).postDelayed(this.connectionTimeoutTask, CONNECTION_TIMEOUT_MS);
    }

    public void bt(final OnDeviceFoundListener onDeviceFoundListener) {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            q0.j.c().f("蓝牙未开启");
            return;
        }
        this.deviceMap.clear();
        this.discoveredDevices = new ArrayList();
        BluetoothLeScanner bluetoothLeScanner = this.bluetoothAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            q0.j.c().f("无法获取BLE扫描器");
            return;
        }
        this.isScanning = true;
        A(true);
        q0.h.a().c("开始扫描设备...");
        List<ScanFilter> listAq = aq();
        this.currentScanCallback = new ScanCallback() { // from class: com.yhwl.myapplication.blueconnect.BleManager.2
            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i) {
                q0.j.c().f("扫描失败: " + i);
                BleManager.this.isScanning = false;
                BleManager.this.A(false);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i, ScanResult scanResult) {
                BluetoothDevice device;
                String name;
                if (!BleManager.this.isScanning || scanResult == null || (device = scanResult.getDevice()) == null) {
                    return;
                }
                int rssi = scanResult.getRssi();
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord == null || scanRecord.getDeviceName() == null) {
                    name = device.getName() != null ? device.getName() : "未知设备";
                } else {
                    name = scanRecord.getDeviceName();
                }
                if (name.isEmpty()) {
                    return;
                }
                BleDevice bleDevice = new BleDevice(device.getAddress(), name, rssi, device);
                BleManager.this.deviceMap.put(name, bleDevice);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - BleManager.this.lastUpdateTimestamp >= 1000) {
                    BleManager.this.bz();
                    BleManager.this.lastUpdateTimestamp = jCurrentTimeMillis;
                }
                OnDeviceFoundListener onDeviceFoundListener2 = onDeviceFoundListener;
                if (onDeviceFoundListener2 != null) {
                    onDeviceFoundListener2.a(bleDevice);
                }
            }
        };
        bluetoothLeScanner.startScan(listAq, new ScanSettings.Builder().setScanMode(2).build(), this.currentScanCallback);
        new Thread(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.a
            @Override // java.lang.Runnable
            public final void run() {
                BleManager.a(this.b);
            }
        }).start();
    }

    public void bu() {
        this.isScanning = false;
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.getBluetoothLeScanner() != null && this.currentScanCallback != null) {
            this.bluetoothAdapter.getBluetoothLeScanner().stopScan(this.currentScanCallback);
            this.currentScanCallback = null;
        }
        A(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            q0.h.a().c("停止扫描");
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.yhwl.myapplication.blueconnect.d
                @Override // java.lang.Runnable
                public final void run() {
                    q0.h.a().c("停止扫描");
                }
            });
        }
    }

    public final void bv(BleDevice bleDevice) {
        this.connectedDevice = bleDevice;
        StateCallback stateCallback = this.stateCallback;
        if (stateCallback != null) {
            stateCallback.e(bleDevice);
        }
    }

    public final void bw(ConnectionState connectionState) {
        bx(connectionState, false);
    }

    public final void bx(ConnectionState connectionState, boolean z) {
        if (z || this.connectionState != connectionState) {
            this.connectionState = connectionState;
            StateCallback stateCallback = this.stateCallback;
            if (stateCallback != null) {
                stateCallback.a(connectionState);
            }
        }
    }

    public final void bz() {
        ArrayList arrayList = new ArrayList(this.deviceMap.values());
        this.discoveredDevices = arrayList;
        arrayList.sort(new Comparator() { // from class: com.yhwl.myapplication.blueconnect.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((BleDevice) obj2).d(), ((BleDevice) obj).d());
            }
        });
        StateCallback stateCallback = this.stateCallback;
        if (stateCallback != null) {
            stateCallback.d(this.discoveredDevices);
        }
    }
}
