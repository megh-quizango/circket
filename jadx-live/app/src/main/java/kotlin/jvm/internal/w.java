package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w extends y implements z9.j {
    public w() {
    }

    @Override // kotlin.jvm.internal.h
    public z9.b computeReflected() {
        m0.f2481a.getClass();
        return this;
    }

    @Override // z9.o
    public Object getDelegate(Object obj) {
        return ((z9.j) getReflected()).getDelegate(obj);
    }

    public /* bridge */ /* synthetic */ z9.k getGetter() {
        mo7335getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ z9.f getSetter() {
        mo7337getSetter();
        return null;
    }

    @Override // s9.c
    public Object invoke(Object obj) {
        return get(obj);
    }

    public w(Object obj) {
        super(obj);
    }

    @Override // z9.o
    /* JADX INFO: renamed from: getGetter */
    public z9.n mo7335getGetter() {
        ((z9.j) getReflected()).mo7335getGetter();
        return null;
    }

    @Override // z9.j
    /* JADX INFO: renamed from: getSetter, reason: collision with other method in class */
    public z9.i mo7337getSetter() {
        ((z9.j) getReflected()).mo7337getSetter();
        return null;
    }

    public w(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
