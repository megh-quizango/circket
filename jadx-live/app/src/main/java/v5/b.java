package v5;

import com.onesignal.inAppMessages.internal.d;
import d9.r0;
import i9.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface b {
    Object getIAMData(String str, String str2, String str3, e<? super a> eVar);

    Object getIAMPreviewData(String str, String str2, e<? super d> eVar);

    Object listInAppMessages(String str, String str2, u4.b bVar, s9.a aVar, e<? super List<com.onesignal.inAppMessages.internal.a>> eVar);

    Object sendIAMClick(String str, String str2, String str3, String str4, String str5, boolean z10, e<? super r0> eVar);

    Object sendIAMImpression(String str, String str2, String str3, String str4, e<? super r0> eVar);

    Object sendIAMPageImpression(String str, String str2, String str3, String str4, String str5, e<? super r0> eVar);
}
