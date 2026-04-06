package s0;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0.e f3146a = new m0.e();

    @Override // j0.l
    public final /* bridge */ /* synthetic */ boolean a(Object obj, j0.j jVar) {
        d.i(obj);
        return true;
    }

    @Override // j0.l
    public final /* bridge */ /* synthetic */ l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        return c(d.d(obj), i10, i11, jVar);
    }

    public final f c(ImageDecoder.Source source, int i10, int i11, j0.j jVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new r0.b(i10, i11, jVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i10 + "x" + i11 + "]");
        }
        return new f(bitmapDecodeBitmap, this.f3146a);
    }
}
