package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f3673a;
    public int b;

    public f1(short[] bufferWithData) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3673a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f3673a, this.b);
        kotlin.jvm.internal.s.f(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @Override // ta.x0
    public final void b(int i10) {
        short[] sArr = this.f3673a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            kotlin.jvm.internal.s.f(sArrCopyOf, "copyOf(...)");
            this.f3673a = sArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
