package t3;

import com.bumptech.glide.d;
import java.io.Serializable;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Serializable {
    public static final a l = new a(new int[0]);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f3658j;
    public final int k;

    public a(int[] iArr) {
        int length = iArr.length;
        this.f3658j = iArr;
        this.k = length;
    }

    public final boolean equals(Object obj) {
        a aVar;
        int i10;
        int i11;
        if (obj == this) {
            return true;
        }
        if ((obj instanceof a) && (i11 = this.k) == (i10 = (aVar = (a) obj).k)) {
            for (int i12 = 0; i12 < i11; i12++) {
                d.t(i12, i11);
                int i13 = this.f3658j[i12];
                d.t(i12, i10);
                if (i13 == aVar.f3658j[i12]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.k; i11++) {
            i10 = (i10 * 31) + this.f3658j[i11];
        }
        return i10;
    }

    public final String toString() {
        int i10 = this.k;
        if (i10 == 0) {
            return _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(i10 * 5);
        sb.append('[');
        int[] iArr = this.f3658j;
        sb.append(iArr[0]);
        for (int i11 = 1; i11 < i10; i11++) {
            sb.append(", ");
            sb.append(iArr[i11]);
        }
        sb.append(']');
        return sb.toString();
    }
}
