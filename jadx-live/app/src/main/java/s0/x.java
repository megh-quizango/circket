package s0;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class x extends g {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(j0.g.f2363a);

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // s0.g
    public final Bitmap c(m0.d dVar, Bitmap bitmap, int i10, int i11) {
        return j0.b(dVar, bitmap, i10, i11);
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        return obj instanceof x;
    }

    @Override // j0.g
    public final int hashCode() {
        return 1572326941;
    }
}
