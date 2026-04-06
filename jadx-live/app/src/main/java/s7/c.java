package s7;

import d9.q;
import d9.r0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface c {
    Object createSubscription(String str, String str2, String str3, h hVar, i9.e<? super q> eVar);

    Object deleteSubscription(String str, String str2, i9.e<? super r0> eVar);

    Object getIdentityFromSubscription(String str, String str2, i9.e<? super Map<String, String>> eVar);

    Object transferSubscription(String str, String str2, String str3, String str4, i9.e<? super r0> eVar);

    Object updateSubscription(String str, String str2, h hVar, i9.e<? super u4.b> eVar);
}
