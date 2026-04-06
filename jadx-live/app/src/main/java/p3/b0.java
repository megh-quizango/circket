package p3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends h2 implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.trackselection.a f2830j;

    public b0(androidx.media3.exoplayer.trackselection.a aVar) {
        this.f2830j = aVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f2830j.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            return this.f2830j.equals(((b0) obj).f2830j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2830j.hashCode();
    }

    public final String toString() {
        return this.f2830j.toString();
    }
}
