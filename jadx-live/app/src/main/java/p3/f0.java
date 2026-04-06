package p3;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends h2 implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Comparator[] f2838j;

    public f0(u uVar, u uVar2) {
        this.f2838j = new Comparator[]{uVar, uVar2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f2838j;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f0) {
            return Arrays.equals(this.f2838j, ((f0) obj).f2838j);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2838j);
    }

    public final String toString() {
        return androidx.compose.foundation.b.w(new StringBuilder("Ordering.compound("), Arrays.toString(this.f2838j), ")");
    }
}
