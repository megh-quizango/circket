package z;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class x implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4060a;
    public final y.b b;
    public final List c;
    public final y.a d;
    public final y.d e;
    public final y.b f;
    public final v g;
    public final w h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f4061i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f4062j;

    public x(String str, @Nullable y.b bVar, List<y.b> list, y.a aVar, y.d dVar, y.b bVar2, v vVar, w wVar, float f, boolean z10) {
        this.f4060a = str;
        this.b = bVar;
        this.c = list;
        this.d = aVar;
        this.e = dVar;
        this.f = bVar2;
        this.g = vVar;
        this.h = wVar;
        this.f4061i = f;
        this.f4062j = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.t(wVar, aVar, this);
    }
}
