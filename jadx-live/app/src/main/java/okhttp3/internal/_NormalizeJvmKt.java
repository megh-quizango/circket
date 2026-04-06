package okhttp3.internal;

import java.text.Normalizer;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class _NormalizeJvmKt {
    public static final String normalizeNfc(String string) {
        s.g(string, "string");
        String strNormalize = Normalizer.normalize(string, Normalizer.Form.NFC);
        s.f(strNormalize, "normalize(...)");
        return strNormalize;
    }
}
