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
    public static final int f1998k = a0.e().getMaximum(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f1999f;
    public final d<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Collection<Long> f2000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f2001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2002j;

    public t(s sVar, d<?> dVar, a aVar) {
        this.f1999f = sVar;
        this.g = dVar;
        this.f2002j = aVar;
        this.f2000h = dVar.i();
    }

    public int a(int i3) {
        return b() + (i3 - 1);
    }

    public int b() {
        return this.f1999f.m();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i3) {
        if (i3 < this.f1999f.m() || i3 > d()) {
            return null;
        }
        s sVar = this.f1999f;
        int iM = (i3 - sVar.m()) + 1;
        Calendar calendarB = a0.b(sVar.f1993f);
        calendarB.set(5, iM);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public int d() {
        return (this.f1999f.m() + this.f1999f.f1996j) - 1;
    }

    public final void e(TextView textView, long j3) {
        b bVar;
        if (textView == null) {
            return;
        }
        boolean z4 = false;
        if (this.f2002j.f1932h.e(j3)) {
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
                bVar = this.f2001i.f1949b;
            } else {
                long timeInMillis = a0.d().getTimeInMillis();
                c cVar = this.f2001i;
                bVar = timeInMillis == j3 ? cVar.c : cVar.f1948a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f2001i.g;
        }
        bVar.b(textView);
    }

    public final void f(MaterialCalendarGridView materialCalendarGridView, long j3) {
        if (s.l(j3).equals(this.f1999f)) {
            Calendar calendarB = a0.b(this.f1999f.f1993f);
            calendarB.setTimeInMillis(j3);
            e((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(calendarB.get(5)) - materialCalendarGridView.getFirstVisiblePosition()), j3);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return b() + this.f1999f.f1996j;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3 / this.f1999f.f1995i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0107  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i3, View view, ViewGroup viewGroup) {
        CharSequence charSequence;
        Context context = viewGroup.getContext();
        if (this.f2001i == null) {
            this.f2001i = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i3 - b();
        if (iB >= 0) {
            s sVar = this.f1999f;
            if (iB >= sVar.f1996j) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i5 = iB + 1;
                textView.setTag(sVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i5)));
                Calendar calendarB = a0.b(this.f1999f.f1993f);
                calendarB.set(5, i5);
                long timeInMillis = calendarB.getTimeInMillis();
                int i6 = this.f1999f.f1994h;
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
                        AtomicReference<z> atomicReference = a0.f1941a;
                        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton.format(new Date(timeInMillis));
                    } else {
                        AtomicReference<z> atomicReference2 = a0.f1941a;
                        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                        dateInstance.setTimeZone(a0.c());
                        charSequence = dateInstance.format(new Date(timeInMillis));
                    }
                } else {
                    Locale locale2 = Locale.getDefault();
                    if (Build.VERSION.SDK_INT >= 24) {
                        AtomicReference<z> atomicReference3 = a0.f1941a;
                        DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                        instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                        charSequence = instanceForSkeleton2.format(new Date(timeInMillis));
                    } else {
                        AtomicReference<z> atomicReference4 = a0.f1941a;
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
