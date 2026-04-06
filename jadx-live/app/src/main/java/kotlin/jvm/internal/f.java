package kotlin.jvm.internal;

import e9.x0;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends x0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long[] f2472j;
    public int k;

    public f(long[] array) {
        s.g(array, "array");
        this.f2472j = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k < this.f2472j.length;
    }

    @Override // e9.x0
    public final long nextLong() {
        try {
            long[] jArr = this.f2472j;
            int i10 = this.k;
            this.k = i10 + 1;
            return jArr[i10];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.k--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
