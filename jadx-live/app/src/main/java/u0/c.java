package u0;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {
    @Override // l0.i0
    public final Class a() {
        return this.f3744j.getClass();
    }

    @Override // l0.i0
    public final int getSize() {
        Drawable drawable = this.f3744j;
        return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
    }

    @Override // l0.i0
    public final void recycle() {
    }
}
