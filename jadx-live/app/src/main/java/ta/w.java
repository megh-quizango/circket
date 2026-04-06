package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f3707a;
    public int b;

    public w(float[] bufferWithData) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3707a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        float[] fArrCopyOf = Arrays.copyOf(this.f3707a, this.b);
        kotlin.jvm.internal.s.f(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // ta.x0
    public final void b(int i10) {
        float[] fArr = this.f3707a;
        if (fArr.length < i10) {
            int length = fArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i10);
            kotlin.jvm.internal.s.f(fArrCopyOf, "copyOf(...)");
            this.f3707a = fArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
