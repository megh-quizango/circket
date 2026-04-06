package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u extends y implements z9.h {
    public u() {
    }

    @Override // kotlin.jvm.internal.h
    public z9.b computeReflected() {
        m0.f2481a.getClass();
        return this;
    }

    @Override // z9.m
    public Object getDelegate() {
        return ((z9.h) getReflected()).getDelegate();
    }

    public /* bridge */ /* synthetic */ z9.k getGetter() {
        mo7334getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ z9.f getSetter() {
        mo7336getSetter();
        return null;
    }

    @Override // s9.a
    public Object invoke() {
        return get();
    }

    public u(Object obj) {
        super(obj);
    }

    @Override // z9.m
    /* JADX INFO: renamed from: getGetter */
    public z9.l mo7334getGetter() {
        ((z9.h) getReflected()).mo7334getGetter();
        return null;
    }

    @Override // z9.h
    /* JADX INFO: renamed from: getSetter, reason: collision with other method in class */
    public z9.g mo7336getSetter() {
        ((z9.h) getReflected()).mo7336getSetter();
        return null;
    }

    public u(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
