package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c0 extends g0 implements z9.o {
    public c0() {
    }

    @Override // kotlin.jvm.internal.h
    public z9.b computeReflected() {
        m0.f2481a.getClass();
        return this;
    }

    @Override // z9.o
    public Object getDelegate(Object obj) {
        return ((z9.o) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ z9.k getGetter() {
        mo7335getGetter();
        return null;
    }

    @Override // s9.c
    public Object invoke(Object obj) {
        return get(obj);
    }

    public c0(Object obj) {
        super(obj);
    }

    @Override // z9.o
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public z9.n mo7335getGetter() {
        ((z9.o) getReflected()).mo7335getGetter();
        return null;
    }

    public c0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
