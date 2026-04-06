package ta;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f3685a;
    public int b;

    public m(char[] bufferWithData) {
        kotlin.jvm.internal.s.g(bufferWithData, "bufferWithData");
        this.f3685a = bufferWithData;
        this.b = bufferWithData.length;
        b(10);
    }

    @Override // ta.x0
    public final Object a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f3685a, this.b);
        kotlin.jvm.internal.s.f(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @Override // ta.x0
    public final void b(int i10) {
        char[] cArr = this.f3685a;
        if (cArr.length < i10) {
            int length = cArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i10);
            kotlin.jvm.internal.s.f(cArrCopyOf, "copyOf(...)");
            this.f3685a = cArrCopyOf;
        }
    }

    @Override // ta.x0
    public final int d() {
        return this.b;
    }
}
