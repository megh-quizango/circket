package p3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends p implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2848j;
    public final Object k;

    public o0(Object obj, Object obj2) {
        this.f2848j = obj;
        this.k = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2848j;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.k;
    }

    @Override // p3.p, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
