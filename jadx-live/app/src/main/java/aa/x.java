package aa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f164a;
    public final s9.c b;

    public x(h sequence, s9.c transformer) {
        kotlin.jvm.internal.s.g(sequence, "sequence");
        kotlin.jvm.internal.s.g(transformer, "transformer");
        this.f164a = sequence;
        this.b = transformer;
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new w(this);
    }
}
