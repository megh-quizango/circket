package p3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends h2 implements Serializable {
    public static final e2 k = new e2(0);
    public static final e2 l = new e2(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2836j;

    public /* synthetic */ e2(int i10) {
        this.f2836j = i10;
    }

    @Override // p3.h2
    public final h2 a() {
        switch (this.f2836j) {
            case 0:
                return l;
            default:
                return k;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2836j) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f2836j) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
