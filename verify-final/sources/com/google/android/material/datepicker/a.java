package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0017a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f1931f;
    public final s g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f1933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1935k;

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
        public static final long f1936e = a0.a(s.k(1900, 0).f1997k);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f1937f = a0.a(s.k(2100, 11).f1997k);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f1939b;
        public Long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f1940d;

        public b(a aVar) {
            this.f1938a = f1936e;
            this.f1939b = f1937f;
            this.f1940d = new e(Long.MIN_VALUE);
            this.f1938a = aVar.f1931f.f1997k;
            this.f1939b = aVar.g.f1997k;
            this.c = Long.valueOf(aVar.f1933i.f1997k);
            this.f1940d = aVar.f1932h;
        }
    }

    public interface c extends Parcelable {
        boolean e(long j3);
    }

    public a(s sVar, s sVar2, c cVar, s sVar3, C0017a c0017a) {
        this.f1931f = sVar;
        this.g = sVar2;
        this.f1933i = sVar3;
        this.f1932h = cVar;
        if (sVar3 != null && sVar.f1993f.compareTo(sVar3.f1993f) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (sVar3 != null && sVar3.f1993f.compareTo(sVar2.f1993f) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f1935k = sVar.p(sVar2) + 1;
        this.f1934j = (sVar2.f1994h - sVar.f1994h) + 1;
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
        return this.f1931f.equals(aVar.f1931f) && this.g.equals(aVar.g) && Objects.equals(this.f1933i, aVar.f1933i) && this.f1932h.equals(aVar.f1932h);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1931f, this.g, this.f1933i, this.f1932h});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f1931f, 0);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.f1933i, 0);
        parcel.writeParcelable(this.f1932h, 0);
    }
}
