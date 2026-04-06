package aa;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s9.a f154a;
    public final s9.c b;

    public g(s9.a getInitialValue, s9.c getNextValue) {
        kotlin.jvm.internal.s.g(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.s.g(getNextValue, "getNextValue");
        this.f154a = getInitialValue;
        this.b = getNextValue;
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new f(this);
    }
}
