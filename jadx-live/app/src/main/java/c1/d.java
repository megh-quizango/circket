package c1;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d extends e {
    public d(ImageView imageView) {
        super(imageView);
    }

    @Override // c1.e
    public final void i(Object obj) {
        ((ImageView) this.k).setImageDrawable((Drawable) obj);
    }

    @Deprecated
    public d(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
