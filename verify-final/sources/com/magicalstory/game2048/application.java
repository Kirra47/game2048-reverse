package com.magicalstory.game2048;

import android.app.Application;
import com.tencent.mmkv.MMKV;

/* JADX INFO: loaded from: classes.dex */
public class application extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        MMKV.d(this);
    }
}
