package k9;

import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i extends h implements n {
    private final int arity;

    public i(int i10, i9.e<Object> eVar) {
        super(eVar);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.n
    public int getArity() {
        return this.arity;
    }

    @Override // k9.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        m0.f2481a.getClass();
        String strA = n0.a(this);
        s.f(strA, "renderLambdaToString(...)");
        return strA;
    }

    public i(int i10) {
        this(i10, null);
    }
}
