package s0;

import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements j0.f {
    @Override // j0.f
    public final int a(ByteBuffer byteBuffer, m0.b bVar) {
        AtomicReference atomicReference = f1.c.f1983a;
        return e(new f1.a(byteBuffer), bVar);
    }

    @Override // j0.f
    public final boolean b(ByteBuffer byteBuffer, m0.b bVar) {
        return false;
    }

    @Override // j0.f
    public final ImageHeaderParser$ImageType c(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // j0.f
    public final boolean d(InputStream inputStream, m0.b bVar) {
        return false;
    }

    @Override // j0.f
    public final int e(InputStream inputStream, m0.b bVar) {
        int attributeInt = new ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        if (attributeInt == 0) {
            return -1;
        }
        return attributeInt;
    }

    @Override // j0.f
    public final ImageHeaderParser$ImageType f(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }
}
