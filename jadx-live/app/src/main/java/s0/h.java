package s0;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class h implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f3151a;

    public h(s sVar) {
        this.f3151a = sVar;
    }

    @Override // j0.l
    public final boolean a(Object obj, j0.j jVar) {
        this.f3151a.getClass();
        return true;
    }

    @Override // j0.l
    public final l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        s sVar = this.f3151a;
        return sVar.a(new l0.h((ByteBuffer) obj, sVar.d, sVar.c, 14), i10, i11, jVar, s.k);
    }
}
