package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f3683a;
    public int b;

    public k1(byte[] bufferWithData, kotlin.jvm.internal.k kVar) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3683a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f3683a, this.b);
        kotlin.jvm.internal.s.f(bArrCopyOf, "copyOf(...)");
        return new d9.c0(bArrCopyOf);
    }

    @Override // ta.x0
    public final void b(int i10) {
        byte[] bArr = this.f3683a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i10);
            kotlin.jvm.internal.s.f(bArrCopyOf, "copyOf(...)");
            this.f3683a = bArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
