package x;

import androidx.collection.LruCache;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final h b = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache f3970a = new LruCache(20);

    public final r.i a(String str) {
        if (str == null) {
            return null;
        }
        return (r.i) this.f3970a.get(str);
    }
}
