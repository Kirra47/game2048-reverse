package n3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class h extends f {
    public static final <T> T o0(List<? extends T> list) {
        s.d.z(list, "$this$first");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static final <T, A extends Appendable> A p0(Iterable<? extends T> iterable, A a5, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, r3.b<? super T, ? extends CharSequence> bVar) {
        s.d.z(iterable, "$this$joinTo");
        s.d.z(a5, "buffer");
        s.d.z(charSequence, "separator");
        s.d.z(charSequence2, "prefix");
        s.d.z(charSequence3, "postfix");
        s.d.z(charSequence4, "truncated");
        a5.append(charSequence2);
        int i5 = 0;
        for (T t : iterable) {
            i5++;
            if (i5 > 1) {
                a5.append(charSequence);
            }
            if (i3 >= 0 && i5 > i3) {
                break;
            }
            s.d.p(a5, t, bVar);
        }
        if (i3 >= 0 && i5 > i3) {
            a5.append(charSequence4);
        }
        a5.append(charSequence3);
        return a5;
    }

    public static final <T, C extends Collection<? super T>> C q0(Iterable<? extends T> iterable, C c) {
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static final <T> List<T> r0(Iterable<? extends T> iterable) {
        List listS0;
        s.d.z(iterable, "$this$toList");
        boolean z4 = iterable instanceof Collection;
        if (!z4) {
            if (z4) {
                listS0 = s0((Collection) iterable);
            } else {
                ArrayList arrayList = new ArrayList();
                q0(iterable, arrayList);
                listS0 = arrayList;
            }
            return s.d.W(listS0);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return j.f3469f;
        }
        if (size != 1) {
            return s0(collection);
        }
        return s.d.S(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <T> List<T> s0(Collection<? extends T> collection) {
        return new ArrayList(collection);
    }
}
