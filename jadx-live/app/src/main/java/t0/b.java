package t0;

import f1.h;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b implements i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f3641j;

    public b(byte[] bArr) {
        h.c(bArr, "Argument must not be null");
        this.f3641j = bArr;
    }

    @Override // l0.i0
    public final Class a() {
        return byte[].class;
    }

    @Override // l0.i0
    public final Object get() {
        return this.f3641j;
    }

    @Override // l0.i0
    public final int getSize() {
        return this.f3641j.length;
    }

    @Override // l0.i0
    public final void recycle() {
    }
}
