package s0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class j extends g {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(j0.g.f2363a);

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // s0.g
    public final Bitmap c(m0.d dVar, Bitmap bitmap, int i10, int i11) {
        float width;
        float fA;
        Paint paint = j0.f3154a;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float fA2 = 0.0f;
        if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
            width = i11 / bitmap.getHeight();
            fA2 = androidx.compose.foundation.b.a(bitmap.getWidth(), width, i10, 0.5f);
            fA = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            fA = androidx.compose.foundation.b.a(bitmap.getHeight(), width, i11, 0.5f);
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (fA2 + 0.5f), (int) (fA + 0.5f));
        Bitmap bitmapE = dVar.e(i10, i11, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapE.setHasAlpha(bitmap.hasAlpha());
        j0.a(bitmap, bitmapE, matrix);
        return bitmapE;
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // j0.g
    public final int hashCode() {
        return -599754482;
    }
}
