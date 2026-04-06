package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a0 extends g0 implements z9.m {
    public a0() {
    }

    @Override // kotlin.jvm.internal.h
    public z9.b computeReflected() {
        m0.f2481a.getClass();
        return this;
    }

    @Override // z9.m
    public Object getDelegate() {
        return ((z9.m) getReflected()).getDelegate();
    }

    public /* bridge */ /* synthetic */ z9.k getGetter() {
        mo7334getGetter();
        return null;
    }

    @Override // s9.a
    public Object invoke() {
        return get();
    }

    public a0(Object obj) {
        super(obj);
    }

    @Override // z9.m
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public z9.l mo7334getGetter() {
        ((z9.m) getReflected()).mo7334getGetter();
        return null;
    }

    public a0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
