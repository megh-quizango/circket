package b3;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v {
    public n c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f882a = false;
    public boolean b = false;
    public RectF d = new RectF();
    public final Path e = new Path();

    public abstract void a(v2.y yVar);

    public abstract boolean b();

    public final void c() {
        n nVar;
        RectF rectF = this.d;
        if (rectF.left > rectF.right || rectF.top > rectF.bottom || (nVar = this.c) == null) {
            return;
        }
        o.f875a.a(nVar, null, 1.0f, rectF, null, this.e);
    }
}
