package e9;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends g implements RandomAccess {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f1908j;
    public final int k;
    public final int l;

    public f(g list, int i10, int i11) {
        kotlin.jvm.internal.s.g(list, "list");
        this.f1908j = list;
        this.k = i10;
        c cVar = g.Companion;
        int size = list.size();
        cVar.getClass();
        c.d(i10, i11, size);
        this.l = i11 - i10;
    }

    @Override // e9.g, java.util.List
    public final Object get(int i10) {
        g.Companion.getClass();
        c.b(i10, this.l);
        return this.f1908j.get(this.k + i10);
    }

    @Override // e9.g, e9.a
    public final int getSize() {
        return this.l;
    }

    @Override // e9.g, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList
    public final List subList(int i10, int i11) {
        g.Companion.getClass();
        c.d(i10, i11, this.l);
        int i12 = this.k;
        return new f(this.f1908j, i10 + i12, i12 + i11);
    }
}
