package d0;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements Closeable {
    public static final String[] n = new String[128];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1774j;
    public int[] k;
    public String[] l;
    public int[] m;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            n[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = n;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract double g();

    public final String getPath() {
        int i10 = this.f1774j;
        int[] iArr = this.k;
        String[] strArr = this.l;
        int[] iArr2 = this.m;
        StringBuilder sb = new StringBuilder("$");
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i12 == 1 || i12 == 2) {
                sb.append('[');
                sb.append(iArr2[i11]);
                sb.append(']');
            } else if (i12 == 3 || i12 == 4 || i12 == 5) {
                sb.append('.');
                String str = strArr[i11];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract int h();

    public abstract String i();

    public abstract int j();

    public final void k(int i10) {
        int i11 = this.f1774j;
        int[] iArr = this.k;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new a("Nesting too deep at " + getPath(), 0);
            }
            this.k = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.l;
            this.l = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.m;
            this.m = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.k;
        int i12 = this.f1774j;
        this.f1774j = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int l(c cVar);

    public abstract void m();

    public abstract void n();

    public final void o(String str) throws b {
        StringBuilder sbT = a5.a.t(str, " at path ");
        sbT.append(getPath());
        throw new b(sbT.toString());
    }
}
