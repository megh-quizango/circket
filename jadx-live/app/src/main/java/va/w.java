package va;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f3932a;
    public int b;

    public w() {
        char[] cArr;
        d dVar = d.c;
        synchronized (dVar) {
            e9.q qVar = dVar.f3917a;
            cArr = null;
            char[] cArr2 = (char[]) (qVar.isEmpty() ? null : qVar.removeLast());
            if (cArr2 != null) {
                dVar.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        this.f3932a = cArr == null ? new char[128] : cArr;
    }

    public final void a(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f3932a;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i12);
            kotlin.jvm.internal.s.f(cArrCopyOf, "copyOf(...)");
            this.f3932a = cArrCopyOf;
        }
    }

    public final void b() {
        d dVar = d.c;
        char[] array = this.f3932a;
        dVar.getClass();
        kotlin.jvm.internal.s.g(array, "array");
        synchronized (dVar) {
            int i10 = dVar.b;
            if (array.length + i10 < c.f3913a) {
                dVar.b = i10 + array.length;
                dVar.f3917a.addLast(array);
            }
        }
    }

    public final void c(String text) {
        kotlin.jvm.internal.s.g(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        a(this.b, length);
        text.getChars(0, text.length(), this.f3932a, this.b);
        this.b += length;
    }

    public final String toString() {
        return new String(this.f3932a, 0, this.b);
    }
}
