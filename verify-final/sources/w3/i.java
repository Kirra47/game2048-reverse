package w3;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends s3.c implements r3.c<CharSequence, Integer, m3.c<? extends Integer, ? extends Integer>> {
    public final /* synthetic */ List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4238h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List list, boolean z4) {
        super(2);
        this.g = list;
        this.f4238h = z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc A[EDGE_INSN: B:60:0x00dc->B:55:0x00dc BREAK  A[LOOP:0: B:26:0x0069->B:37:0x009c], EDGE_INSN: B:66:0x00dc->B:55:0x00dc BREAK  A[LOOP:2: B:43:0x00a9->B:54:0x00da]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc A[EDGE_INSN: B:60:0x00dc->B:55:0x00dc BREAK  A[LOOP:0: B:26:0x0069->B:37:0x009c]] */
    @Override // r3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m3.c<? extends Integer, ? extends Integer> i(CharSequence charSequence, Integer num) {
        Object next;
        m3.c cVar;
        Object next2;
        CharSequence charSequence2 = charSequence;
        int iIntValue = num.intValue();
        s.d.z(charSequence2, "$receiver");
        List list = this.g;
        boolean z4 = this.f4238h;
        if (z4 || list.size() != 1) {
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            u3.c cVar2 = new u3.c(iIntValue, charSequence2.length());
            if (charSequence2 instanceof String) {
                int i3 = cVar2.g;
                int i5 = cVar2.f4078h;
                if (i5 < 0 ? iIntValue < i3 : iIntValue > i3) {
                    cVar = null;
                } else {
                    while (true) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                            String str = (String) next2;
                            if (g.q0(str, 0, (String) charSequence2, iIntValue, str.length(), z4)) {
                                break;
                            }
                        }
                        String str2 = (String) next2;
                        if (str2 == null) {
                            if (iIntValue == i3) {
                                break;
                            }
                            iIntValue += i5;
                        } else {
                            cVar = new m3.c(Integer.valueOf(iIntValue), str2);
                            break;
                        }
                    }
                    cVar = null;
                }
            } else {
                int i6 = cVar2.g;
                int i7 = cVar2.f4078h;
                if (i7 < 0 ? iIntValue >= i6 : iIntValue <= i6) {
                    while (true) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            String str3 = (String) next;
                            if (j.G0(str3, 0, charSequence2, iIntValue, str3.length(), z4)) {
                                break;
                            }
                        }
                        String str4 = (String) next;
                        if (str4 == null) {
                            if (iIntValue == i6) {
                                break;
                            }
                            iIntValue += i7;
                        } else {
                            cVar = new m3.c(Integer.valueOf(iIntValue), str4);
                            break;
                        }
                    }
                    cVar = null;
                }
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = (String) list.get(0);
            int iD0 = j.D0(charSequence2, str5, iIntValue, false, 4);
            if (iD0 >= 0) {
                cVar = new m3.c(Integer.valueOf(iD0), str5);
            }
        }
        if (cVar != null) {
            return new m3.c<>(cVar.f3429f, Integer.valueOf(((String) cVar.g).length()));
        }
        return null;
    }
}
