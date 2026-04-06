package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t implements n, Serializable {
    private final int arity;

    public t(int i10) {
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.n
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        m0.f2481a.getClass();
        String strA = n0.a(this);
        s.f(strA, "renderLambdaToString(...)");
        return strA;
    }
}
