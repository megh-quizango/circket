package g3;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends b3.i {
    public static final /* synthetic */ int R = 0;
    public f Q;

    public final void C(float f, float f8, float f10, float f11) {
        RectF rectF = this.Q.f2127s;
        if (f == rectF.left && f8 == rectF.top && f10 == rectF.right && f11 == rectF.bottom) {
            return;
        }
        rectF.set(f, f8, f10, f11);
        invalidateSelf();
    }

    @Override // b3.i, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.Q = new f(this.Q);
        return this;
    }
}
