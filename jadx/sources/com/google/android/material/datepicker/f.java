package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.magicalstory.game2048.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f1940i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Calendar f1941f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1942h;

    static {
        f1940i = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public f() {
        Calendar calendarE = a0.e();
        this.f1941f = calendarE;
        this.g = calendarE.getMaximum(7);
        this.f1942h = calendarE.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.g;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i3) {
        int i5 = this.g;
        if (i3 >= i5) {
            return null;
        }
        int i6 = i3 + this.f1942h;
        if (i6 > i5) {
            i6 -= i5;
        }
        return Integer.valueOf(i6);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i3, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        Calendar calendar = this.f1941f;
        int i5 = i3 + this.f1942h;
        int i6 = this.g;
        if (i5 > i6) {
            i5 -= i6;
        }
        calendar.set(7, i5);
        textView.setText(this.f1941f.getDisplayName(7, f1940i, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), this.f1941f.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
