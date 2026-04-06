package w9;

import java.io.Serializable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f3955j = new a(null);
    public static final w9.a k;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends c implements Serializable {
        public a(k kVar) {
        }

        @Override // w9.c
        public final int a(int i10) {
            return c.k.a(i10);
        }

        @Override // w9.c
        public final int b() {
            return c.k.b();
        }

        @Override // w9.c
        public final int c(int i10) {
            return c.k.c(i10);
        }

        @Override // w9.c
        public final int d(int i10) {
            return c.k.d(i10);
        }
    }

    static {
        m9.c.f2651a.getClass();
        Integer num = o9.a.f2765a;
        k = (num == null || num.intValue() >= 34) ? new x9.a() : new b();
    }

    public abstract int a(int i10);

    public int b() {
        return a(32);
    }

    public int c(int i10) {
        return d(i10);
    }

    public int d(int i10) {
        int iB;
        int i11;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Random range is empty: [" + ((Object) 0) + ", " + Integer.valueOf(i10) + ").").toString());
        }
        if (i10 > 0 || i10 == Integer.MIN_VALUE) {
            if (((-i10) & i10) == i10) {
                return a(31 - Integer.numberOfLeadingZeros(i10));
            }
            do {
                iB = b() >>> 1;
                i11 = iB % i10;
            } while ((i10 - 1) + (iB - i11) < 0);
            return i11;
        }
        while (true) {
            int iB2 = b();
            if (iB2 >= 0 && iB2 < i10) {
                return iB2;
            }
        }
    }
}
