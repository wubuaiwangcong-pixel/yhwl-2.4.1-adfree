package com.youth.banner.holder;

import android.view.ViewGroup;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public interface IViewHolder<T, VH> {
    void onBindView(VH vh, T t, int i, int i2);

    VH onCreateHolder(ViewGroup viewGroup, int i);
}
