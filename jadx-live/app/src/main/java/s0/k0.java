package s0;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements l0.i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3155j;
    public final Object k;

    public /* synthetic */ k0(Object obj, int i10) {
        this.f3155j = i10;
        this.k = obj;
    }

    private final void b() {
    }

    @Override // l0.i0
    public final Class a() {
        switch (this.f3155j) {
            case 0:
                return Bitmap.class;
            default:
                return Drawable.class;
        }
    }

    @Override // l0.i0
    public final Object get() {
        switch (this.f3155j) {
            case 0:
                return (Bitmap) this.k;
            default:
                return (AnimatedImageDrawable) this.k;
        }
    }

    @Override // l0.i0
    public final int getSize() {
        switch (this.f3155j) {
            case 0:
                return f1.q.c((Bitmap) this.k);
            default:
                return f1.q.d(Bitmap.Config.ARGB_8888) * ((AnimatedImageDrawable) this.k).getIntrinsicHeight() * ((AnimatedImageDrawable) this.k).getIntrinsicWidth() * 2;
        }
    }

    @Override // l0.i0
    public final void recycle() {
        switch (this.f3155j) {
            case 0:
                break;
            default:
                ((AnimatedImageDrawable) this.k).stop();
                ((AnimatedImageDrawable) this.k).clearAnimationCallbacks();
                break;
        }
    }
}
