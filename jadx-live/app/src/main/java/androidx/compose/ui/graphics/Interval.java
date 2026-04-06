package androidx.compose.ui.graphics;

import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class Interval<T> {
    private final T data;
    private final float end;
    private final float start;

    public Interval(float f, float f8, T t2) {
        this.start = f;
        this.end = f8;
        this.data = t2;
    }

    public final boolean contains(float f) {
        return f <= this.end && this.start <= f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Interval interval = (Interval) obj;
            return this.start == interval.start && this.end == interval.end && s.b(this.data, interval.data);
        }
        return false;
    }

    public final T getData() {
        return this.data;
    }

    public final float getEnd() {
        return this.end;
    }

    public final float getStart() {
        return this.start;
    }

    public int hashCode() {
        int iB = a5.a.b(this.end, Float.hashCode(this.start) * 31, 31);
        T t2 = this.data;
        return iB + (t2 != null ? t2.hashCode() : 0);
    }

    public final boolean overlaps(Interval<T> interval) {
        return this.start <= interval.end && this.end >= interval.start;
    }

    public String toString() {
        return "Interval(start=" + this.start + ", end=" + this.end + ", data=" + this.data + ')';
    }

    public /* synthetic */ Interval(float f, float f8, Object obj, int i10, k kVar) {
        this(f, f8, (i10 & 4) != 0 ? null : obj);
    }

    public final boolean overlaps(float f, float f8) {
        return this.start <= f8 && this.end >= f;
    }
}
