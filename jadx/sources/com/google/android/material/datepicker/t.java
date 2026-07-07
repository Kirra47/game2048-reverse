package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.magicalstory.game2048.R;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class t extends BaseAdapter {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f1984k = a0.e().getMaximum(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f1985f;
    public final d<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Collection<Long> f1986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f1987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f1988j;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f1985f = sVar;
        this.g = dVar;
        this.f1988j = aVar;
        this.f1986h = dVar.i();
    }

    public int a(int i3) {
        return b() + (i3 - 1);
    }

    public int b() {
        return this.f1985f.m();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i3) {
        if (i3 < this.f1985f.m() || i3 > d()) {
            return null;
        }
        s sVar = this.f1985f;
        int iM = (i3 - sVar.m()) + 1;
        Calendar calendarB = a0.b(sVar.f1979f);
        calendarB.set(5, iM);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public int d() {
        return (this.f1985f.m() + this.f1985f.f1982j) - 1;
    }

    public final void e(TextView textView, long j3) {
        b bVar;
        if (textView == null) {
            return;
        }
        boolean z4 = false;
        if (this.f1988j.f1918h.e(j3)) {
            textView.setEnabled(true);
            Iterator<Long> it = this.g.i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (a0.a(j3) == a0.a(it.next().longValue())) {
                    z4 = true;
                    break;
                }
            }
            if (z4) {
                bVar = this.f1987i.f1935b;
            } else {
                long timeInMillis = a0.d().getTimeInMillis();
                c cVar = this.f1987i;
                bVar = timeInMillis == j3 ? cVar.c : cVar.f1934a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f1987i.g;
        }
        bVar.b(textView);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j3) {
        if (s.l(j3).equals(this.f1985f)) {
            Calendar calendarB = a0.b(this.f1985f.f1979f);
            calendarB.setTimeInMillis(j3);
            e((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(calendarB.get(5)) - materialCalendarGridView.getFirstVisiblePosition()), j3);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return b() + this.f1985f.f1982j;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3 / this.f1985f.f1981i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i3, View view, ViewGroup viewGroup) {
        CharSequence charSequence;
        Context context = viewGroup.getContext();
        if (this.f1987i == null) {
            this.f1987i = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i3 - b();
        if (iB >= 0) {
            s sVar = this.f1985f;
            if (iB >= sVar.f1982j) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i5 = iB + 1;
                textView.setTag(sVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i5)));
                Calendar calendarB = a0.b(this.f1985f.f1979f);
                calendarB.set(5, i5);
                long timeInMillis = calendarB.getTimeInMillis();
                int i6 = this.f1985f.f1980h;
                Calendar calendarD = a0.d();
                calendarD.set(5, 1);
                Calendar calendarB2 = a0.b(calendarD);
                calendarB2.get(2);
                int i7 = calendarB2.get(1);
                calendarB2.getMaximum(7);
                calendarB2.getActualMaximum(5);
                calendarB2.getTimeInMillis();
                if (i6 == i7) {
                    Locale locale = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        AtomicReference<z> atomicReference = a0.f1927a;
                        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton.format(new Date(timeInMillis));
                    } else {
                        AtomicReference<z> atomicReference2 = a0.f1927a;
                        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                        dateInstance.setTimeZone(a0.c());
                        charSequence = dateInstance.format(new Date(timeInMillis));
                    }
                } else {
                    Locale locale2 = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        AtomicReference<z> atomicReference3 = a0.f1927a;
                        DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                        instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton2.format(new Date(timeInMillis));
                    } else {
                        AtomicReference<z> atomicReference4 = a0.f1927a;
                        java.text.DateFormat dateInstance2 = java.text.DateFormat.getDateInstance(0, locale2);
                        dateInstance2.setTimeZone(a0.c());
                        charSequence = dateInstance2.format(new Date(timeInMillis));
                    }
                }
                textView.setContentDescription(charSequence);
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        }
        Long item = getItem(i3);
        if (item != null) {
            e(textView, item.longValue());
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
