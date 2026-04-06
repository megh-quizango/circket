package okhttp3.internal.publicsuffix;

import kotlin.jvm.internal.s;
import okhttp3.internal.publicsuffix.PublicSuffixList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class PublicSuffixList_androidKt {
    public static final PublicSuffixList getDefault(PublicSuffixList.Companion companion) {
        s.g(companion, "<this>");
        return new AssetPublicSuffixList(null, 1, null);
    }
}
