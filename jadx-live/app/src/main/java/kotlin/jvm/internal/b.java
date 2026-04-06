package kotlin.jvm.internal;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e9.n0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double[] f2468j;
    public int k;

    public b(double[] array) {
        s.g(array, "array");
        this.f2468j = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k < this.f2468j.length;
    }

    @Override // e9.n0
    public final double nextDouble() {
        try {
            double[] dArr = this.f2468j;
            int i10 = this.k;
            this.k = i10 + 1;
            return dArr[i10];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.k--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
