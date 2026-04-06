package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f3678a;
    public int b;

    public i0(long[] bufferWithData) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3678a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f3678a, this.b);
        kotlin.jvm.internal.s.f(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @Override // ta.x0
    public final void b(int i10) {
        long[] jArr = this.f3678a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            kotlin.jvm.internal.s.f(jArrCopyOf, "copyOf(...)");
            this.f3678a = jArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
