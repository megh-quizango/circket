package e9;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements Iterable, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ double[] f1926j;

    public y(double[] dArr) {
        this.f1926j = dArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        double[] array = this.f1926j;
        kotlin.jvm.internal.s.g(array, "array");
        return new kotlin.jvm.internal.b(array);
    }
}
