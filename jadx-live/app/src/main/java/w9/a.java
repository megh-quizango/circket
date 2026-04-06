package w9;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends c {
    @Override // w9.c
    public final int a(int i10) {
        return ((-i10) >> 31) & (e().nextInt() >>> (32 - i10));
    }

    @Override // w9.c
    public final int b() {
        return e().nextInt();
    }

    @Override // w9.c
    public final int c(int i10) {
        return e().nextInt(i10);
    }

    public abstract Random e();
}
