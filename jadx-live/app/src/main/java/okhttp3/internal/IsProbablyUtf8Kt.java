package okhttp3.internal;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.s;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class IsProbablyUtf8Kt {
    public static final boolean isProbablyUtf8(BufferedSource bufferedSource, long j10) throws IOException {
        s.g(bufferedSource, "<this>");
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (long j11 = 0; j11 < j10; j11++) {
                if (bufferedSourcePeek.exhausted()) {
                    return true;
                }
                int utf8CodePoint = bufferedSourcePeek.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean isProbablyUtf8$default(BufferedSource bufferedSource, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return isProbablyUtf8(bufferedSource, j10);
    }
}
