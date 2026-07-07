package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class y extends LinearLayoutManager {

    public class a extends androidx.recyclerview.widget.o {
        public a(y yVar, Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.o
        public float f(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public y(Context context, int i3, boolean z4) {
        super(i3, z4);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public void G0(RecyclerView recyclerView, RecyclerView.w wVar, int i3) {
        a aVar = new a(this, recyclerView.getContext());
        aVar.f1282a = i3;
        H0(aVar);
    }
}
