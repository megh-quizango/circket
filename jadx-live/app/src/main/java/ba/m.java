package ba;

import e9.d0;
import e9.l0;
import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends e9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f914j;

    public m(n nVar) {
        this.f914j = nVar;
    }

    public final j a(int i10) {
        n nVar = this.f914j;
        Matcher matcher = nVar.f915a;
        y9.f fVarH = y9.h.h(matcher.start(i10), matcher.end(i10));
        if (fVarH.f4030j < 0) {
            return null;
        }
        String strGroup = nVar.f915a.group(i10);
        kotlin.jvm.internal.s.f(strGroup, "group(...)");
        return new j(strGroup, fVarH);
    }

    @Override // e9.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof j) {
            return super.contains((j) obj);
        }
        return false;
    }

    @Override // e9.a
    public final int getSize() {
        return this.f914j.f915a.groupCount() + 1;
    }

    @Override // e9.a, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new aa.w(new aa.x(new l0(d0.g(this)), new aa.o(this, 6)));
    }
}
