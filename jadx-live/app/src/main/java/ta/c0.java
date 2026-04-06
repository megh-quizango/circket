package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3669a;
    public int b;

    public c0(int[] bufferWithData) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3669a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f3669a, this.b);
        kotlin.jvm.internal.s.f(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @Override // ta.x0
    public final void b(int i10) {
        int[] iArr = this.f3669a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            kotlin.jvm.internal.s.f(iArrCopyOf, "copyOf(...)");
            this.f3669a = iArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
