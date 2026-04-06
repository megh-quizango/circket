package z;

import android.graphics.Path;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class s implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4055a;
    public final Path.FillType b;
    public final String c;
    public final y.a d;
    public final y.d e;
    public final boolean f;

    public s(String str, boolean z10, Path.FillType fillType, @Nullable y.a aVar, @Nullable y.d dVar, boolean z11) {
        this.c = str;
        this.f4055a = z10;
        this.b = fillType;
        this.d = aVar;
        this.e = dVar;
        this.f = z11;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.h(wVar, aVar, this);
    }

    public final String toString() {
        return a5.a.n(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f4055a, '}');
    }
}
