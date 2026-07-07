package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable<s>, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Calendar f1979f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1983k;
    public String l;

    public static class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public s createFromParcel(Parcel parcel) {
            return s.k(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public s[] newArray(int i3) {
            return new s[i3];
        }
    }

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = a0.b(calendar);
        this.f1979f = calendarB;
        this.g = calendarB.get(2);
        this.f1980h = calendarB.get(1);
        this.f1981i = calendarB.getMaximum(7);
        this.f1982j = calendarB.getActualMaximum(5);
        this.f1983k = calendarB.getTimeInMillis();
    }

    public static s k(int i3, int i5) {
        Calendar calendarE = a0.e();
        calendarE.set(1, i3);
        calendarE.set(2, i5);
        return new s(calendarE);
    }

    public static s l(long j3) {
        Calendar calendarE = a0.e();
        calendarE.setTimeInMillis(j3);
        return new s(calendarE);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.g == sVar.g && this.f1980h == sVar.f1980h;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.g), Integer.valueOf(this.f1980h)});
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        return this.f1979f.compareTo(sVar.f1979f);
    }

    public int m() {
        int firstDayOfWeek = this.f1979f.get(7) - this.f1979f.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f1981i : firstDayOfWeek;
    }

    public String n(Context context) {
        if (this.l == null) {
            long timeInMillis = this.f1979f.getTimeInMillis();
            this.l = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.l;
    }

    public s o(int i3) {
        Calendar calendarB = a0.b(this.f1979f);
        calendarB.add(2, i3);
        return new s(calendarB);
    }

    public int p(s sVar) {
        if (!(this.f1979f instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (sVar.g - this.g) + ((sVar.f1980h - this.f1980h) * 12);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1980h);
        parcel.writeInt(this.g);
    }
}
