package g4;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;
import x3.v;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet<Logger> f2982a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, String> f2983b;
    public static final c c = null;

    static {
        Map<String, String> mapSingletonMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r12 = v.class.getPackage();
        String name = r12 != null ? r12.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(v.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(e4.e.class.getName(), "okhttp.Http2");
        linkedHashMap.put(a4.d.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        int size = linkedHashMap.size();
        if (size == 0) {
            mapSingletonMap = n3.k.f3470f;
        } else if (size != 1) {
            mapSingletonMap = new LinkedHashMap<>(linkedHashMap);
        } else {
            Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
            mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
            s.d.y(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        }
        f2983b = mapSingletonMap;
    }
}
