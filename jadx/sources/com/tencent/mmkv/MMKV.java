package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import d3.a;
import d3.b;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumMap<b, Integer> f2273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumMap<a, Integer> f2274b;
    public static final a[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<Long> f2275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f2276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2277f;
    private final long nativeHandle;

    static {
        EnumMap<b, Integer> enumMap = new EnumMap<>(b.class);
        f2273a = enumMap;
        enumMap.put(b.OnErrorDiscard, 0);
        enumMap.put(b.OnErrorRecover, 1);
        EnumMap<a, Integer> enumMap2 = new EnumMap<>(a.class);
        f2274b = enumMap2;
        a aVar = a.LevelDebug;
        enumMap2.put(aVar, 0);
        a aVar2 = a.LevelInfo;
        enumMap2.put(aVar2, 1);
        a aVar3 = a.LevelWarning;
        enumMap2.put(aVar3, 2);
        a aVar4 = a.LevelError;
        enumMap2.put(aVar4, 3);
        a aVar5 = a.LevelNone;
        enumMap2.put(aVar5, 4);
        c = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        f2275d = new HashSet();
        f2276e = null;
        f2277f = true;
        new HashMap();
    }

    public MMKV(long j3) {
        this.nativeHandle = j3;
    }

    private native long actualSize(long j3);

    public static MMKV b() {
        if (f2276e == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        long defaultMMKV = getDefaultMMKV(1, null);
        if (defaultMMKV == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [DefaultMMKV] in JNI");
        }
        if (!f2277f) {
            return new MMKV(defaultMMKV);
        }
        Set<Long> set = f2275d;
        synchronized (set) {
            if (!((HashSet) set).contains(Long.valueOf(defaultMMKV))) {
                if (!checkProcessMode(defaultMMKV)) {
                    throw new IllegalArgumentException("Opening a multi-process MMKV instance [DefaultMMKV] with SINGLE_PROCESS_MODE!");
                }
                ((HashSet) set).add(Long.valueOf(defaultMMKV));
            }
        }
        return new MMKV(defaultMMKV);
    }

    private static native boolean checkProcessMode(long j3);

    private native boolean containsKey(long j3, String str);

    private native long count(long j3);

    private static native long createNB(int i3);

    public static String d(Context context) {
        String str = context.getFilesDir().getAbsolutePath() + "/mmkv";
        if ((context.getApplicationInfo().flags & 2) == 0) {
            synchronized (f2275d) {
                f2277f = false;
            }
            Log.i("MMKV", "Disable checkProcessMode()");
        } else {
            synchronized (f2275d) {
                f2277f = true;
            }
            Log.i("MMKV", "Enable checkProcessMode()");
        }
        System.loadLibrary("mmkv");
        jniInitialize(str, 1);
        f2276e = str;
        return str;
    }

    private native boolean decodeBool(long j3, String str, boolean z4);

    private native byte[] decodeBytes(long j3, String str);

    private native double decodeDouble(long j3, String str, double d5);

    private native float decodeFloat(long j3, String str, float f5);

    private native int decodeInt(long j3, String str, int i3);

    private native long decodeLong(long j3, String str, long j5);

    private native String decodeString(long j3, String str, String str2);

    private native String[] decodeStringSet(long j3, String str);

    private static native void destroyNB(long j3, int i3);

    public static void e(a aVar, String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = f2274b.get(aVar);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private native boolean encodeBool(long j3, String str, boolean z4);

    private native boolean encodeBytes(long j3, String str, byte[] bArr);

    private native boolean encodeDouble(long j3, String str, double d5);

    private native boolean encodeFloat(long j3, String str, float f5);

    private native boolean encodeInt(long j3, String str, int i3);

    private native boolean encodeLong(long j3, String str, long j5);

    private native boolean encodeSet(long j3, String str, String[] strArr);

    private native boolean encodeString(long j3, String str, String str2);

    private static native long getDefaultMMKV(int i3, String str);

    private static native long getMMKVWithAshmemFD(String str, int i3, int i5, String str2);

    private static native long getMMKVWithID(String str, int i3, String str2, String str3);

    private static native long getMMKVWithIDAndSize(String str, int i3, int i5, String str2);

    public static native boolean isFileValid(String str, String str2);

    private static native void jniInitialize(String str, int i3);

    private static void mmkvLogImp(int i3, String str, int i5, String str2, String str3) {
        int iOrdinal = c[i3].ordinal();
        if (iOrdinal == 0) {
            Log.d("MMKV", str3);
            return;
        }
        if (iOrdinal == 1) {
            Log.i("MMKV", str3);
        } else if (iOrdinal == 2) {
            Log.w("MMKV", str3);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            Log.e("MMKV", str3);
        }
    }

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        b bVar = b.OnErrorDiscard;
        e(a.LevelInfo, "Recover strategic for " + str + " is " + bVar);
        Integer num = f2273a.get(bVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        b bVar = b.OnErrorDiscard;
        e(a.LevelInfo, "Recover strategic for " + str + " is " + bVar);
        Integer num = f2273a.get(bVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    private native void removeValueForKey(long j3, String str);

    private static native void setCallbackHandler(boolean z4, boolean z5);

    private static native void setLogLevel(int i3);

    private static native void setWantsContentChangeNotify(boolean z4);

    private native void sync(boolean z4);

    private native long totalSize(long j3);

    private native int valueSize(long j3, String str, boolean z4);

    public static native String version();

    private native int writeValueToNB(long j3, String str, long j5, int i3);

    public boolean a(String str, boolean z4) {
        return decodeBool(this.nativeHandle, str, z4);
    }

    public native String[] allKeys();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public boolean c(String str, boolean z4) {
        return encodeBool(this.nativeHandle, str, z4);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(String str);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public native String cryptKey();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z4) {
        return decodeBool(this.nativeHandle, str, z4);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f5) {
        return decodeFloat(this.nativeHandle, str, f5);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i3) {
        return decodeInt(this.nativeHandle, str, i3);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j3) {
        return decodeLong(this.nativeHandle, str, j3);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet == null) {
            return set;
        }
        try {
            Set<String> set2 = (Set) HashSet.class.newInstance();
            set2.addAll(Arrays.asList(strArrDecodeStringSet));
            return set2;
        } catch (IllegalAccessException | InstantiationException unused) {
            return set;
        }
    }

    public native void lock();

    public native String mmapID();

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z4) {
        encodeBool(this.nativeHandle, str, z4);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f5) {
        encodeFloat(this.nativeHandle, str, f5);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i3) {
        encodeInt(this.nativeHandle, str, i3);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j3) {
        encodeLong(this.nativeHandle, str, j3);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
        return this;
    }

    public native boolean reKey(String str);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        removeValueForKey(this.nativeHandle, str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }
}
