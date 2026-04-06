package kotlin.jvm.internal;

import e9.s0;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends s0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f2469j;
    public int k;

    public c(float[] array) {
        s.g(array, "array");
        this.f2469j = array;
    }

    @Override // e9.s0
    public final float a() {
        try {
            float[] fArr = this.f2469j;
            int i10 = this.k;
            this.k = i10 + 1;
            return fArr[i10];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.k--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k < this.f2469j.length;
    }
}
