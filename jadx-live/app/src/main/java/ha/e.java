package ha;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends ia.f {
    public static final /* synthetic */ AtomicIntegerFieldUpdater o = AtomicIntegerFieldUpdater.newUpdater(e.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final ga.y m;
    public final boolean n;

    public /* synthetic */ e(ga.y yVar, boolean z10, i9.j jVar, int i10, ga.a aVar, int i11, kotlin.jvm.internal.k kVar) {
        this(yVar, z10, (i11 & 4) != 0 ? i9.k.f2339j : jVar, (i11 & 8) != 0 ? -3 : i10, (i11 & 16) != 0 ? ga.a.f2184j : aVar);
    }

    @Override // ia.f, ha.j
    public final Object collect(k kVar, i9.e eVar) throws Throwable {
        if (this.k == -3) {
            boolean z10 = this.n;
            if (z10 && o.getAndSet(this, 1) != 0) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
            }
            Object objH = m.h(kVar, this.m, z10, eVar);
            if (objH == j9.a.f2417j) {
                return objH;
            }
        } else {
            Object objCollect = super.collect(kVar, eVar);
            if (objCollect == j9.a.f2417j) {
                return objCollect;
            }
        }
        return d9.r0.f1833a;
    }

    @Override // ia.f
    public final String d() {
        return "channel=" + this.m;
    }

    @Override // ia.f
    public final Object e(ga.w wVar, i9.e eVar) throws Throwable {
        Object objH = m.h(new ia.v(wVar), this.m, this.n, eVar);
        return objH == j9.a.f2417j ? objH : d9.r0.f1833a;
    }

    @Override // ia.f
    public final ia.f f(i9.j jVar, int i10, ga.a aVar) {
        return new e(this.m, this.n, jVar, i10, aVar);
    }

    @Override // ia.f
    public final j g() {
        return new e(this.m, this.n, null, 0, null, 28, null);
    }

    @Override // ia.f
    public final ga.y h(ea.c0 c0Var) {
        if (!this.n || o.getAndSet(this, 1) == 0) {
            return this.k == -3 ? this.m : super.h(c0Var);
        }
        throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
    }

    public e(ga.y yVar, boolean z10, i9.j jVar, int i10, ga.a aVar) {
        super(jVar, i10, aVar);
        this.m = yVar;
        this.n = z10;
        this.consumed$volatile = 0;
    }
}
