package u0;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import ea.f0;
import j0.j;
import j0.l;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3743a;
    public final y0.l b;

    public /* synthetic */ a(y0.l lVar, int i10) {
        this.f3743a = i10;
        this.b = lVar;
    }

    @Override // j0.l
    public final boolean a(Object obj, j jVar) throws IOException {
        switch (this.f3743a) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = f0.C((ArrayList) this.b.f4011a, (ByteBuffer) obj);
                if (imageHeaderParser$ImageTypeC == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeC == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                }
                break;
            default:
                y0.l lVar = this.b;
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = f0.B((ArrayList) lVar.f4011a, (InputStream) obj, (m0.b) lVar.b);
                if (imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                }
                break;
        }
        return true;
    }

    @Override // j0.l
    public final i0 b(Object obj, int i10, int i11, j jVar) {
        switch (this.f3743a) {
            case 0:
                return y0.l.a(ImageDecoder.createSource((ByteBuffer) obj), i10, i11, jVar);
            default:
                return y0.l.a(ImageDecoder.createSource(f1.c.b((InputStream) obj)), i10, i11, jVar);
        }
    }
}
