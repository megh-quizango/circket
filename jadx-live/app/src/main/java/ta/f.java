package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f3672a;
    public int b;

    public f(boolean[] bufferWithData) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3672a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f3672a, this.b);
        kotlin.jvm.internal.s.f(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @Override // ta.x0
    public final void b(int i10) {
        boolean[] zArr = this.f3672a;
        if (zArr.length < i10) {
            int length = zArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i10);
            kotlin.jvm.internal.s.f(zArrCopyOf, "copyOf(...)");
            this.f3672a = zArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
