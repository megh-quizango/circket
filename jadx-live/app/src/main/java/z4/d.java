package z4;

import e9.d0;
import e9.m0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements b {
    public static final a Companion = new a(null);
    private static String indent = "";
    private final Map<Class<?>, List<e>> serviceMap;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final String getIndent() {
            return d.indent;
        }

        public final void setIndent(String str) {
            s.g(str, "<set-?>");
            d.indent = str;
        }

        private a() {
        }
    }

    public d(List<? extends e> registrations) {
        s.g(registrations, "registrations");
        this.serviceMap = new LinkedHashMap();
        for (e eVar : registrations) {
            for (Class<?> cls : eVar.getServices()) {
                if (this.serviceMap.containsKey(cls)) {
                    List<e> list = this.serviceMap.get(cls);
                    s.d(list);
                    list.add(eVar);
                } else {
                    this.serviceMap.put(cls, d0.j(eVar));
                }
            }
        }
    }

    @Override // z4.b
    public <T> List<T> getAllServices(Class<T> c) {
        ArrayList arrayList;
        s.g(c, "c");
        synchronized (this.serviceMap) {
            try {
                arrayList = new ArrayList();
                if (this.serviceMap.containsKey(c)) {
                    Map<Class<?>, List<e>> map = this.serviceMap;
                    s.d(map);
                    List<e> list = map.get(c);
                    s.d(list);
                    for (e eVar : list) {
                        Object objResolve = eVar.resolve(this);
                        if (objResolve == null) {
                            throw new Exception("Could not instantiate service: " + eVar);
                        }
                        arrayList.add(objResolve);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final <T> List<T> getAllServices$com_onesignal_core() {
        s.n();
        throw null;
    }

    @Override // z4.b
    public <T> T getService(Class<T> c) throws Exception {
        s.g(c, "c");
        T t2 = (T) getServiceOrNull(c);
        if (t2 != null) {
            return t2;
        }
        throw new Exception("Service " + c + " could not be instantiated");
    }

    public final <T> T getService$com_onesignal_core() {
        s.n();
        throw null;
    }

    @Override // z4.b
    public <T> T getServiceOrNull(Class<T> c) {
        T t2;
        e eVar;
        s.g(c, "c");
        synchronized (this.serviceMap) {
            List<e> list = this.serviceMap.get(c);
            t2 = (list == null || (eVar = (e) m0.H(list)) == null) ? null : (T) eVar.resolve(this);
        }
        return t2;
    }

    public final <T> T getServiceOrNull$com_onesignal_core() {
        s.n();
        throw null;
    }

    @Override // z4.b
    public <T> boolean hasService(Class<T> c) {
        boolean zContainsKey;
        s.g(c, "c");
        synchronized (this.serviceMap) {
            zContainsKey = this.serviceMap.containsKey(c);
        }
        return zContainsKey;
    }

    public final <T> boolean hasService$com_onesignal_core() {
        s.n();
        throw null;
    }
}
