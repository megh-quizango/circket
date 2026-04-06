package u0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import f1.h;
import l0.f0;
import l0.i0;
import w0.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b implements i0, f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f3744j;

    public b(Drawable drawable) {
        h.c(drawable, "Argument must not be null");
        this.f3744j = drawable;
    }

    @Override // l0.i0
    public final Object get() {
        Drawable drawable = this.f3744j;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // l0.f0
    public void initialize() {
        Drawable drawable = this.f3744j;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof w0.c) {
            ((i) ((w0.c) drawable).f3940j.b).l.prepareToDraw();
        }
    }
}
