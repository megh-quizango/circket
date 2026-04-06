package z;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f4046a;
    public final boolean b;

    public l(String str, k kVar, boolean z10) {
        this.f4046a = kVar;
        this.b = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        if (((HashSet) wVar.f3035w.k).contains(r.x.f3039j)) {
            return new t.m(this);
        }
        e0.e.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        return "MergePaths{mode=" + this.f4046a + '}';
    }
}
