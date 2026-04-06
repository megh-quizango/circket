package e9;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends g implements RandomAccess {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f1906j;
    public int k;
    public int l;

    public d1(List<Object> list) {
        kotlin.jvm.internal.s.g(list, "list");
        this.f1906j = list;
    }

    @Override // e9.g, java.util.List
    public final Object get(int i10) {
        c cVar = g.Companion;
        int i11 = this.l;
        cVar.getClass();
        c.b(i10, i11);
        return this.f1906j.get(this.k + i10);
    }

    @Override // e9.g, e9.a
    public final int getSize() {
        return this.l;
    }
}
