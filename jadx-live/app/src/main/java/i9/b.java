package i9;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s9.c f2335j;
    public final i k;

    public b(i baseKey, s9.c safeCast) {
        s.g(baseKey, "baseKey");
        s.g(safeCast, "safeCast");
        this.f2335j = safeCast;
        this.k = baseKey instanceof b ? ((b) baseKey).k : baseKey;
    }
}
