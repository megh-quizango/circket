package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f3695a;
    public int b;

    public q1(long[] bufferWithData, kotlin.jvm.internal.k kVar) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3695a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f3695a, this.b);
        kotlin.jvm.internal.s.f(jArrCopyOf, "copyOf(...)");
        return new d9.k0(jArrCopyOf);
    }

    @Override // ta.x0
    public final void b(int i10) {
        long[] jArr = this.f3695a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            kotlin.jvm.internal.s.f(jArrCopyOf, "copyOf(...)");
            this.f3695a = jArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
