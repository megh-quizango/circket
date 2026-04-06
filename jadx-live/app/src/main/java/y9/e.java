package y9;

import e9.w0;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends w0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4031j;
    public final int k;
    public boolean l;
    public int m;

    public e(int i10, int i11, int i12) {
        this.f4031j = i12;
        this.k = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.l = z10;
        this.m = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.l;
    }

    @Override // e9.w0
    public final int nextInt() {
        int i10 = this.m;
        if (i10 != this.k) {
            this.m = this.f4031j + i10;
            return i10;
        }
        if (!this.l) {
            throw new NoSuchElementException();
        }
        this.l = false;
        return i10;
    }
}
