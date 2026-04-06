package s0;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f3144a = new e();

    @Override // j0.l
    public final /* bridge */ /* synthetic */ boolean a(Object obj, j0.j jVar) {
        return true;
    }

    @Override // j0.l
    public final l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        return this.f3144a.c(ImageDecoder.createSource(f1.c.b((InputStream) obj)), i10, i11, jVar);
    }
}
