package d0;

import android.util.Base64;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2413b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f2414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2415e;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f2412a = str;
        this.f2413b = str2;
        this.c = str3;
        Objects.requireNonNull(list);
        this.f2414d = list;
        this.f2415e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sbL = androidx.activity.result.a.l("FontRequest {mProviderAuthority: ");
        sbL.append(this.f2412a);
        sbL.append(", mProviderPackage: ");
        sbL.append(this.f2413b);
        sbL.append(", mQuery: ");
        sbL.append(this.c);
        sbL.append(", mCertificates:");
        sb.append(sbL.toString());
        for (int i3 = 0; i3 < this.f2414d.size(); i3++) {
            sb.append(" [");
            List<byte[]> list = this.f2414d.get(i3);
            for (int i5 = 0; i5 < list.size(); i5++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i5), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: 0");
        return sb.toString();
    }
}
