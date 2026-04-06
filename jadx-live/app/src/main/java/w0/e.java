package w0;

import android.graphics.Bitmap;
import com.bumptech.glide.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e extends u0.b {
    public e(c cVar) {
        super(cVar);
    }

    @Override // l0.i0
    public final Class a() {
        return c.class;
    }

    @Override // l0.i0
    public final int getSize() {
        i iVar = (i) ((c) this.f3744j).f3940j.b;
        i0.f fVar = (i0.f) iVar.f3945a;
        return (fVar.f2311j.length * 4) + fVar.d.limit() + fVar.f2310i.length + iVar.n;
    }

    @Override // u0.b, l0.f0
    public final void initialize() {
        ((i) ((c) this.f3744j).f3940j.b).l.prepareToDraw();
    }

    @Override // l0.i0
    public final void recycle() {
        m0.b bVar;
        m0.b bVar2;
        m0.b bVar3;
        c cVar = (c) this.f3744j;
        cVar.stop();
        cVar.m = true;
        i iVar = (i) cVar.f3940j.b;
        p pVar = iVar.d;
        iVar.c.clear();
        Bitmap bitmap = iVar.l;
        if (bitmap != null) {
            iVar.e.b(bitmap);
            iVar.l = null;
        }
        iVar.f = false;
        g gVar = iVar.f3946i;
        if (gVar != null) {
            pVar.k(gVar);
            iVar.f3946i = null;
        }
        g gVar2 = iVar.k;
        if (gVar2 != null) {
            pVar.k(gVar2);
            iVar.k = null;
        }
        g gVar3 = iVar.m;
        if (gVar3 != null) {
            pVar.k(gVar3);
            iVar.m = null;
        }
        i0.f fVar = (i0.f) iVar.f3945a;
        i0.a aVar = fVar.c;
        fVar.l = null;
        byte[] bArr = fVar.f2310i;
        if (bArr != null && (bVar3 = ((b) aVar).b) != null) {
            ((m0.k) bVar3).g(bArr);
        }
        int[] iArr = fVar.f2311j;
        if (iArr != null && (bVar2 = ((b) aVar).b) != null) {
            ((m0.k) bVar2).g(iArr);
        }
        Bitmap bitmap2 = fVar.m;
        if (bitmap2 != null) {
            ((b) aVar).f3939a.b(bitmap2);
        }
        fVar.m = null;
        fVar.d = null;
        fVar.f2314s = null;
        byte[] bArr2 = fVar.e;
        if (bArr2 != null && (bVar = ((b) aVar).b) != null) {
            ((m0.k) bVar).g(bArr2);
        }
        iVar.f3947j = true;
    }
}
