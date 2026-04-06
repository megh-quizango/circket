package f1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f1994a;
    public Class b;
    public Class c;

    public o() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f1994a.equals(oVar.f1994a) && this.b.equals(oVar.b) && q.b(this.c, oVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f1994a.hashCode() * 31)) * 31;
        Class cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f1994a + ", second=" + this.b + '}';
    }

    public o(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        this.f1994a = cls;
        this.b = cls2;
        this.c = null;
    }

    public o(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f1994a = cls;
        this.b = cls2;
        this.c = cls3;
    }
}
