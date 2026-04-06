package c1;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends k {
    public Animatable n;

    public e(ImageView imageView) {
        super(imageView);
    }

    @Override // c1.h
    public final void a(Object obj) {
        i(obj);
        if (!(obj instanceof Animatable)) {
            this.n = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.n = animatable;
        animatable.start();
    }

    @Override // c1.k, c1.a, c1.h
    public final void b(Drawable drawable) {
        i(null);
        this.n = null;
        ((ImageView) this.k).setImageDrawable(drawable);
    }

    @Override // c1.k, c1.a, c1.h
    public final void d(Drawable drawable) {
        super.d(drawable);
        Animatable animatable = this.n;
        if (animatable != null) {
            animatable.stop();
        }
        i(null);
        this.n = null;
        ((ImageView) this.k).setImageDrawable(drawable);
    }

    @Override // c1.a, c1.h
    public final void g(Drawable drawable) {
        i(null);
        this.n = null;
        ((ImageView) this.k).setImageDrawable(drawable);
    }

    public abstract void i(Object obj);

    @Override // c1.a, y0.j
    public final void onStart() {
        Animatable animatable = this.n;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // c1.a, y0.j
    public final void onStop() {
        Animatable animatable = this.n;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Deprecated
    public e(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
