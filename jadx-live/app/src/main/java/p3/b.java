package p3;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends c3 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2829j = 2;
    public Object k;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        com.bumptech.glide.d.z(this.f2829j != 4);
        int iA = r.v.a(this.f2829j);
        if (iA == 0) {
            return true;
        }
        if (iA != 2) {
            this.f2829j = 4;
            this.k = a();
            if (this.f2829j != 3) {
                this.f2829j = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f2829j = 2;
        Object obj = this.k;
        this.k = null;
        return obj;
    }
}
