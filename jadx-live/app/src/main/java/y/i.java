package y;

import java.util.List;
import u.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3999a;
    public final b b;

    public i(b bVar, b bVar2) {
        this.f3999a = bVar;
        this.b = bVar2;
    }

    @Override // y.o
    public final u.e a() {
        return new s(this.f3999a.a(), this.b.a());
    }

    @Override // y.o
    public final List b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // y.o
    public final boolean c() {
        return this.f3999a.c() && this.b.c();
    }
}
