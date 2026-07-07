package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0017a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f1917f;
    public final s g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f1919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1921k;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public static class C0017a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public a createFromParcel(Parcel parcel) {
            return new a((s) parcel.readParcelable(s.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (s) parcel.readParcelable(s.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        public a[] newArray(int i3) {
            return new a[i3];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final long f1922e = a0.a(s.k(1900, 0).f1983k);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f1923f = a0.a(s.k(2100, 11).f1983k);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1925b;
        public Long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f1926d;

        public b(a aVar) {
            this.f1924a = f1922e;
            this.f1925b = f1923f;
            this.f1926d = new e(Long.MIN_VALUE);
            this.f1924a = aVar.f1917f.f1983k;
            this.f1925b = aVar.g.f1983k;
            this.c = Long.valueOf(aVar.f1919i.f1983k);
            this.f1926d = aVar.f1918h;
        }
    }

    public interface c extends Parcelable {
        boolean e(long j3);
    }

    public a(s sVar, s sVar2, c cVar, s sVar3, C0017a c0017a) {
        this.f1917f = sVar;
        this.g = sVar2;
        this.f1919i = sVar3;
        this.f1918h = cVar;
        if (sVar3 != null && sVar.f1979f.compareTo(sVar3.f1979f) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3 != null && sVar3.f1979f.compareTo(sVar2.f1979f) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f1921k = sVar.p(sVar2) + 1;
        this.f1920j = (sVar2.f1980h - sVar.f1980h) + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1917f.equals(aVar.f1917f) && this.g.equals(aVar.g) && Objects.equals(this.f1919i, aVar.f1919i) && this.f1918h.equals(aVar.f1918h);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1917f, this.g, this.f1919i, this.f1918h});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f1917f, 0);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.f1919i, 0);
        parcel.writeParcelable(this.f1918h, 0);
    }
}
