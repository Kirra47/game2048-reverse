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
    public final Calendar f1993f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f1997k;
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
        this.f1993f = calendarB;
        this.g = calendarB.get(2);
        this.f1994h = calendarB.get(1);
        this.f1995i = calendarB.getMaximum(7);
        this.f1996j = calendarB.getActualMaximum(5);
        this.f1997k = calendarB.getTimeInMillis();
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
        return this.g == sVar.g && this.f1994h == sVar.f1994h;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.g), Integer.valueOf(this.f1994h)});
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(s sVar) {
        return this.f1993f.compareTo(sVar.f1993f);
    }

    public int m() {
        int firstDayOfWeek = this.f1993f.get(7) - this.f1993f.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f1995i : firstDayOfWeek;
    }

    public String n(Context context) {
        if (this.l == null) {
            long timeInMillis = this.f1993f.getTimeInMillis();
            this.l = DateUtils.formatDateTime(context, timeInMillis - ((long) TimeZone.getDefault().getOffset(timeInMillis)), 36);
        }
        return this.l;
    }

    public s o(int i3) {
        Calendar calendarB = a0.b(this.f1993f);
        calendarB.add(2, i3);
        return new s(calendarB);
    }

    public int p(s sVar) {
        if (!(this.f1993f instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (sVar.g - this.g) + ((sVar.f1994h - this.f1994h) * 12);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f1994h);
        parcel.writeInt(this.g);
    }
}
