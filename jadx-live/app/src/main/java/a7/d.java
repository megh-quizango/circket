package a7;

import d9.r0;
import i9.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface d {
    Object clearOldestOverLimitFallback(int i10, int i11, e<? super r0> eVar);

    Object createNotification(String str, String str2, String str3, boolean z10, boolean z11, int i10, String str4, String str5, long j10, String str6, e<? super r0> eVar);

    Object createSummaryNotification(int i10, String str, e<? super r0> eVar);

    Object deleteExpiredNotifications(e<? super r0> eVar);

    Object doesNotificationExist(String str, e<? super Boolean> eVar);

    Object getAndroidIdForGroup(String str, boolean z10, e<? super Integer> eVar);

    Object getAndroidIdFromCollapseKey(String str, e<? super Integer> eVar);

    Object getGroupId(int i10, e<? super String> eVar);

    Object listNotificationsForGroup(String str, e<? super List<c>> eVar);

    Object listNotificationsForOutstanding(List<Integer> list, e<? super List<c>> eVar);

    Object markAsConsumed(int i10, boolean z10, String str, boolean z11, e<? super r0> eVar);

    Object markAsDismissed(int i10, e<? super Boolean> eVar);

    Object markAsDismissedForGroup(String str, e<? super r0> eVar);

    Object markAsDismissedForOutstanding(e<? super r0> eVar);
}
