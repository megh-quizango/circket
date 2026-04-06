package p3;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f2863j;
    public final /* synthetic */ x1 k;

    public v1(Map.Entry entry, x1 x1Var) {
        this.f2863j = entry;
        this.k = x1Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2863j.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.f2863j;
        return this.k.a(entry.getKey(), entry.getValue());
    }
}
