package s0;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class k extends g {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(j0.g.f2363a);

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // s0.g
    public final Bitmap c(m0.d dVar, Bitmap bitmap, int i10, int i11) {
        Paint paint = j0.f3154a;
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return j0.b(dVar, bitmap, i10, i11);
        }
        if (Log.isLoggable("TransformationUtils", 2)) {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        return obj instanceof k;
    }

    @Override // j0.g
    public final int hashCode() {
        return -670243078;
    }
}
