package u4;

import e9.a0;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements w4.a {
    public static final C0239a Companion = new C0239a(null);
    public static final String ID = "IamFetchReadyCondition";
    private final String key;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0239a {
        public /* synthetic */ C0239a(k kVar) {
            this();
        }

        private C0239a() {
        }
    }

    public a(String key) {
        s.g(key, "key");
        this.key = key;
    }

    @Override // w4.a
    public String getId() {
        return ID;
    }

    @Override // w4.a
    public b getRywData(Map<String, ? extends Map<w4.b, b>> indexedTokens) {
        s.g(indexedTokens, "indexedTokens");
        Map<w4.b, b> map = indexedTokens.get(this.key);
        Object next = null;
        if (map == null) {
            return null;
        }
        Iterator it = a0.y(new b[]{map.get(v4.a.USER), map.get(v4.a.SUBSCRIPTION)}).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String rywToken = ((b) next).getRywToken();
                if (rywToken == null) {
                    rywToken = "";
                }
                do {
                    Object next2 = it.next();
                    String rywToken2 = ((b) next2).getRywToken();
                    if (rywToken2 == null) {
                        rywToken2 = "";
                    }
                    if (rywToken.compareTo(rywToken2) < 0) {
                        next = next2;
                        rywToken = rywToken2;
                    }
                } while (it.hasNext());
            }
        }
        return (b) next;
    }

    @Override // w4.a
    public boolean isMet(Map<String, ? extends Map<w4.b, b>> indexedTokens) {
        s.g(indexedTokens, "indexedTokens");
        Map<w4.b, b> map = indexedTokens.get(this.key);
        return (map == null || map.get(v4.a.USER) == null) ? false : true;
    }
}
