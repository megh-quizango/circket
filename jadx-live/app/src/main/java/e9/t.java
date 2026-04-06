package e9;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class t extends s {
    public static List d(Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        kotlin.jvm.internal.s.f(listAsList, "asList(...)");
        return listAsList;
    }

    public static void e(int i10, int i11, int i12, byte[] bArr, byte[] destination) {
        kotlin.jvm.internal.s.g(bArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
    }

    public static void f(int i10, int i11, int i12, int[] iArr, int[] destination) {
        kotlin.jvm.internal.s.g(iArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(iArr, i11, destination, i10, i12 - i11);
    }

    public static void g(char[] cArr, char[] destination, int i10, int i11, int i12) {
        kotlin.jvm.internal.s.g(cArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(cArr, i11, destination, i10, i12 - i11);
    }

    public static void h(double[] dArr, double[] destination, int i10, int i11, int i12) {
        kotlin.jvm.internal.s.g(dArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(dArr, i11, destination, i10, i12 - i11);
    }

    public static void i(float[] fArr, int i10, float[] destination, int i11, int i12) {
        kotlin.jvm.internal.s.g(fArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(fArr, i11, destination, i10, i12 - i11);
    }

    public static void j(long[] jArr, long[] destination, int i10, int i11, int i12) {
        kotlin.jvm.internal.s.g(jArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(jArr, i11, destination, i10, i12 - i11);
    }

    public static void k(Object[] objArr, int i10, Object[] destination, int i11, int i12) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        kotlin.jvm.internal.s.g(destination, "destination");
        System.arraycopy(objArr, i11, destination, i10, i12 - i11);
    }

    public static /* synthetic */ void l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = iArr.length;
        }
        f(i10, 0, i11, iArr, iArr2);
    }

    public static /* synthetic */ void m(int i10, float[] fArr, float[] fArr2, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        i(fArr, i10, fArr2, 0, (i11 & 8) != 0 ? fArr.length : 6);
    }

    public static /* synthetic */ void o(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        k(objArr, i10, objArr2, i11, i12);
    }

    public static byte[] p(byte[] bArr, int i10, int i11) {
        kotlin.jvm.internal.s.g(bArr, "<this>");
        r.a(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        kotlin.jvm.internal.s.f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] q(int i10, int i11, Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        r.a(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        kotlin.jvm.internal.s.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static void r(int i10, int i11, Object[] objArr) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, (Object) null);
    }

    public static void s(int[] iArr, int i10, int i11, int i12) {
        if ((i12 & 4) != 0) {
            i11 = iArr.length;
        }
        kotlin.jvm.internal.s.g(iArr, "<this>");
        Arrays.fill(iArr, 0, i11, i10);
    }

    public static void t(long[] jArr, long j10) {
        int length = jArr.length;
        kotlin.jvm.internal.s.g(jArr, "<this>");
        Arrays.fill(jArr, 0, length, j10);
    }

    public static void v(Object[] objArr, Comparator comparator) {
        kotlin.jvm.internal.s.g(objArr, "<this>");
        kotlin.jvm.internal.s.g(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }
}
