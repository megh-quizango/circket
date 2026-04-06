package g9;

import java.util.Comparator;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Comparator {
    public static final c k = new c(0);
    public static final c l = new c(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2183j;

    public /* synthetic */ c(int i10) {
        this.f2183j = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2183j) {
            case 0:
                Comparable a9 = (Comparable) obj;
                Comparable b = (Comparable) obj2;
                s.g(a9, "a");
                s.g(b, "b");
                return a9.compareTo(b);
            default:
                Comparable a10 = (Comparable) obj;
                Comparable b5 = (Comparable) obj2;
                s.g(a10, "a");
                s.g(b5, "b");
                return b5.compareTo(a10);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f2183j) {
            case 0:
                return l;
            default:
                return k;
        }
    }
}
