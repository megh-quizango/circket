package s0;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g implements j0.n {
    @Override // j0.n
    public final l0.i0 a(Context context, l0.i0 i0Var, int i10, int i11) {
        if (!f1.q.i(i10, i11)) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.o(i10, i11, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        m0.d dVar = com.bumptech.glide.c.a(context).f995j;
        Bitmap bitmap = (Bitmap) i0Var.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(dVar, bitmap, i10, i11);
        return bitmap.equals(bitmapC) ? i0Var : f.b(bitmapC, dVar);
    }

    public abstract Bitmap c(m0.d dVar, Bitmap bitmap, int i10, int i11);
}
