package okio;

import d9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: okio.-DeprecatedUtf8, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e
public final class DeprecatedUtf8 {
    public static final DeprecatedUtf8 INSTANCE = new DeprecatedUtf8();

    private DeprecatedUtf8() {
    }

    @e
    public final long size(String string) {
        s.g(string, "string");
        return Utf8.size$default(string, 0, 0, 3, null);
    }

    @e
    public final long size(String string, int i10, int i11) {
        s.g(string, "string");
        return Utf8.size(string, i10, i11);
    }
}
