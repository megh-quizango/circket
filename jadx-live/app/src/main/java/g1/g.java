package g1;

import androidx.core.util.Pools;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b4.c f2103a = new b4.c(11);

    public static d a(int i10, c cVar) {
        return new d(new Pools.SynchronizedPool(i10), cVar, f2103a);
    }
}
