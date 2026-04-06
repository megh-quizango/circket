package e9;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u0 implements Iterable, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s9.a f1921j;

    public u0(s9.a iteratorFactory) {
        kotlin.jvm.internal.s.g(iteratorFactory, "iteratorFactory");
        this.f1921j = iteratorFactory;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new v0((Iterator) this.f1921j.invoke());
    }
}
