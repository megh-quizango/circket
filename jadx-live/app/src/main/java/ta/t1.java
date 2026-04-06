package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f3701a;
    public int b;

    public t1(short[] bufferWithData, kotlin.jvm.internal.k kVar) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3701a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f3701a, this.b);
        kotlin.jvm.internal.s.f(sArrCopyOf, "copyOf(...)");
        return new d9.p0(sArrCopyOf);
    }

    @Override // ta.x0
    public final void b(int i10) {
        short[] sArr = this.f3701a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            kotlin.jvm.internal.s.f(sArrCopyOf, "copyOf(...)");
            this.f3701a = sArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
