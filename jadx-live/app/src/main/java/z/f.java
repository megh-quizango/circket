package z;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4038a;
    public final g b;
    public final y.c c;
    public final y.d d;
    public final y.f e;
    public final y.f f;
    public final y.b g;
    public final v h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f4039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4040j;
    public final List k;
    public final y.b l;
    public final boolean m;

    public f(String str, g gVar, y.c cVar, y.d dVar, y.f fVar, y.f fVar2, y.b bVar, v vVar, w wVar, float f, List<y.b> list, @Nullable y.b bVar2, boolean z10) {
        this.f4038a = str;
        this.b = gVar;
        this.c = cVar;
        this.d = dVar;
        this.e = fVar;
        this.f = fVar2;
        this.g = bVar;
        this.h = vVar;
        this.f4039i = wVar;
        this.f4040j = f;
        this.k = list;
        this.l = bVar2;
        this.m = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.j(wVar, aVar, this);
    }
}
