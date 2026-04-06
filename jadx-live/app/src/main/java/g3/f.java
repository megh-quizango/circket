package g3;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import b3.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends i.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f2127s;

    public f(b3.n nVar, RectF rectF) {
        super(nVar, null);
        this.f2127s = rectF;
    }

    @Override // b3.i.a, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.Q = this;
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super(fVar);
        this.f2127s = fVar.f2127s;
    }
}
