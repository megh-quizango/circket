package s0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements l0.i0, l0.f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Resources f3145j;
    public final l0.i0 k;

    public d0(Resources resources, l0.i0 i0Var) {
        f1.h.c(resources, "Argument must not be null");
        this.f3145j = resources;
        f1.h.c(i0Var, "Argument must not be null");
        this.k = i0Var;
    }

    @Override // l0.i0
    public final Class a() {
        return BitmapDrawable.class;
    }

    @Override // l0.i0
    public final Object get() {
        return new BitmapDrawable(this.f3145j, (Bitmap) this.k.get());
    }

    @Override // l0.i0
    public final int getSize() {
        return this.k.getSize();
    }

    @Override // l0.f0
    public final void initialize() {
        l0.i0 i0Var = this.k;
        if (i0Var instanceof l0.f0) {
            ((l0.f0) i0Var).initialize();
        }
    }

    @Override // l0.i0
    public final void recycle() {
        this.k.recycle();
    }
}
