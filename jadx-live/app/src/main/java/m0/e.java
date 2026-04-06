package m0;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e implements d {
    @Override // m0.d
    public final Bitmap a(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // m0.d
    public void b(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // m0.d
    public final void c(int i10) {
    }

    @Override // m0.d
    public final void d() {
    }

    @Override // m0.d
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }
}
