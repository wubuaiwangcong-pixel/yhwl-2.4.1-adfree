package com.smartdigimkt.u0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PowerManager;
import com.smartdigimkt.z0.u;
import com.umeng.analytics.pro.cl;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public final class a {
    public final int a;

    public a(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    public final boolean a(Context context) {
        int i;
        Intent intentRegisterReceiver;
        int intExtra;
        int type;
        boolean zIsActiveNetworkMetered;
        boolean z;
        int i2 = this.a & 7;
        if (i2 == 0) {
            if ((this.a & 16) != 0) {
                if ((this.a & 8) != 0) {
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    i = u.a;
                    if (i >= 23) {
                    }
                }
                return true;
            }
            if ((this.a & 8) != 0) {
                PowerManager powerManager2 = (PowerManager) context.getSystemService("power");
                i = u.a;
                if (i >= 23) {
                }
            }
            return true;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            int i3 = u.a;
            if (i3 >= 23) {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork != null) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                    if (!(networkCapabilities == null || !networkCapabilities.hasCapability(16))) {
                        if (i2 != 1) {
                            if ((this.a & 16) != 0) {
                                if ((this.a & 8) != 0) {
                                    PowerManager powerManager3 = (PowerManager) context.getSystemService("power");
                                    i = u.a;
                                    if (i >= 23) {
                                    }
                                }
                                return true;
                            }
                            if ((this.a & 8) != 0) {
                                PowerManager powerManager4 = (PowerManager) context.getSystemService("power");
                                i = u.a;
                                if (i >= 23) {
                                }
                            }
                            return true;
                        }
                        if (i2 == 3) {
                            z = !activeNetworkInfo.isRoaming();
                        } else {
                            if (i3 >= 16) {
                                zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                            } else {
                                type = activeNetworkInfo.getType();
                                if (type != 1 || type == 7 || type == 9) {
                                    zIsActiveNetworkMetered = false;
                                } else {
                                    zIsActiveNetworkMetered = true;
                                }
                            }
                            if (i2 == 2) {
                                z = !zIsActiveNetworkMetered;
                            } else {
                                if (i2 == 4) {
                                    throw new IllegalStateException();
                                }
                                z = zIsActiveNetworkMetered;
                            }
                        }
                        if (z) {
                            if ((this.a & 16) != 0 || ((intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) != null && ((intExtra = intentRegisterReceiver.getIntExtra(cl.i, -1)) == 2 || intExtra == 5))) {
                                if ((this.a & 8) != 0) {
                                    PowerManager powerManager5 = (PowerManager) context.getSystemService("power");
                                    i = u.a;
                                    if (i >= 23 ? i < 20 ? powerManager5.isScreenOn() : powerManager5.isInteractive() : powerManager5.isDeviceIdleMode()) {
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            } else {
                if (i2 != 1) {
                    if ((this.a & 16) != 0) {
                        if ((this.a & 8) != 0) {
                            PowerManager powerManager6 = (PowerManager) context.getSystemService("power");
                            i = u.a;
                            if (i >= 23) {
                            }
                        }
                        return true;
                    }
                    if ((this.a & 8) != 0) {
                        PowerManager powerManager7 = (PowerManager) context.getSystemService("power");
                        i = u.a;
                        if (i >= 23) {
                        }
                    }
                    return true;
                }
                if (i2 == 3) {
                    z = !activeNetworkInfo.isRoaming();
                } else {
                    if (i3 >= 16) {
                        zIsActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                    } else {
                        type = activeNetworkInfo.getType();
                        if (type != 1) {
                            zIsActiveNetworkMetered = false;
                        } else {
                            zIsActiveNetworkMetered = false;
                        }
                    }
                    if (i2 == 2) {
                        z = !zIsActiveNetworkMetered;
                    } else {
                        if (i2 == 4) {
                            throw new IllegalStateException();
                        }
                        z = zIsActiveNetworkMetered;
                    }
                }
                if (z) {
                    if ((this.a & 16) != 0) {
                        if ((this.a & 8) != 0) {
                            PowerManager powerManager8 = (PowerManager) context.getSystemService("power");
                            i = u.a;
                            if (i >= 23) {
                            }
                        }
                        return true;
                    }
                    if ((this.a & 8) != 0) {
                        PowerManager powerManager9 = (PowerManager) context.getSystemService("power");
                        i = u.a;
                        if (i >= 23) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        return super.toString();
    }
}
